// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    audit_log_event_ai_agent_matrix_relogin_requested_variant::AuditLogEventAiAgentMatrixReloginRequestedVariant,
    audit_log_event_authz_break_glass_used_variant::AuditLogEventAuthzBreakGlassUsedVariant,
    audit_log_event_authz_organization_policy_revoked_variant::AuditLogEventAuthzOrganizationPolicyRevokedVariant,
    audit_log_event_console_authz_decision_variant::AuditLogEventConsoleAuthzDecisionVariant,
    audit_log_event_container_app_image_synced_variant::AuditLogEventContainerAppImageSyncedVariant,
    audit_log_event_data_dock_opa_evaluation_variant::AuditLogEventDataDockOpaEvaluationVariant,
    audit_log_event_managed_postgresql_import_created_variant::AuditLogEventManagedPostgresqlImportCreatedVariant,
    audit_log_event_object_storage_owner_key_revealed_variant::AuditLogEventObjectStorageOwnerKeyRevealedVariant,
    audit_log_event_object_storage_replicated_variant::AuditLogEventObjectStorageReplicatedVariant,
    audit_log_event_object_storage_usage_collected_variant::AuditLogEventObjectStorageUsageCollectedVariant,
    audit_log_event_platform_admin_action_variant::AuditLogEventPlatformAdminActionVariant,
    audit_log_event_runtime_security_alert_variant::AuditLogEventRuntimeSecurityAlertVariant,
    audit_log_event_s3_gateway_access_summary_variant::AuditLogEventS3GatewayAccessSummaryVariant,
    audit_log_event_s3_gateway_decision_variant::AuditLogEventS3GatewayDecisionVariant,
    audit_log_event_s3_gateway_gate_denied_variant::AuditLogEventS3GatewayGateDeniedVariant,
    audit_log_event_s3_gateway_session_issued_variant::AuditLogEventS3GatewaySessionIssuedVariant,
    audit_log_event_scm_credential_changed_variant::AuditLogEventScmCredentialChangedVariant,
    audit_log_event_security_decision_variant::AuditLogEventSecurityDecisionVariant,
    audit_log_event_trino_query_completed_variant::AuditLogEventTrinoQueryCompletedVariant,
    audit_log_event_virtual_machine_console_session_variant::AuditLogEventVirtualMachineConsoleSessionVariant,
    audit_log_event_workstation_agent_request_variant::AuditLogEventWorkstationAgentRequestVariant,
    audit_log_event_workstation_file_access_variant::AuditLogEventWorkstationFileAccessVariant,
    audit_log_event_workstation_preview_session_variant::AuditLogEventWorkstationPreviewSessionVariant,
    audit_log_event_workstation_terminal_command_variant::AuditLogEventWorkstationTerminalCommandVariant,
};
use crate::models::codec;

