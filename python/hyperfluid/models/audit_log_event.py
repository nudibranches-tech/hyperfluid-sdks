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
from .audit_log_event_runtime_security_alert_variant import (
    AuditLogEventRuntimeSecurityAlertVariant,
)
from .audit_log_event_s3_gateway_access_summary_variant import (
    AuditLogEventS3GatewayAccessSummaryVariant,
)
from .audit_log_event_s3_gateway_decision_variant import (
    AuditLogEventS3GatewayDecisionVariant,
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
from .audit_log_event_trino_query_completed_variant import (
    AuditLogEventTrinoQueryCompletedVariant,
)
from .audit_log_event_virtual_machine_console_session_variant import (
    AuditLogEventVirtualMachineConsoleSessionVariant,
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
        },
    ),
]
"""Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""
