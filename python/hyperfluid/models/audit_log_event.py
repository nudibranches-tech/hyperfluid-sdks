# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .audit_log_event_access_relinquished_variant import (
    AuditLogEventAccessRelinquishedVariant,
)
from .audit_log_event_access_request_applied_variant import (
    AuditLogEventAccessRequestAppliedVariant,
)
from .audit_log_event_access_request_apply_failed_variant import (
    AuditLogEventAccessRequestApplyFailedVariant,
)
from .audit_log_event_access_request_approval_invalidated_variant import (
    AuditLogEventAccessRequestApprovalInvalidatedVariant,
)
from .audit_log_event_access_request_approved_variant import (
    AuditLogEventAccessRequestApprovedVariant,
)
from .audit_log_event_access_request_cancelled_variant import (
    AuditLogEventAccessRequestCancelledVariant,
)
from .audit_log_event_access_request_created_variant import (
    AuditLogEventAccessRequestCreatedVariant,
)
from .audit_log_event_access_request_escalated_variant import (
    AuditLogEventAccessRequestEscalatedVariant,
)
from .audit_log_event_access_request_expired_variant import (
    AuditLogEventAccessRequestExpiredVariant,
)
from .audit_log_event_access_request_narrowed_variant import (
    AuditLogEventAccessRequestNarrowedVariant,
)
from .audit_log_event_access_request_platform_approved_variant import (
    AuditLogEventAccessRequestPlatformApprovedVariant,
)
from .audit_log_event_access_request_rejected_variant import (
    AuditLogEventAccessRequestRejectedVariant,
)
from .audit_log_event_access_request_replaced_variant import (
    AuditLogEventAccessRequestReplacedVariant,
)
from .audit_log_event_access_request_retried_variant import (
    AuditLogEventAccessRequestRetriedVariant,
)
from .audit_log_event_ai_agent_matrix_relogin_requested_variant import (
    AuditLogEventAiAgentMatrixReloginRequestedVariant,
)
from .audit_log_event_approval_rule_changed_variant import (
    AuditLogEventApprovalRuleChangedVariant,
)
from .audit_log_event_archive_transfer_variant import (
    AuditLogEventArchiveTransferVariant,
)
from .audit_log_event_argocd_application_deleted_variant import (
    AuditLogEventArgocdApplicationDeletedVariant,
)
from .audit_log_event_argocd_auto_sync_paused_variant import (
    AuditLogEventArgocdAutoSyncPausedVariant,
)
from .audit_log_event_argocd_auto_sync_resumed_variant import (
    AuditLogEventArgocdAutoSyncResumedVariant,
)
from .audit_log_event_argocd_connection_changed_variant import (
    AuditLogEventArgocdConnectionChangedVariant,
)
from .audit_log_event_argocd_revision_changed_variant import (
    AuditLogEventArgocdRevisionChangedVariant,
)
from .audit_log_event_argocd_sync_requested_variant import (
    AuditLogEventArgocdSyncRequestedVariant,
)
from .audit_log_event_authz_break_glass_used_variant import (
    AuditLogEventAuthzBreakGlassUsedVariant,
)
from .audit_log_event_authz_organization_policy_revoked_variant import (
    AuditLogEventAuthzOrganizationPolicyRevokedVariant,
)
from .audit_log_event_bucket_created_variant import AuditLogEventBucketCreatedVariant
from .audit_log_event_bucket_lifecycle_updated_variant import (
    AuditLogEventBucketLifecycleUpdatedVariant,
)
from .audit_log_event_bucket_object_lock_updated_variant import (
    AuditLogEventBucketObjectLockUpdatedVariant,
)
from .audit_log_event_bucket_objects_copy_variant import (
    AuditLogEventBucketObjectsCopyVariant,
)
from .audit_log_event_bucket_objects_move_variant import (
    AuditLogEventBucketObjectsMoveVariant,
)
from .audit_log_event_code_session_action_variant import (
    AuditLogEventCodeSessionActionVariant,
)
from .audit_log_event_console_authz_decision_variant import (
    AuditLogEventConsoleAuthzDecisionVariant,
)
from .audit_log_event_container_app_image_synced_variant import (
    AuditLogEventContainerAppImageSyncedVariant,
)
from .audit_log_event_cve_rule_changed_variant import AuditLogEventCveRuleChangedVariant
from .audit_log_event_data_dock_opa_evaluation_variant import (
    AuditLogEventDataDockOpaEvaluationVariant,
)
from .audit_log_event_direct_access_change_acknowledged_variant import (
    AuditLogEventDirectAccessChangeAcknowledgedVariant,
)
from .audit_log_event_direct_access_change_bypassed_rule_variant import (
    AuditLogEventDirectAccessChangeBypassedRuleVariant,
)
from .audit_log_event_direct_access_changed_variant import (
    AuditLogEventDirectAccessChangedVariant,
)
from .audit_log_event_egress_entry_expired_variant import (
    AuditLogEventEgressEntryExpiredVariant,
)
from .audit_log_event_egress_entry_expiring_variant import (
    AuditLogEventEgressEntryExpiringVariant,
)
from .audit_log_event_egress_environment_list_changed_variant import (
    AuditLogEventEgressEnvironmentListChangedVariant,
)
from .audit_log_event_egress_item_reviewed_variant import (
    AuditLogEventEgressItemReviewedVariant,
)
from .audit_log_event_egress_list_changed_variant import (
    AuditLogEventEgressListChangedVariant,
)
from .audit_log_event_egress_offer_accepted_variant import (
    AuditLogEventEgressOfferAcceptedVariant,
)
from .audit_log_event_egress_organization_list_changed_variant import (
    AuditLogEventEgressOrganizationListChangedVariant,
)
from .audit_log_event_environment_classified_variant import (
    AuditLogEventEnvironmentClassifiedVariant,
)
from .audit_log_event_federation_peer_call_variant import (
    AuditLogEventFederationPeerCallVariant,
)
from .audit_log_event_helm_conversion_branch_pushed_variant import (
    AuditLogEventHelmConversionBranchPushedVariant,
)
from .audit_log_event_helm_conversion_delivery_attempted_variant import (
    AuditLogEventHelmConversionDeliveryAttemptedVariant,
)
from .audit_log_event_helm_conversion_delivery_failed_variant import (
    AuditLogEventHelmConversionDeliveryFailedVariant,
)
from .audit_log_event_helm_conversion_pull_request_opened_variant import (
    AuditLogEventHelmConversionPullRequestOpenedVariant,
)
from .audit_log_event_helm_conversion_pull_requests_consent_variant import (
    AuditLogEventHelmConversionPullRequestsConsentVariant,
)
from .audit_log_event_helm_conversion_repository_deleted_variant import (
    AuditLogEventHelmConversionRepositoryDeletedVariant,
)
from .audit_log_event_helm_conversion_repository_registered_variant import (
    AuditLogEventHelmConversionRepositoryRegisteredVariant,
)
from .audit_log_event_helm_conversion_run_cancelled_variant import (
    AuditLogEventHelmConversionRunCancelledVariant,
)
from .audit_log_event_helm_conversion_run_started_variant import (
    AuditLogEventHelmConversionRunStartedVariant,
)
from .audit_log_event_helm_conversion_settings_updated_variant import (
    AuditLogEventHelmConversionSettingsUpdatedVariant,
)
from .audit_log_event_kafka_data_plane_variant import AuditLogEventKafkaDataPlaneVariant
from .audit_log_event_log_investigation_variant import (
    AuditLogEventLogInvestigationVariant,
)
from .audit_log_event_managed_postgresql_identity_login_enrolled_variant import (
    AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant,
)
from .audit_log_event_managed_postgresql_identity_login_unenrolled_variant import (
    AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant,
)
from .audit_log_event_managed_postgresql_identity_role_password_cleared_variant import (
    AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant,
)
from .audit_log_event_managed_postgresql_import_created_variant import (
    AuditLogEventManagedPostgresqlImportCreatedVariant,
)
from .audit_log_event_managed_postgresql_temporary_password_issued_variant import (
    AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant,
)
from .audit_log_event_managed_postgresql_temporary_password_revoked_variant import (
    AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant,
)
from .audit_log_event_manifests_applied_variant import (
    AuditLogEventManifestsAppliedVariant,
)
from .audit_log_event_matrix_bot_relogin_requested_variant import (
    AuditLogEventMatrixBotReloginRequestedVariant,
)
from .audit_log_event_mcp_gateway_call_variant import AuditLogEventMcpGatewayCallVariant
from .audit_log_event_mcp_server_changed_variant import (
    AuditLogEventMcpServerChangedVariant,
)
from .audit_log_event_mcp_tool_call_variant import AuditLogEventMcpToolCallVariant
from .audit_log_event_network_edge_cut_variant import AuditLogEventNetworkEdgeCutVariant
from .audit_log_event_network_edge_restored_variant import (
    AuditLogEventNetworkEdgeRestoredVariant,
)
from .audit_log_event_object_storage_owner_key_revealed_variant import (
    AuditLogEventObjectStorageOwnerKeyRevealedVariant,
)
from .audit_log_event_object_storage_replicated_variant import (
    AuditLogEventObjectStorageReplicatedVariant,
)
from .audit_log_event_object_storage_usage_collected_variant import (
    AuditLogEventObjectStorageUsageCollectedVariant,
)
from .audit_log_event_platform_admin_action_variant import (
    AuditLogEventPlatformAdminActionVariant,
)
from .audit_log_event_platform_uplink_event_variant import (
    AuditLogEventPlatformUplinkEventVariant,
)
from .audit_log_event_port_forward_variant import AuditLogEventPortForwardVariant
from .audit_log_event_quota_temporary_raise_reverted_variant import (
    AuditLogEventQuotaTemporaryRaiseRevertedVariant,
)
from .audit_log_event_red_team_finding_handed_off_variant import (
    AuditLogEventRedTeamFindingHandedOffVariant,
)
from .audit_log_event_red_team_finding_triaged_variant import (
    AuditLogEventRedTeamFindingTriagedVariant,
)
from .audit_log_event_red_team_findings_exported_variant import (
    AuditLogEventRedTeamFindingsExportedVariant,
)
from .audit_log_event_red_team_repository_registered_variant import (
    AuditLogEventRedTeamRepositoryRegisteredVariant,
)
from .audit_log_event_red_team_run_cancelled_variant import (
    AuditLogEventRedTeamRunCancelledVariant,
)
from .audit_log_event_red_team_run_requested_variant import (
    AuditLogEventRedTeamRunRequestedVariant,
)
from .audit_log_event_red_team_schedule_disabled_variant import (
    AuditLogEventRedTeamScheduleDisabledVariant,
)
from .audit_log_event_red_team_settings_changed_variant import (
    AuditLogEventRedTeamSettingsChangedVariant,
)
from .audit_log_event_runtime_security_alert_variant import (
    AuditLogEventRuntimeSecurityAlertVariant,
)
from .audit_log_event_s3_gateway_access_summary_variant import (
    AuditLogEventS3GatewayAccessSummaryVariant,
)
from .audit_log_event_s3_gateway_decision_variant import (
    AuditLogEventS3GatewayDecisionVariant,
)
from .audit_log_event_s3_gateway_delegated_variant import (
    AuditLogEventS3GatewayDelegatedVariant,
)
from .audit_log_event_s3_gateway_gate_denied_variant import (
    AuditLogEventS3GatewayGateDeniedVariant,
)
from .audit_log_event_s3_gateway_session_issued_variant import (
    AuditLogEventS3GatewaySessionIssuedVariant,
)
from .audit_log_event_scm_credential_changed_variant import (
    AuditLogEventScmCredentialChangedVariant,
)
from .audit_log_event_security_decision_variant import (
    AuditLogEventSecurityDecisionVariant,
)
from .audit_log_event_security_rule_changed_variant import (
    AuditLogEventSecurityRuleChangedVariant,
)
from .audit_log_event_service_account_credentials_issued_variant import (
    AuditLogEventServiceAccountCredentialsIssuedVariant,
)
from .audit_log_event_service_account_sponsor_changed_variant import (
    AuditLogEventServiceAccountSponsorChangedVariant,
)
from .audit_log_event_service_account_sponsor_lost_variant import (
    AuditLogEventServiceAccountSponsorLostVariant,
)
from .audit_log_event_service_link_created_variant import (
    AuditLogEventServiceLinkCreatedVariant,
)
from .audit_log_event_service_link_deleted_variant import (
    AuditLogEventServiceLinkDeletedVariant,
)
from .audit_log_event_sftp_account_created_variant import (
    AuditLogEventSftpAccountCreatedVariant,
)
from .audit_log_event_sftp_account_deleted_variant import (
    AuditLogEventSftpAccountDeletedVariant,
)
from .audit_log_event_sftp_account_updated_variant import (
    AuditLogEventSftpAccountUpdatedVariant,
)
from .audit_log_event_sftp_exposure_changed_variant import (
    AuditLogEventSftpExposureChangedVariant,
)
from .audit_log_event_sftp_key_added_variant import AuditLogEventSftpKeyAddedVariant
from .audit_log_event_sftp_key_revoked_variant import AuditLogEventSftpKeyRevokedVariant
from .audit_log_event_sftp_session_variant import AuditLogEventSftpSessionVariant
from .audit_log_event_sponsored_access_removed_variant import (
    AuditLogEventSponsoredAccessRemovedVariant,
)
from .audit_log_event_tags_rewrite_variant import AuditLogEventTagsRewriteVariant
from .audit_log_event_temporary_grant_expired_variant import (
    AuditLogEventTemporaryGrantExpiredVariant,
)
from .audit_log_event_trino_query_completed_variant import (
    AuditLogEventTrinoQueryCompletedVariant,
)
from .audit_log_event_virtual_desktop_channel_rules_variant import (
    AuditLogEventVirtualDesktopChannelRulesVariant,
)
from .audit_log_event_virtual_desktop_channel_variant import (
    AuditLogEventVirtualDesktopChannelVariant,
)
from .audit_log_event_virtual_desktop_session_variant import (
    AuditLogEventVirtualDesktopSessionVariant,
)
from .audit_log_event_virtual_desktop_transport_variant import (
    AuditLogEventVirtualDesktopTransportVariant,
)
from .audit_log_event_virtual_machine_change_variant import (
    AuditLogEventVirtualMachineChangeVariant,
)
from .audit_log_event_virtual_machine_console_session_variant import (
    AuditLogEventVirtualMachineConsoleSessionVariant,
)
from .audit_log_event_volume_backup_action_variant import (
    AuditLogEventVolumeBackupActionVariant,
)
from .audit_log_event_volume_backup_workspace_accessed_variant import (
    AuditLogEventVolumeBackupWorkspaceAccessedVariant,
)
from .audit_log_event_volume_lifecycle_variant import (
    AuditLogEventVolumeLifecycleVariant,
)
from .audit_log_event_workload_vulnerabilities_exported_variant import (
    AuditLogEventWorkloadVulnerabilitiesExportedVariant,
)
from .audit_log_event_workstation_agent_request_variant import (
    AuditLogEventWorkstationAgentRequestVariant,
)
from .audit_log_event_workstation_file_access_variant import (
    AuditLogEventWorkstationFileAccessVariant,
)
from .audit_log_event_workstation_preview_session_variant import (
    AuditLogEventWorkstationPreviewSessionVariant,
)
from .audit_log_event_workstation_terminal_command_variant import (
    AuditLogEventWorkstationTerminalCommandVariant,
)
from .audit_log_event_yggdrasil_process_variant import (
    AuditLogEventYggdrasilProcessVariant,
)