/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum AuditLogEvent {
    DataDockOpaEvaluation(AuditLogEventDataDockOpaEvaluationVariant),
    SecurityDecision(AuditLogEventSecurityDecisionVariant),
    ConsoleAuthzDecision(AuditLogEventConsoleAuthzDecisionVariant),
    S3GatewayDecision(AuditLogEventS3GatewayDecisionVariant),
    S3GatewaySessionIssued(AuditLogEventS3GatewaySessionIssuedVariant),
    S3GatewayGateDenied(AuditLogEventS3GatewayGateDeniedVariant),
    S3GatewayAccessSummary(AuditLogEventS3GatewayAccessSummaryVariant),
    AuthzOrganizationPolicyRevoked(AuditLogEventAuthzOrganizationPolicyRevokedVariant),
    AuthzBreakGlassUsed(AuditLogEventAuthzBreakGlassUsedVariant),
    PlatformAdminAction(AuditLogEventPlatformAdminActionVariant),
    RuntimeSecurityAlert(AuditLogEventRuntimeSecurityAlertVariant),
    TrinoQueryCompleted(AuditLogEventTrinoQueryCompletedVariant),
    WorkstationAgentRequest(AuditLogEventWorkstationAgentRequestVariant),
    WorkstationTerminalCommand(AuditLogEventWorkstationTerminalCommandVariant),
    WorkstationPreviewSession(AuditLogEventWorkstationPreviewSessionVariant),
    WorkstationFileAccess(AuditLogEventWorkstationFileAccessVariant),
    ManagedPostgresqlImportCreated(AuditLogEventManagedPostgresqlImportCreatedVariant),
    VirtualMachineConsoleSession(AuditLogEventVirtualMachineConsoleSessionVariant),
    ContainerAppImageSynced(AuditLogEventContainerAppImageSyncedVariant),
    ObjectStorageOwnerKeyRevealed(AuditLogEventObjectStorageOwnerKeyRevealedVariant),
    ObjectStorageUsageCollected(AuditLogEventObjectStorageUsageCollectedVariant),
    ObjectStorageReplicated(AuditLogEventObjectStorageReplicatedVariant),
    ScmCredentialChanged(AuditLogEventScmCredentialChangedVariant),
    AiAgentMatrixReloginRequested(AuditLogEventAiAgentMatrixReloginRequestedVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl AuditLogEvent {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::DataDockOpaEvaluation(_) => Some("data_dock_opa_evaluation"),
            Self::SecurityDecision(_) => Some("security_decision"),
            Self::ConsoleAuthzDecision(_) => Some("console_authz_decision"),
            Self::S3GatewayDecision(_) => Some("s3_gateway_decision"),
            Self::S3GatewaySessionIssued(_) => Some("s3_gateway_session_issued"),
            Self::S3GatewayGateDenied(_) => Some("s3_gateway_gate_denied"),
            Self::S3GatewayAccessSummary(_) => Some("s3_gateway_access_summary"),
            Self::AuthzOrganizationPolicyRevoked(_) => Some("authz_organization_policy_revoked"),
            Self::AuthzBreakGlassUsed(_) => Some("authz_break_glass_used"),
            Self::PlatformAdminAction(_) => Some("platform_admin_action"),
            Self::RuntimeSecurityAlert(_) => Some("runtime_security_alert"),
            Self::TrinoQueryCompleted(_) => Some("trino_query_completed"),
            Self::WorkstationAgentRequest(_) => Some("workstation_agent_request"),
            Self::WorkstationTerminalCommand(_) => Some("workstation_terminal_command"),
            Self::WorkstationPreviewSession(_) => Some("workstation_preview_session"),
            Self::WorkstationFileAccess(_) => Some("workstation_file_access"),
            Self::ManagedPostgresqlImportCreated(_) => Some("managed_postgresql_import_created"),
            Self::VirtualMachineConsoleSession(_) => Some("virtual_machine_console_session"),
            Self::ContainerAppImageSynced(_) => Some("container_app_image_synced"),
            Self::ObjectStorageOwnerKeyRevealed(_) => Some("object_storage_owner_key_revealed"),
            Self::ObjectStorageUsageCollected(_) => Some("object_storage_usage_collected"),
            Self::ObjectStorageReplicated(_) => Some("object_storage_replicated"),
            Self::ScmCredentialChanged(_) => Some("scm_credential_changed"),
            Self::AiAgentMatrixReloginRequested(_) => Some("ai_agent_matrix_relogin_requested"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<AuditLogEventDataDockOpaEvaluationVariant> for AuditLogEvent {
    fn from(value: AuditLogEventDataDockOpaEvaluationVariant) -> Self {
        Self::DataDockOpaEvaluation(value)
    }
}

impl From<AuditLogEventSecurityDecisionVariant> for AuditLogEvent {
    fn from(value: AuditLogEventSecurityDecisionVariant) -> Self {
        Self::SecurityDecision(value)
    }
}

impl From<AuditLogEventConsoleAuthzDecisionVariant> for AuditLogEvent {
    fn from(value: AuditLogEventConsoleAuthzDecisionVariant) -> Self {
        Self::ConsoleAuthzDecision(value)
    }
}

impl From<AuditLogEventS3GatewayDecisionVariant> for AuditLogEvent {
    fn from(value: AuditLogEventS3GatewayDecisionVariant) -> Self {
        Self::S3GatewayDecision(value)
    }
}

impl From<AuditLogEventS3GatewaySessionIssuedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventS3GatewaySessionIssuedVariant) -> Self {
        Self::S3GatewaySessionIssued(value)
    }
}

impl From<AuditLogEventS3GatewayGateDeniedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventS3GatewayGateDeniedVariant) -> Self {
        Self::S3GatewayGateDenied(value)
    }
}

impl From<AuditLogEventS3GatewayAccessSummaryVariant> for AuditLogEvent {
    fn from(value: AuditLogEventS3GatewayAccessSummaryVariant) -> Self {
        Self::S3GatewayAccessSummary(value)
    }
}

impl From<AuditLogEventAuthzOrganizationPolicyRevokedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventAuthzOrganizationPolicyRevokedVariant) -> Self {
        Self::AuthzOrganizationPolicyRevoked(value)
    }
}

impl From<AuditLogEventAuthzBreakGlassUsedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventAuthzBreakGlassUsedVariant) -> Self {
        Self::AuthzBreakGlassUsed(value)
    }
}

impl From<AuditLogEventPlatformAdminActionVariant> for AuditLogEvent {
    fn from(value: AuditLogEventPlatformAdminActionVariant) -> Self {
        Self::PlatformAdminAction(value)
    }
}

