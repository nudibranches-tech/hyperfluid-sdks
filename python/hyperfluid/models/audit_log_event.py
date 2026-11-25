# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .audit_log_event_ai_agent_matrix_relogin_requested_variant import (
    AuditLogEventAiAgentMatrixReloginRequestedVariant,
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
from .audit_log_event_console_authz_decision_variant import (
    AuditLogEventConsoleAuthzDecisionVariant,
)
from .audit_log_event_container_app_image_synced_variant import (
    AuditLogEventContainerAppImageSyncedVariant,
)
from .audit_log_event_data_dock_opa_evaluation_variant import (
    AuditLogEventDataDockOpaEvaluationVariant,
)
from .audit_log_event_managed_postgresql_import_created_variant import (
    AuditLogEventManagedPostgresqlImportCreatedVariant,
)
from .audit_log_event_matrix_bot_relogin_requested_variant import (
    AuditLogEventMatrixBotReloginRequestedVariant,
)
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
from .audit_log_event_service_account_credentials_issued_variant import (
    AuditLogEventServiceAccountCredentialsIssuedVariant,
)
from .audit_log_event_service_link_created_variant import (
    AuditLogEventServiceLinkCreatedVariant,
)
from .audit_log_event_service_link_deleted_variant import (
    AuditLogEventServiceLinkDeletedVariant,
)
from .audit_log_event_trino_query_completed_variant import (
    AuditLogEventTrinoQueryCompletedVariant,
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

AuditLogEvent: t.TypeAlias = t.Annotated[
    AuditLogEventDataDockOpaEvaluationVariant
    | AuditLogEventSecurityDecisionVariant
    | AuditLogEventConsoleAuthzDecisionVariant
    | AuditLogEventS3GatewayDecisionVariant
    | AuditLogEventS3GatewaySessionIssuedVariant
    | AuditLogEventS3GatewayGateDeniedVariant
    | AuditLogEventS3GatewayAccessSummaryVariant
    | AuditLogEventS3GatewayDelegatedVariant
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
    | AuditLogEventPortForwardVariant
    | AuditLogEventPlatformUplinkEventVariant
    | AuditLogEventServiceAccountCredentialsIssuedVariant
    | AuditLogEventRedTeamRepositoryRegisteredVariant
    | AuditLogEventRedTeamRunRequestedVariant
    | AuditLogEventRedTeamRunCancelledVariant
    | AuditLogEventRedTeamFindingTriagedVariant
    | AuditLogEventRedTeamFindingsExportedVariant
    | AuditLogEventRedTeamFindingHandedOffVariant
    | AuditLogEventRedTeamSettingsChangedVariant
    | AuditLogEventRedTeamScheduleDisabledVariant
    | AuditLogEventBucketCreatedVariant
    | AuditLogEventBucketObjectLockUpdatedVariant
    | AuditLogEventBucketLifecycleUpdatedVariant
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
            "port_forward": AuditLogEventPortForwardVariant,
            "platform_uplink_event": AuditLogEventPlatformUplinkEventVariant,
            "service_account_credentials_issued": AuditLogEventServiceAccountCredentialsIssuedVariant,
            "red_team_repository_registered": AuditLogEventRedTeamRepositoryRegisteredVariant,
            "red_team_run_requested": AuditLogEventRedTeamRunRequestedVariant,
            "red_team_run_cancelled": AuditLogEventRedTeamRunCancelledVariant,
            "red_team_finding_triaged": AuditLogEventRedTeamFindingTriagedVariant,
            "red_team_findings_exported": AuditLogEventRedTeamFindingsExportedVariant,
            "red_team_finding_handed_off": AuditLogEventRedTeamFindingHandedOffVariant,
            "red_team_settings_changed": AuditLogEventRedTeamSettingsChangedVariant,
            "red_team_schedule_disabled": AuditLogEventRedTeamScheduleDisabledVariant,
            "bucket_created": AuditLogEventBucketCreatedVariant,
            "bucket_object_lock_updated": AuditLogEventBucketObjectLockUpdatedVariant,
            "bucket_lifecycle_updated": AuditLogEventBucketLifecycleUpdatedVariant,
        },
    ),
]
"""Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""
