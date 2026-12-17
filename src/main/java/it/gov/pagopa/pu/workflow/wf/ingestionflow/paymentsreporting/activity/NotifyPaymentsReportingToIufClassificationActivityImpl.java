package it.gov.pagopa.pu.workflow.wf.ingestionflow.paymentsreporting.activity;

import io.temporal.spring.boot.ActivityImpl;
import it.gov.pagopa.payhub.activities.dto.classifications.PaymentsReportingTransferDTO;
import it.gov.pagopa.pu.workflow.utils.TaskQueueConstants;
import it.gov.pagopa.pu.workflow.wf.classification.iuf.IufClassificationWFClient;
import it.gov.pagopa.pu.workflow.wf.classification.iuf.dto.IufClassificationNotifyPaymentsReportingSignalDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@ActivityImpl(taskQueues = TaskQueueConstants.TASK_QUEUE_IMPORT_MEDIUM_PRIORITY_LOCAL)
public class NotifyPaymentsReportingToIufClassificationActivityImpl implements NotifyPaymentsReportingToIufClassificationActivity {

  private final IufClassificationWFClient iufClassificationWFClient;

  public NotifyPaymentsReportingToIufClassificationActivityImpl(IufClassificationWFClient iufClassificationWFClient) {
    this.iufClassificationWFClient = iufClassificationWFClient;
  }

  @Override
  public void signalPaymentsReportingIufClassificationWithStart(Long organizationId, String iuf, List<PaymentsReportingTransferDTO> transfers) {
    IufClassificationNotifyPaymentsReportingSignalDTO paymentsReportingSignalDTO =
      IufClassificationNotifyPaymentsReportingSignalDTO.builder()
        .iuf(iuf)
        .organizationId(organizationId)
        .transfers(transfers)
        .build();
    iufClassificationWFClient.notifyPaymentsReporting(paymentsReportingSignalDTO);
  }
}