impl From<AuditLogEventRuntimeSecurityAlertVariant> for AuditLogEvent {
    fn from(value: AuditLogEventRuntimeSecurityAlertVariant) -> Self {
        Self::RuntimeSecurityAlert(value)
    }
}

impl From<AuditLogEventTrinoQueryCompletedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventTrinoQueryCompletedVariant) -> Self {
        Self::TrinoQueryCompleted(value)
    }
}

impl From<AuditLogEventWorkstationAgentRequestVariant> for AuditLogEvent {
    fn from(value: AuditLogEventWorkstationAgentRequestVariant) -> Self {
        Self::WorkstationAgentRequest(value)
    }
}

impl From<AuditLogEventWorkstationTerminalCommandVariant> for AuditLogEvent {
    fn from(value: AuditLogEventWorkstationTerminalCommandVariant) -> Self {
        Self::WorkstationTerminalCommand(value)
    }
}

impl From<AuditLogEventWorkstationPreviewSessionVariant> for AuditLogEvent {
    fn from(value: AuditLogEventWorkstationPreviewSessionVariant) -> Self {
        Self::WorkstationPreviewSession(value)
    }
}

impl From<AuditLogEventWorkstationFileAccessVariant> for AuditLogEvent {
    fn from(value: AuditLogEventWorkstationFileAccessVariant) -> Self {
        Self::WorkstationFileAccess(value)
    }
}

impl From<AuditLogEventManagedPostgresqlImportCreatedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventManagedPostgresqlImportCreatedVariant) -> Self {
        Self::ManagedPostgresqlImportCreated(value)
    }
}

impl From<AuditLogEventVirtualMachineConsoleSessionVariant> for AuditLogEvent {
    fn from(value: AuditLogEventVirtualMachineConsoleSessionVariant) -> Self {
        Self::VirtualMachineConsoleSession(value)
    }
}

impl From<AuditLogEventContainerAppImageSyncedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventContainerAppImageSyncedVariant) -> Self {
        Self::ContainerAppImageSynced(value)
    }
}

impl From<AuditLogEventObjectStorageOwnerKeyRevealedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventObjectStorageOwnerKeyRevealedVariant) -> Self {
        Self::ObjectStorageOwnerKeyRevealed(value)
    }
}

impl From<AuditLogEventObjectStorageUsageCollectedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventObjectStorageUsageCollectedVariant) -> Self {
        Self::ObjectStorageUsageCollected(value)
    }
}

impl From<AuditLogEventObjectStorageReplicatedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventObjectStorageReplicatedVariant) -> Self {
        Self::ObjectStorageReplicated(value)
    }
}

impl From<AuditLogEventScmCredentialChangedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventScmCredentialChangedVariant) -> Self {
        Self::ScmCredentialChanged(value)
    }
}

impl From<AuditLogEventAiAgentMatrixReloginRequestedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventAiAgentMatrixReloginRequestedVariant) -> Self {
        Self::AiAgentMatrixReloginRequested(value)
    }
}

