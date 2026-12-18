package it.gov.pagopa.pu.workflow.wf.pagopa.send.create.mapper;

import it.gov.pagopa.pu.sendnotification.dto.generated.SendNotificationDTO;
import it.gov.pagopa.pu.workflow.wf.pagopa.send.create.dto.DebtPositionSendNotificationDTO;

import java.util.List;

public class SendNotification2DebtPositionSendNotificationsMapper {
  private SendNotification2DebtPositionSendNotificationsMapper() {}

  public static List<DebtPositionSendNotificationDTO> map(SendNotificationDTO sendNotificationDTO) {
    if(sendNotificationDTO == null) {
      return List.of();
    }
    return sendNotificationDTO.getPayments().stream()
      .filter(p -> p.getDebtPositionId() != null)
      .map(p -> (DebtPositionSendNotificationDTO) DebtPositionSendNotificationDTO.builder()
        .sendNotificationId(sendNotificationDTO.getSendNotificationId())
        .organizationId(sendNotificationDTO.getOrganizationId())
        .debtPositionId(p.getDebtPositionId())
        .iun(sendNotificationDTO.getIun())
        .status(sendNotificationDTO.getStatus())
        .noticeCodes(p.getNavList())
        .build()
      ).toList();
  }
}
