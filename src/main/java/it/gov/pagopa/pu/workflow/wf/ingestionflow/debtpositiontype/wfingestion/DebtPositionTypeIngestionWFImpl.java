package it.gov.pagopa.pu.workflow.wf.ingestionflow.debtpositiontype.wfingestion;

import io.temporal.spring.boot.WorkflowImpl;
import it.gov.pagopa.payhub.activities.dto.ingestion.debtpositiontype.DebtPositionTypeIngestionFlowFileResult;
import it.gov.pagopa.pu.workflow.utils.TaskQueueConstants;
import it.gov.pagopa.pu.workflow.wf.ingestionflow.BaseIngestionFlowFileWFImpl;
import it.gov.pagopa.pu.workflow.wf.ingestionflow.debtpositiontype.config.DebtPositionTypeIngestionWFConfig;
import org.springframework.context.ApplicationContext;

import java.util.function.Function;

@WorkflowImpl(taskQueues = TaskQueueConstants.TASK_QUEUE_IMPORT_MEDIUM_PRIORITY)
public class DebtPositionTypeIngestionWFImpl extends BaseIngestionFlowFileWFImpl<DebtPositionTypeIngestionFlowFileResult> implements DebtPositionTypeIngestionWF {

    @Override
    protected Function<Long, DebtPositionTypeIngestionFlowFileResult> buildActivityStubs(ApplicationContext applicationContext) {
        DebtPositionTypeIngestionWFConfig wfConfig = applicationContext.getBean(DebtPositionTypeIngestionWFConfig.class);
        return wfConfig.buildDebtPositionTypeIngestionActivityStub()::processFile;
    }

}