impl Serialize for AuditLogEvent {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::DataDockOpaEvaluation(value) => {
                codec::internally_tagged(serializer, "type", "data_dock_opa_evaluation", value)
            }
            Self::SecurityDecision(value) => {
                codec::internally_tagged(serializer, "type", "security_decision", value)
            }
            Self::ConsoleAuthzDecision(value) => {
                codec::internally_tagged(serializer, "type", "console_authz_decision", value)
            }
            Self::S3GatewayDecision(value) => {
                codec::internally_tagged(serializer, "type", "s3_gateway_decision", value)
            }
            Self::S3GatewaySessionIssued(value) => {
                codec::internally_tagged(serializer, "type", "s3_gateway_session_issued", value)
            }
            Self::S3GatewayGateDenied(value) => {
                codec::internally_tagged(serializer, "type", "s3_gateway_gate_denied", value)
            }
            Self::S3GatewayAccessSummary(value) => {
                codec::internally_tagged(serializer, "type", "s3_gateway_access_summary", value)
            }
            Self::AuthzOrganizationPolicyRevoked(value) => codec::internally_tagged(
                serializer,
                "type",
                "authz_organization_policy_revoked",
                value,
            ),
            Self::AuthzBreakGlassUsed(value) => {
                codec::internally_tagged(serializer, "type", "authz_break_glass_used", value)
            }
            Self::PlatformAdminAction(value) => {
                codec::internally_tagged(serializer, "type", "platform_admin_action", value)
            }
            Self::RuntimeSecurityAlert(value) => {
                codec::internally_tagged(serializer, "type", "runtime_security_alert", value)
            }
            Self::TrinoQueryCompleted(value) => {
                codec::internally_tagged(serializer, "type", "trino_query_completed", value)
            }
            Self::WorkstationAgentRequest(value) => {
                codec::internally_tagged(serializer, "type", "workstation_agent_request", value)
            }
            Self::WorkstationTerminalCommand(value) => {
                codec::internally_tagged(serializer, "type", "workstation_terminal_command", value)
            }
            Self::WorkstationPreviewSession(value) => {
                codec::internally_tagged(serializer, "type", "workstation_preview_session", value)
            }
            Self::WorkstationFileAccess(value) => {
                codec::internally_tagged(serializer, "type", "workstation_file_access", value)
            }
            Self::ManagedPostgresqlImportCreated(value) => codec::internally_tagged(
                serializer,
                "type",
                "managed_postgresql_import_created",
                value,
            ),
            Self::VirtualMachineConsoleSession(value) => codec::internally_tagged(
                serializer,
                "type",
                "virtual_machine_console_session",
                value,
            ),
            Self::ContainerAppImageSynced(value) => {
                codec::internally_tagged(serializer, "type", "container_app_image_synced", value)
            }
            Self::ObjectStorageOwnerKeyRevealed(value) => codec::internally_tagged(
                serializer,
                "type",
                "object_storage_owner_key_revealed",
                value,
            ),
            Self::ObjectStorageUsageCollected(value) => codec::internally_tagged(
                serializer,
                "type",
                "object_storage_usage_collected",
                value,
            ),
            Self::ObjectStorageReplicated(value) => {
                codec::internally_tagged(serializer, "type", "object_storage_replicated", value)
            }
            Self::ScmCredentialChanged(value) => {
                codec::internally_tagged(serializer, "type", "scm_credential_changed", value)
            }
            Self::AiAgentMatrixReloginRequested(value) => codec::internally_tagged(
                serializer,
                "type",
                "ai_agent_matrix_relogin_requested",
                value,
            ),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for AuditLogEvent {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "data_dock_opa_evaluation" => Self::DataDockOpaEvaluation(codec::from_value(value)?),
            "security_decision" => Self::SecurityDecision(codec::from_value(value)?),
            "console_authz_decision" => Self::ConsoleAuthzDecision(codec::from_value(value)?),
            "s3_gateway_decision" => Self::S3GatewayDecision(codec::from_value(value)?),
            "s3_gateway_session_issued" => Self::S3GatewaySessionIssued(codec::from_value(value)?),
            "s3_gateway_gate_denied" => Self::S3GatewayGateDenied(codec::from_value(value)?),
            "s3_gateway_access_summary" => Self::S3GatewayAccessSummary(codec::from_value(value)?),
            "authz_organization_policy_revoked" => {
                Self::AuthzOrganizationPolicyRevoked(codec::from_value(value)?)
            }
            "authz_break_glass_used" => Self::AuthzBreakGlassUsed(codec::from_value(value)?),
            "platform_admin_action" => Self::PlatformAdminAction(codec::from_value(value)?),
            "runtime_security_alert" => Self::RuntimeSecurityAlert(codec::from_value(value)?),
            "trino_query_completed" => Self::TrinoQueryCompleted(codec::from_value(value)?),
            "workstation_agent_request" => Self::WorkstationAgentRequest(codec::from_value(value)?),
            "workstation_terminal_command" => {
                Self::WorkstationTerminalCommand(codec::from_value(value)?)
            }
            "workstation_preview_session" => {
                Self::WorkstationPreviewSession(codec::from_value(value)?)
            }
            "workstation_file_access" => Self::WorkstationFileAccess(codec::from_value(value)?),
            "managed_postgresql_import_created" => {
                Self::ManagedPostgresqlImportCreated(codec::from_value(value)?)
            }
            "virtual_machine_console_session" => {
                Self::VirtualMachineConsoleSession(codec::from_value(value)?)
            }
            "container_app_image_synced" => {
                Self::ContainerAppImageSynced(codec::from_value(value)?)
            }
            "object_storage_owner_key_revealed" => {
                Self::ObjectStorageOwnerKeyRevealed(codec::from_value(value)?)
            }
            "object_storage_usage_collected" => {
                Self::ObjectStorageUsageCollected(codec::from_value(value)?)
            }
            "object_storage_replicated" => Self::ObjectStorageReplicated(codec::from_value(value)?),
            "scm_credential_changed" => Self::ScmCredentialChanged(codec::from_value(value)?),
            "ai_agent_matrix_relogin_requested" => {
                Self::AiAgentMatrixReloginRequested(codec::from_value(value)?)
            }
            _ => Self::Unknown(value),
        })
    }
}
