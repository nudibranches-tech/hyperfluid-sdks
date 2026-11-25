// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AuditLogEventType {
    DataDockOpaEvaluation,
    SecurityDecision,
    ConsoleAuthzDecision,
    S3GatewayDecision,
    AuthzOrganizationPolicyRevoked,
    AuthzBreakGlassUsed,
    S3GatewaySessionIssued,
    S3GatewayGateDenied,
    S3GatewayAccessSummary,
    S3GatewayDelegated,
    PlatformAdminAction,
    RuntimeSecurityAlert,
    TrinoQueryCompleted,
    WorkstationAgentRequest,
    WorkstationTerminalCommand,
    WorkstationPreviewSession,
    WorkstationFileAccess,
    ManagedPostgresqlImportCreated,
    VirtualMachineConsoleSession,
    ContainerAppImageSynced,
    ObjectStorageOwnerKeyRevealed,
    ObjectStorageUsageCollected,
    ObjectStorageReplicated,
    ScmCredentialChanged,
    AiAgentMatrixReloginRequested,
    MatrixBotReloginRequested,
    VolumeBackupWorkspaceAccessed,
    VolumeBackupAction,
    ServiceLinkCreated,
    ServiceLinkDeleted,
    NetworkEdgeCut,
    NetworkEdgeRestored,
    VolumeLifecycle,
    PortForward,
    PlatformUplinkEvent,
    ServiceAccountCredentialsIssued,
    RedTeamRepositoryRegistered,
    RedTeamRunRequested,
    RedTeamRunCancelled,
    RedTeamFindingTriaged,
    RedTeamFindingsExported,
    RedTeamFindingHandedOff,
    RedTeamSettingsChanged,
    RedTeamScheduleDisabled,
    BucketCreated,
    BucketObjectLockUpdated,
    BucketLifecycleUpdated,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl AuditLogEventType {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::DataDockOpaEvaluation => "data_dock_opa_evaluation",
            Self::SecurityDecision => "security_decision",
            Self::ConsoleAuthzDecision => "console_authz_decision",
            Self::S3GatewayDecision => "s3_gateway_decision",
            Self::AuthzOrganizationPolicyRevoked => "authz_organization_policy_revoked",
            Self::AuthzBreakGlassUsed => "authz_break_glass_used",
            Self::S3GatewaySessionIssued => "s3_gateway_session_issued",
            Self::S3GatewayGateDenied => "s3_gateway_gate_denied",
            Self::S3GatewayAccessSummary => "s3_gateway_access_summary",
            Self::S3GatewayDelegated => "s3_gateway_delegated",
            Self::PlatformAdminAction => "platform_admin_action",
            Self::RuntimeSecurityAlert => "runtime_security_alert",
            Self::TrinoQueryCompleted => "trino_query_completed",
            Self::WorkstationAgentRequest => "workstation_agent_request",
            Self::WorkstationTerminalCommand => "workstation_terminal_command",
            Self::WorkstationPreviewSession => "workstation_preview_session",
            Self::WorkstationFileAccess => "workstation_file_access",
            Self::ManagedPostgresqlImportCreated => "managed_postgresql_import_created",
            Self::VirtualMachineConsoleSession => "virtual_machine_console_session",
            Self::ContainerAppImageSynced => "container_app_image_synced",
            Self::ObjectStorageOwnerKeyRevealed => "object_storage_owner_key_revealed",
            Self::ObjectStorageUsageCollected => "object_storage_usage_collected",
            Self::ObjectStorageReplicated => "object_storage_replicated",
            Self::ScmCredentialChanged => "scm_credential_changed",
            Self::AiAgentMatrixReloginRequested => "ai_agent_matrix_relogin_requested",
            Self::MatrixBotReloginRequested => "matrix_bot_relogin_requested",
            Self::VolumeBackupWorkspaceAccessed => "volume_backup_workspace_accessed",
            Self::VolumeBackupAction => "volume_backup_action",
            Self::ServiceLinkCreated => "service_link_created",
            Self::ServiceLinkDeleted => "service_link_deleted",
            Self::NetworkEdgeCut => "network_edge_cut",
            Self::NetworkEdgeRestored => "network_edge_restored",
            Self::VolumeLifecycle => "volume_lifecycle",
            Self::PortForward => "port_forward",
            Self::PlatformUplinkEvent => "platform_uplink_event",
            Self::ServiceAccountCredentialsIssued => "service_account_credentials_issued",
            Self::RedTeamRepositoryRegistered => "red_team_repository_registered",
            Self::RedTeamRunRequested => "red_team_run_requested",
            Self::RedTeamRunCancelled => "red_team_run_cancelled",
            Self::RedTeamFindingTriaged => "red_team_finding_triaged",
            Self::RedTeamFindingsExported => "red_team_findings_exported",
            Self::RedTeamFindingHandedOff => "red_team_finding_handed_off",
            Self::RedTeamSettingsChanged => "red_team_settings_changed",
            Self::RedTeamScheduleDisabled => "red_team_schedule_disabled",
            Self::BucketCreated => "bucket_created",
            Self::BucketObjectLockUpdated => "bucket_object_lock_updated",
            Self::BucketLifecycleUpdated => "bucket_lifecycle_updated",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for AuditLogEventType {
    fn from(value: &str) -> Self {
        match value {
            "data_dock_opa_evaluation" => Self::DataDockOpaEvaluation,
            "security_decision" => Self::SecurityDecision,
            "console_authz_decision" => Self::ConsoleAuthzDecision,
            "s3_gateway_decision" => Self::S3GatewayDecision,
            "authz_organization_policy_revoked" => Self::AuthzOrganizationPolicyRevoked,
            "authz_break_glass_used" => Self::AuthzBreakGlassUsed,
            "s3_gateway_session_issued" => Self::S3GatewaySessionIssued,
            "s3_gateway_gate_denied" => Self::S3GatewayGateDenied,
            "s3_gateway_access_summary" => Self::S3GatewayAccessSummary,
            "s3_gateway_delegated" => Self::S3GatewayDelegated,
            "platform_admin_action" => Self::PlatformAdminAction,
            "runtime_security_alert" => Self::RuntimeSecurityAlert,
            "trino_query_completed" => Self::TrinoQueryCompleted,
            "workstation_agent_request" => Self::WorkstationAgentRequest,
            "workstation_terminal_command" => Self::WorkstationTerminalCommand,
            "workstation_preview_session" => Self::WorkstationPreviewSession,
            "workstation_file_access" => Self::WorkstationFileAccess,
            "managed_postgresql_import_created" => Self::ManagedPostgresqlImportCreated,
            "virtual_machine_console_session" => Self::VirtualMachineConsoleSession,
            "container_app_image_synced" => Self::ContainerAppImageSynced,
            "object_storage_owner_key_revealed" => Self::ObjectStorageOwnerKeyRevealed,
            "object_storage_usage_collected" => Self::ObjectStorageUsageCollected,
            "object_storage_replicated" => Self::ObjectStorageReplicated,
            "scm_credential_changed" => Self::ScmCredentialChanged,
            "ai_agent_matrix_relogin_requested" => Self::AiAgentMatrixReloginRequested,
            "matrix_bot_relogin_requested" => Self::MatrixBotReloginRequested,
            "volume_backup_workspace_accessed" => Self::VolumeBackupWorkspaceAccessed,
            "volume_backup_action" => Self::VolumeBackupAction,
            "service_link_created" => Self::ServiceLinkCreated,
            "service_link_deleted" => Self::ServiceLinkDeleted,
            "network_edge_cut" => Self::NetworkEdgeCut,
            "network_edge_restored" => Self::NetworkEdgeRestored,
            "volume_lifecycle" => Self::VolumeLifecycle,
            "port_forward" => Self::PortForward,
            "platform_uplink_event" => Self::PlatformUplinkEvent,
            "service_account_credentials_issued" => Self::ServiceAccountCredentialsIssued,
            "red_team_repository_registered" => Self::RedTeamRepositoryRegistered,
            "red_team_run_requested" => Self::RedTeamRunRequested,
            "red_team_run_cancelled" => Self::RedTeamRunCancelled,
            "red_team_finding_triaged" => Self::RedTeamFindingTriaged,
            "red_team_findings_exported" => Self::RedTeamFindingsExported,
            "red_team_finding_handed_off" => Self::RedTeamFindingHandedOff,
            "red_team_settings_changed" => Self::RedTeamSettingsChanged,
            "red_team_schedule_disabled" => Self::RedTeamScheduleDisabled,
            "bucket_created" => Self::BucketCreated,
            "bucket_object_lock_updated" => Self::BucketObjectLockUpdated,
            "bucket_lifecycle_updated" => Self::BucketLifecycleUpdated,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for AuditLogEventType {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AuditLogEventType {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AuditLogEventType {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AuditLogEventType {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AuditLogEventType {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AuditLogEventType {
    fn encode(&self) -> String {
        self.to_string()
    }
}