AuditLogEvent: t.TypeAlias = t.Annotated[
    AuditLogEventDataDockOpaEvaluationVariant
    | AuditLogEventSecurityDecisionVariant
    | AuditLogEventConsoleAuthzDecisionVariant
    | AuditLogEventS3GatewayDecisionVariant
    | AuditLogEventS3GatewaySessionIssuedVariant
    | AuditLogEventS3GatewayGateDeniedVariant
    | AuditLogEventS3GatewayAccessSummaryVariant
    | AuditLogEventS3GatewayDelegatedVariant
    | AuditLogEventSftpSessionVariant
    | AuditLogEventAuthzOrganizationPolicyRevokedVariant
    | AuditLogEventAuthzBreakGlassUsedVariant
    | AuditLogEventPlatformAdminActionVariant
    | AuditLogEventRuntimeSecurityAlertVariant
    | AuditLogEventTrinoQueryCompletedVariant
    | AuditLogEventWorkstationAgentRequestVariant
    | AuditLogEventWorkstationTerminalCommandVariant
    | AuditLogEventWorkstationPreviewSessionVariant
    | AuditLogEventWorkstationFileAccessVariant
    | AuditLogEventManagedPostgresqlImportCreatedVariant
    | AuditLogEventVirtualMachineConsoleSessionVariant
    | AuditLogEventContainerAppImageSyncedVariant
    | AuditLogEventObjectStorageOwnerKeyRevealedVariant
    | AuditLogEventObjectStorageUsageCollectedVariant
    | AuditLogEventObjectStorageReplicatedVariant
    | AuditLogEventScmCredentialChangedVariant
    | AuditLogEventAiAgentMatrixReloginRequestedVariant
    | AuditLogEventMatrixBotReloginRequestedVariant
    | AuditLogEventVolumeBackupWorkspaceAccessedVariant
    | AuditLogEventVolumeBackupActionVariant
    | AuditLogEventServiceLinkCreatedVariant
    | AuditLogEventServiceLinkDeletedVariant
    | AuditLogEventNetworkEdgeCutVariant
    | AuditLogEventNetworkEdgeRestoredVariant
    | AuditLogEventVolumeLifecycleVariant
    | AuditLogEventVirtualMachineChangeVariant
    | AuditLogEventArchiveTransferVariant
    | AuditLogEventBucketObjectsCopyVariant
    | AuditLogEventBucketObjectsMoveVariant
    | AuditLogEventPortForwardVariant
    | AuditLogEventPlatformUplinkEventVariant
    | AuditLogEventServiceAccountCredentialsIssuedVariant
    | AuditLogEventKafkaDataPlaneVariant
    | AuditLogEventRedTeamRepositoryRegisteredVariant
    | AuditLogEventRedTeamRunRequestedVariant
    | AuditLogEventRedTeamRunCancelledVariant
    | AuditLogEventRedTeamFindingTriagedVariant
    | AuditLogEventRedTeamFindingsExportedVariant
    | AuditLogEventRedTeamFindingHandedOffVariant
    | AuditLogEventRedTeamSettingsChangedVariant
    | AuditLogEventRedTeamScheduleDisabledVariant
    | AuditLogEventManifestsAppliedVariant
    | AuditLogEventHelmConversionRepositoryRegisteredVariant
    | AuditLogEventHelmConversionRepositoryDeletedVariant
    | AuditLogEventHelmConversionPullRequestsConsentVariant
    | AuditLogEventHelmConversionSettingsUpdatedVariant
    | AuditLogEventHelmConversionRunStartedVariant
    | AuditLogEventHelmConversionRunCancelledVariant
    | AuditLogEventHelmConversionDeliveryAttemptedVariant
    | AuditLogEventHelmConversionBranchPushedVariant
    | AuditLogEventHelmConversionPullRequestOpenedVariant
    | AuditLogEventHelmConversionDeliveryFailedVariant
    | AuditLogEventBucketCreatedVariant
    | AuditLogEventBucketObjectLockUpdatedVariant
    | AuditLogEventBucketLifecycleUpdatedVariant
    | AuditLogEventSftpExposureChangedVariant
    | AuditLogEventSftpAccountCreatedVariant
    | AuditLogEventSftpAccountDeletedVariant
    | AuditLogEventSftpAccountUpdatedVariant
    | AuditLogEventSftpKeyAddedVariant
    | AuditLogEventSftpKeyRevokedVariant
    | AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant
    | AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant
    | AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant
    | AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant
    | AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant
    | AuditLogEventYggdrasilProcessVariant
    | AuditLogEventVirtualDesktopSessionVariant
    | AuditLogEventVirtualDesktopTransportVariant
    | AuditLogEventVirtualDesktopChannelRulesVariant
    | AuditLogEventVirtualDesktopChannelVariant
    | AuditLogEventAccessRequestCreatedVariant
    | AuditLogEventAccessRequestApprovedVariant
    | AuditLogEventAccessRequestApprovalInvalidatedVariant
    | AuditLogEventAccessRequestNarrowedVariant
    | AuditLogEventAccessRequestRejectedVariant
    | AuditLogEventAccessRequestCancelledVariant
    | AuditLogEventAccessRequestReplacedVariant
    | AuditLogEventAccessRelinquishedVariant
    | AuditLogEventAccessRequestExpiredVariant
    | AuditLogEventAccessRequestAppliedVariant
    | AuditLogEventAccessRequestApplyFailedVariant
    | AuditLogEventAccessRequestRetriedVariant
    | AuditLogEventAccessRequestEscalatedVariant
    | AuditLogEventAccessRequestPlatformApprovedVariant
    | AuditLogEventQuotaTemporaryRaiseRevertedVariant
    | AuditLogEventApprovalRuleChangedVariant
    | AuditLogEventTemporaryGrantExpiredVariant
    | AuditLogEventDirectAccessChangeBypassedRuleVariant
    | AuditLogEventDirectAccessChangedVariant
    | AuditLogEventDirectAccessChangeAcknowledgedVariant
    | AuditLogEventServiceAccountSponsorChangedVariant
    | AuditLogEventServiceAccountSponsorLostVariant
    | AuditLogEventSponsoredAccessRemovedVariant
    | AuditLogEventEnvironmentClassifiedVariant
    | AuditLogEventLogInvestigationVariant
    | AuditLogEventCodeSessionActionVariant
    | AuditLogEventArgocdConnectionChangedVariant
    | AuditLogEventArgocdSyncRequestedVariant
    | AuditLogEventArgocdAutoSyncPausedVariant
    | AuditLogEventArgocdAutoSyncResumedVariant
    | AuditLogEventArgocdRevisionChangedVariant
    | AuditLogEventArgocdApplicationDeletedVariant
    | AuditLogEventMcpToolCallVariant
    | AuditLogEventMcpGatewayCallVariant
    | AuditLogEventFederationPeerCallVariant
    | AuditLogEventSecurityRuleChangedVariant
    | AuditLogEventCveRuleChangedVariant
    | AuditLogEventWorkloadVulnerabilitiesExportedVariant
    | AuditLogEventMcpServerChangedVariant
    | AuditLogEventTagsRewriteVariant
    | AuditLogEventEgressListChangedVariant
    | AuditLogEventEgressItemReviewedVariant
    | AuditLogEventEgressOrganizationListChangedVariant
    | AuditLogEventEgressEnvironmentListChangedVariant
    | AuditLogEventEgressOfferAcceptedVariant
    | AuditLogEventEgressEntryExpiringVariant
    | AuditLogEventEgressEntryExpiredVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "data_dock_opa_evaluation": AuditLogEventDataDockOpaEvaluationVariant,
            "security_decision": AuditLogEventSecurityDecisionVariant,
            "console_authz_decision": AuditLogEventConsoleAuthzDecisionVariant,
            "s3_gateway_decision": AuditLogEventS3GatewayDecisionVariant,
            "s3_gateway_session_issued": AuditLogEventS3GatewaySessionIssuedVariant,
            "s3_gateway_gate_denied": AuditLogEventS3GatewayGateDeniedVariant,
            "s3_gateway_access_summary": AuditLogEventS3GatewayAccessSummaryVariant,
            "s3_gateway_delegated": AuditLogEventS3GatewayDelegatedVariant,
            "sftp_session": AuditLogEventSftpSessionVariant,
            "authz_organization_policy_revoked": AuditLogEventAuthzOrganizationPolicyRevokedVariant,
            "authz_break_glass_used": AuditLogEventAuthzBreakGlassUsedVariant,
            "platform_admin_action": AuditLogEventPlatformAdminActionVariant,
            "runtime_security_alert": AuditLogEventRuntimeSecurityAlertVariant,
            "trino_query_completed": AuditLogEventTrinoQueryCompletedVariant,
            "workstation_agent_request": AuditLogEventWorkstationAgentRequestVariant,
            "workstation_terminal_command": AuditLogEventWorkstationTerminalCommandVariant,
            "workstation_preview_session": AuditLogEventWorkstationPreviewSessionVariant,
            "workstation_file_access": AuditLogEventWorkstationFileAccessVariant,
            "managed_postgresql_import_created": AuditLogEventManagedPostgresqlImportCreatedVariant,
            "virtual_machine_console_session": AuditLogEventVirtualMachineConsoleSessionVariant,
            "container_app_image_synced": AuditLogEventContainerAppImageSyncedVariant,
            "object_storage_owner_key_revealed": AuditLogEventObjectStorageOwnerKeyRevealedVariant,
            "object_storage_usage_collected": AuditLogEventObjectStorageUsageCollectedVariant,
            "object_storage_replicated": AuditLogEventObjectStorageReplicatedVariant,
            "scm_credential_changed": AuditLogEventScmCredentialChangedVariant,
            "ai_agent_matrix_relogin_requested": AuditLogEventAiAgentMatrixReloginRequestedVariant,
            "matrix_bot_relogin_requested": AuditLogEventMatrixBotReloginRequestedVariant,
            "volume_backup_workspace_accessed": AuditLogEventVolumeBackupWorkspaceAccessedVariant,
            "volume_backup_action": AuditLogEventVolumeBackupActionVariant,
            "service_link_created": AuditLogEventServiceLinkCreatedVariant,
            "service_link_deleted": AuditLogEventServiceLinkDeletedVariant,
            "network_edge_cut": AuditLogEventNetworkEdgeCutVariant,
            "network_edge_restored": AuditLogEventNetworkEdgeRestoredVariant,
            "volume_lifecycle": AuditLogEventVolumeLifecycleVariant,
            "virtual_machine_change": AuditLogEventVirtualMachineChangeVariant,
            "archive_transfer": AuditLogEventArchiveTransferVariant,
            "bucket_objects_copy": AuditLogEventBucketObjectsCopyVariant,
            "bucket_objects_move": AuditLogEventBucketObjectsMoveVariant,
            "port_forward": AuditLogEventPortForwardVariant,
            "platform_uplink_event": AuditLogEventPlatformUplinkEventVariant,
            "service_account_credentials_issued": AuditLogEventServiceAccountCredentialsIssuedVariant,
            "kafka_data_plane": AuditLogEventKafkaDataPlaneVariant,
            "red_team_repository_registered": AuditLogEventRedTeamRepositoryRegisteredVariant,
            "red_team_run_requested": AuditLogEventRedTeamRunRequestedVariant,
            "red_team_run_cancelled": AuditLogEventRedTeamRunCancelledVariant,
            "red_team_finding_triaged": AuditLogEventRedTeamFindingTriagedVariant,
            "red_team_findings_exported": AuditLogEventRedTeamFindingsExportedVariant,
            "red_team_finding_handed_off": AuditLogEventRedTeamFindingHandedOffVariant,
            "red_team_settings_changed": AuditLogEventRedTeamSettingsChangedVariant,
            "red_team_schedule_disabled": AuditLogEventRedTeamScheduleDisabledVariant,
            "manifests_applied": AuditLogEventManifestsAppliedVariant,
            "helm_conversion_repository_registered": AuditLogEventHelmConversionRepositoryRegisteredVariant,
            "helm_conversion_repository_deleted": AuditLogEventHelmConversionRepositoryDeletedVariant,
            "helm_conversion_pull_requests_consent": AuditLogEventHelmConversionPullRequestsConsentVariant,
            "helm_conversion_settings_updated": AuditLogEventHelmConversionSettingsUpdatedVariant,
            "helm_conversion_run_started": AuditLogEventHelmConversionRunStartedVariant,
            "helm_conversion_run_cancelled": AuditLogEventHelmConversionRunCancelledVariant,
            "helm_conversion_delivery_attempted": AuditLogEventHelmConversionDeliveryAttemptedVariant,
            "helm_conversion_branch_pushed": AuditLogEventHelmConversionBranchPushedVariant,
            "helm_conversion_pull_request_opened": AuditLogEventHelmConversionPullRequestOpenedVariant,
            "helm_conversion_delivery_failed": AuditLogEventHelmConversionDeliveryFailedVariant,
            "bucket_created": AuditLogEventBucketCreatedVariant,
            "bucket_object_lock_updated": AuditLogEventBucketObjectLockUpdatedVariant,
            "bucket_lifecycle_updated": AuditLogEventBucketLifecycleUpdatedVariant,
            "sftp_exposure_changed": AuditLogEventSftpExposureChangedVariant,
            "sftp_account_created": AuditLogEventSftpAccountCreatedVariant,
            "sftp_account_deleted": AuditLogEventSftpAccountDeletedVariant,
            "sftp_account_updated": AuditLogEventSftpAccountUpdatedVariant,
            "sftp_key_added": AuditLogEventSftpKeyAddedVariant,
            "sftp_key_revoked": AuditLogEventSftpKeyRevokedVariant,
            "managed_postgresql_identity_login_enrolled": AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant,
            "managed_postgresql_identity_login_unenrolled": AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant,
            "managed_postgresql_identity_role_password_cleared": AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant,
            "managed_postgresql_temporary_password_issued": AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant,
            "managed_postgresql_temporary_password_revoked": AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant,
            "yggdrasil_process": AuditLogEventYggdrasilProcessVariant,
            "virtual_desktop_session": AuditLogEventVirtualDesktopSessionVariant,
            "virtual_desktop_transport": AuditLogEventVirtualDesktopTransportVariant,
            "virtual_desktop_channel_rules": AuditLogEventVirtualDesktopChannelRulesVariant,
            "virtual_desktop_channel": AuditLogEventVirtualDesktopChannelVariant,
            "access_request_created": AuditLogEventAccessRequestCreatedVariant,
            "access_request_approved": AuditLogEventAccessRequestApprovedVariant,
            "access_request_approval_invalidated": AuditLogEventAccessRequestApprovalInvalidatedVariant,
            "access_request_narrowed": AuditLogEventAccessRequestNarrowedVariant,
            "access_request_rejected": AuditLogEventAccessRequestRejectedVariant,
            "access_request_cancelled": AuditLogEventAccessRequestCancelledVariant,
            "access_request_replaced": AuditLogEventAccessRequestReplacedVariant,
            "access_relinquished": AuditLogEventAccessRelinquishedVariant,
            "access_request_expired": AuditLogEventAccessRequestExpiredVariant,
            "access_request_applied": AuditLogEventAccessRequestAppliedVariant,
            "access_request_apply_failed": AuditLogEventAccessRequestApplyFailedVariant,
            "access_request_retried": AuditLogEventAccessRequestRetriedVariant,
            "access_request_escalated": AuditLogEventAccessRequestEscalatedVariant,
            "access_request_platform_approved": AuditLogEventAccessRequestPlatformApprovedVariant,
            "quota_temporary_raise_reverted": AuditLogEventQuotaTemporaryRaiseRevertedVariant,
            "approval_rule_changed": AuditLogEventApprovalRuleChangedVariant,
            "temporary_grant_expired": AuditLogEventTemporaryGrantExpiredVariant,
            "direct_access_change_bypassed_rule": AuditLogEventDirectAccessChangeBypassedRuleVariant,
            "direct_access_changed": AuditLogEventDirectAccessChangedVariant,
            "direct_access_change_acknowledged": AuditLogEventDirectAccessChangeAcknowledgedVariant,
            "service_account_sponsor_changed": AuditLogEventServiceAccountSponsorChangedVariant,
            "service_account_sponsor_lost": AuditLogEventServiceAccountSponsorLostVariant,
            "sponsored_access_removed": AuditLogEventSponsoredAccessRemovedVariant,
            "environment_classified": AuditLogEventEnvironmentClassifiedVariant,
            "log_investigation": AuditLogEventLogInvestigationVariant,
            "code_session_action": AuditLogEventCodeSessionActionVariant,
            "argocd_connection_changed": AuditLogEventArgocdConnectionChangedVariant,
            "argocd_sync_requested": AuditLogEventArgocdSyncRequestedVariant,
            "argocd_auto_sync_paused": AuditLogEventArgocdAutoSyncPausedVariant,
            "argocd_auto_sync_resumed": AuditLogEventArgocdAutoSyncResumedVariant,
            "argocd_revision_changed": AuditLogEventArgocdRevisionChangedVariant,
            "argocd_application_deleted": AuditLogEventArgocdApplicationDeletedVariant,
            "mcp_tool_call": AuditLogEventMcpToolCallVariant,
            "mcp_gateway_call": AuditLogEventMcpGatewayCallVariant,
            "federation_peer_call": AuditLogEventFederationPeerCallVariant,
            "security_rule_changed": AuditLogEventSecurityRuleChangedVariant,
            "cve_rule_changed": AuditLogEventCveRuleChangedVariant,
            "workload_vulnerabilities_exported": AuditLogEventWorkloadVulnerabilitiesExportedVariant,
            "mcp_server_changed": AuditLogEventMcpServerChangedVariant,
            "tags_rewrite": AuditLogEventTagsRewriteVariant,
            "egress_list_changed": AuditLogEventEgressListChangedVariant,
            "egress_item_reviewed": AuditLogEventEgressItemReviewedVariant,
            "egress_organization_list_changed": AuditLogEventEgressOrganizationListChangedVariant,
            "egress_environment_list_changed": AuditLogEventEgressEnvironmentListChangedVariant,
            "egress_offer_accepted": AuditLogEventEgressOfferAcceptedVariant,
            "egress_entry_expiring": AuditLogEventEgressEntryExpiringVariant,
            "egress_entry_expired": AuditLogEventEgressEntryExpiredVariant,
        },
    ),
]
"""Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""
