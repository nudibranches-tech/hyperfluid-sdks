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
    SftpSession,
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
    VirtualMachineChange,
    ArchiveTransfer,
    BucketObjectsCopy,
    BucketObjectsMove,
    PortForward,
    PlatformUplinkEvent,
    ServiceAccountCredentialsIssued,
    KafkaDataPlane,
    RedTeamRepositoryRegistered,
    RedTeamRunRequested,
    RedTeamRunCancelled,
    RedTeamFindingTriaged,
    RedTeamFindingsExported,
    RedTeamFindingHandedOff,
    RedTeamSettingsChanged,
    RedTeamScheduleDisabled,
    ManifestsApplied,
    HelmConversionRepositoryRegistered,
    HelmConversionRepositoryDeleted,
    HelmConversionPullRequestsConsent,
    HelmConversionSettingsUpdated,
    HelmConversionRunStarted,
    HelmConversionRunCancelled,
    HelmConversionDeliveryAttempted,
    HelmConversionBranchPushed,
    HelmConversionPullRequestOpened,
    HelmConversionDeliveryFailed,
    BucketCreated,
    BucketObjectLockUpdated,
    BucketLifecycleUpdated,
    SftpExposureChanged,
    SftpAccountCreated,
    SftpAccountDeleted,
    SftpAccountUpdated,
    SftpKeyAdded,
    SftpKeyRevoked,
    ManagedPostgresqlIdentityLoginEnrolled,
    ManagedPostgresqlIdentityLoginUnenrolled,
    ManagedPostgresqlIdentityRolePasswordCleared,
    ManagedPostgresqlTemporaryPasswordIssued,
    ManagedPostgresqlTemporaryPasswordRevoked,
    YggdrasilProcess,
    VirtualDesktopSession,
    VirtualDesktopTransport,
    VirtualDesktopChannelRules,
    VirtualDesktopChannel,
    AccessRequestCreated,
    AccessRequestApproved,
    AccessRequestApprovalInvalidated,
    AccessRequestNarrowed,
    AccessRequestRejected,
    AccessRequestCancelled,
    AccessRequestReplaced,
    AccessRelinquished,
    AccessRequestExpired,
    AccessRequestApplied,
    AccessRequestApplyFailed,
    AccessRequestRetried,
    AccessRequestEscalated,
    AccessRequestPlatformApproved,
    QuotaTemporaryRaiseReverted,
    ApprovalRuleChanged,
    TemporaryGrantExpired,
    DirectAccessChangeBypassedRule,
    DirectAccessChanged,
    DirectAccessChangeAcknowledged,
    ServiceAccountSponsorChanged,
    ServiceAccountSponsorLost,
    SponsoredAccessRemoved,
    EnvironmentClassified,
    LogInvestigation,
    CodeSessionAction,
    ArgocdConnectionChanged,
    ArgocdSyncRequested,
    ArgocdAutoSyncPaused,
    ArgocdAutoSyncResumed,
    ArgocdRevisionChanged,
    ArgocdApplicationDeleted,
    McpToolCall,
    McpGatewayCall,
    FederationPeerCall,
    SecurityRuleChanged,
    CveRuleChanged,
    WorkloadVulnerabilitiesExported,
    McpServerChanged,
    TagsRewrite,
    EgressListChanged,
    EgressItemReviewed,
    EgressOrganizationListChanged,
    EgressEnvironmentListChanged,
    EgressOfferAccepted,
    EgressEntryExpiring,
    EgressEntryExpired,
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
            Self::SftpSession => "sftp_session",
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
            Self::VirtualMachineChange => "virtual_machine_change",
            Self::ArchiveTransfer => "archive_transfer",
            Self::BucketObjectsCopy => "bucket_objects_copy",
            Self::BucketObjectsMove => "bucket_objects_move",
            Self::PortForward => "port_forward",
            Self::PlatformUplinkEvent => "platform_uplink_event",
            Self::ServiceAccountCredentialsIssued => "service_account_credentials_issued",
            Self::KafkaDataPlane => "kafka_data_plane",
            Self::RedTeamRepositoryRegistered => "red_team_repository_registered",
            Self::RedTeamRunRequested => "red_team_run_requested",
            Self::RedTeamRunCancelled => "red_team_run_cancelled",
            Self::RedTeamFindingTriaged => "red_team_finding_triaged",
            Self::RedTeamFindingsExported => "red_team_findings_exported",
            Self::RedTeamFindingHandedOff => "red_team_finding_handed_off",
            Self::RedTeamSettingsChanged => "red_team_settings_changed",
            Self::RedTeamScheduleDisabled => "red_team_schedule_disabled",
            Self::ManifestsApplied => "manifests_applied",
            Self::HelmConversionRepositoryRegistered => "helm_conversion_repository_registered",
            Self::HelmConversionRepositoryDeleted => "helm_conversion_repository_deleted",
            Self::HelmConversionPullRequestsConsent => "helm_conversion_pull_requests_consent",
            Self::HelmConversionSettingsUpdated => "helm_conversion_settings_updated",
            Self::HelmConversionRunStarted => "helm_conversion_run_started",
            Self::HelmConversionRunCancelled => "helm_conversion_run_cancelled",
            Self::HelmConversionDeliveryAttempted => "helm_conversion_delivery_attempted",
            Self::HelmConversionBranchPushed => "helm_conversion_branch_pushed",
            Self::HelmConversionPullRequestOpened => "helm_conversion_pull_request_opened",
            Self::HelmConversionDeliveryFailed => "helm_conversion_delivery_failed",
            Self::BucketCreated => "bucket_created",
            Self::BucketObjectLockUpdated => "bucket_object_lock_updated",
            Self::BucketLifecycleUpdated => "bucket_lifecycle_updated",
            Self::SftpExposureChanged => "sftp_exposure_changed",
            Self::SftpAccountCreated => "sftp_account_created",
            Self::SftpAccountDeleted => "sftp_account_deleted",
            Self::SftpAccountUpdated => "sftp_account_updated",
            Self::SftpKeyAdded => "sftp_key_added",
            Self::SftpKeyRevoked => "sftp_key_revoked",
            Self::ManagedPostgresqlIdentityLoginEnrolled => {
                "managed_postgresql_identity_login_enrolled"
            }
            Self::ManagedPostgresqlIdentityLoginUnenrolled => {
                "managed_postgresql_identity_login_unenrolled"
            }
            Self::ManagedPostgresqlIdentityRolePasswordCleared => {
                "managed_postgresql_identity_role_password_cleared"
            }
            Self::ManagedPostgresqlTemporaryPasswordIssued => {
                "managed_postgresql_temporary_password_issued"
            }
            Self::ManagedPostgresqlTemporaryPasswordRevoked => {
                "managed_postgresql_temporary_password_revoked"
            }
            Self::YggdrasilProcess => "yggdrasil_process",
            Self::VirtualDesktopSession => "virtual_desktop_session",
            Self::VirtualDesktopTransport => "virtual_desktop_transport",
            Self::VirtualDesktopChannelRules => "virtual_desktop_channel_rules",
            Self::VirtualDesktopChannel => "virtual_desktop_channel",
            Self::AccessRequestCreated => "access_request_created",
            Self::AccessRequestApproved => "access_request_approved",
            Self::AccessRequestApprovalInvalidated => "access_request_approval_invalidated",
            Self::AccessRequestNarrowed => "access_request_narrowed",
            Self::AccessRequestRejected => "access_request_rejected",
            Self::AccessRequestCancelled => "access_request_cancelled",
            Self::AccessRequestReplaced => "access_request_replaced",
            Self::AccessRelinquished => "access_relinquished",
            Self::AccessRequestExpired => "access_request_expired",
            Self::AccessRequestApplied => "access_request_applied",
            Self::AccessRequestApplyFailed => "access_request_apply_failed",
            Self::AccessRequestRetried => "access_request_retried",
            Self::AccessRequestEscalated => "access_request_escalated",
            Self::AccessRequestPlatformApproved => "access_request_platform_approved",
            Self::QuotaTemporaryRaiseReverted => "quota_temporary_raise_reverted",
            Self::ApprovalRuleChanged => "approval_rule_changed",
            Self::TemporaryGrantExpired => "temporary_grant_expired",
            Self::DirectAccessChangeBypassedRule => "direct_access_change_bypassed_rule",
            Self::DirectAccessChanged => "direct_access_changed",
            Self::DirectAccessChangeAcknowledged => "direct_access_change_acknowledged",
            Self::ServiceAccountSponsorChanged => "service_account_sponsor_changed",
            Self::ServiceAccountSponsorLost => "service_account_sponsor_lost",
            Self::SponsoredAccessRemoved => "sponsored_access_removed",
            Self::EnvironmentClassified => "environment_classified",
            Self::LogInvestigation => "log_investigation",
            Self::CodeSessionAction => "code_session_action",
            Self::ArgocdConnectionChanged => "argocd_connection_changed",
            Self::ArgocdSyncRequested => "argocd_sync_requested",
            Self::ArgocdAutoSyncPaused => "argocd_auto_sync_paused",
            Self::ArgocdAutoSyncResumed => "argocd_auto_sync_resumed",
            Self::ArgocdRevisionChanged => "argocd_revision_changed",
            Self::ArgocdApplicationDeleted => "argocd_application_deleted",
            Self::McpToolCall => "mcp_tool_call",
            Self::McpGatewayCall => "mcp_gateway_call",
            Self::FederationPeerCall => "federation_peer_call",
            Self::SecurityRuleChanged => "security_rule_changed",
            Self::CveRuleChanged => "cve_rule_changed",
            Self::WorkloadVulnerabilitiesExported => "workload_vulnerabilities_exported",
            Self::McpServerChanged => "mcp_server_changed",
            Self::TagsRewrite => "tags_rewrite",
            Self::EgressListChanged => "egress_list_changed",
            Self::EgressItemReviewed => "egress_item_reviewed",
            Self::EgressOrganizationListChanged => "egress_organization_list_changed",
            Self::EgressEnvironmentListChanged => "egress_environment_list_changed",
            Self::EgressOfferAccepted => "egress_offer_accepted",
            Self::EgressEntryExpiring => "egress_entry_expiring",
            Self::EgressEntryExpired => "egress_entry_expired",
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
            "sftp_session" => Self::SftpSession,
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
            "virtual_machine_change" => Self::VirtualMachineChange,
            "archive_transfer" => Self::ArchiveTransfer,
            "bucket_objects_copy" => Self::BucketObjectsCopy,
            "bucket_objects_move" => Self::BucketObjectsMove,
            "port_forward" => Self::PortForward,
            "platform_uplink_event" => Self::PlatformUplinkEvent,
            "service_account_credentials_issued" => Self::ServiceAccountCredentialsIssued,
            "kafka_data_plane" => Self::KafkaDataPlane,
            "red_team_repository_registered" => Self::RedTeamRepositoryRegistered,
            "red_team_run_requested" => Self::RedTeamRunRequested,
            "red_team_run_cancelled" => Self::RedTeamRunCancelled,
            "red_team_finding_triaged" => Self::RedTeamFindingTriaged,
            "red_team_findings_exported" => Self::RedTeamFindingsExported,
            "red_team_finding_handed_off" => Self::RedTeamFindingHandedOff,
            "red_team_settings_changed" => Self::RedTeamSettingsChanged,
            "red_team_schedule_disabled" => Self::RedTeamScheduleDisabled,
            "manifests_applied" => Self::ManifestsApplied,
            "helm_conversion_repository_registered" => Self::HelmConversionRepositoryRegistered,
            "helm_conversion_repository_deleted" => Self::HelmConversionRepositoryDeleted,
            "helm_conversion_pull_requests_consent" => Self::HelmConversionPullRequestsConsent,
            "helm_conversion_settings_updated" => Self::HelmConversionSettingsUpdated,
            "helm_conversion_run_started" => Self::HelmConversionRunStarted,
            "helm_conversion_run_cancelled" => Self::HelmConversionRunCancelled,
            "helm_conversion_delivery_attempted" => Self::HelmConversionDeliveryAttempted,
            "helm_conversion_branch_pushed" => Self::HelmConversionBranchPushed,
            "helm_conversion_pull_request_opened" => Self::HelmConversionPullRequestOpened,
            "helm_conversion_delivery_failed" => Self::HelmConversionDeliveryFailed,
            "bucket_created" => Self::BucketCreated,
            "bucket_object_lock_updated" => Self::BucketObjectLockUpdated,
            "bucket_lifecycle_updated" => Self::BucketLifecycleUpdated,
            "sftp_exposure_changed" => Self::SftpExposureChanged,
            "sftp_account_created" => Self::SftpAccountCreated,
            "sftp_account_deleted" => Self::SftpAccountDeleted,
            "sftp_account_updated" => Self::SftpAccountUpdated,
            "sftp_key_added" => Self::SftpKeyAdded,
            "sftp_key_revoked" => Self::SftpKeyRevoked,
            "managed_postgresql_identity_login_enrolled" => {
                Self::ManagedPostgresqlIdentityLoginEnrolled
            }
            "managed_postgresql_identity_login_unenrolled" => {
                Self::ManagedPostgresqlIdentityLoginUnenrolled
            }
            "managed_postgresql_identity_role_password_cleared" => {
                Self::ManagedPostgresqlIdentityRolePasswordCleared
            }
            "managed_postgresql_temporary_password_issued" => {
                Self::ManagedPostgresqlTemporaryPasswordIssued
            }
            "managed_postgresql_temporary_password_revoked" => {
                Self::ManagedPostgresqlTemporaryPasswordRevoked
            }
            "yggdrasil_process" => Self::YggdrasilProcess,
            "virtual_desktop_session" => Self::VirtualDesktopSession,
            "virtual_desktop_transport" => Self::VirtualDesktopTransport,
            "virtual_desktop_channel_rules" => Self::VirtualDesktopChannelRules,
            "virtual_desktop_channel" => Self::VirtualDesktopChannel,
            "access_request_created" => Self::AccessRequestCreated,
            "access_request_approved" => Self::AccessRequestApproved,
            "access_request_approval_invalidated" => Self::AccessRequestApprovalInvalidated,
            "access_request_narrowed" => Self::AccessRequestNarrowed,
            "access_request_rejected" => Self::AccessRequestRejected,
            "access_request_cancelled" => Self::AccessRequestCancelled,
            "access_request_replaced" => Self::AccessRequestReplaced,
            "access_relinquished" => Self::AccessRelinquished,
            "access_request_expired" => Self::AccessRequestExpired,
            "access_request_applied" => Self::AccessRequestApplied,
            "access_request_apply_failed" => Self::AccessRequestApplyFailed,
            "access_request_retried" => Self::AccessRequestRetried,
            "access_request_escalated" => Self::AccessRequestEscalated,
            "access_request_platform_approved" => Self::AccessRequestPlatformApproved,
            "quota_temporary_raise_reverted" => Self::QuotaTemporaryRaiseReverted,
            "approval_rule_changed" => Self::ApprovalRuleChanged,
            "temporary_grant_expired" => Self::TemporaryGrantExpired,
            "direct_access_change_bypassed_rule" => Self::DirectAccessChangeBypassedRule,
            "direct_access_changed" => Self::DirectAccessChanged,
            "direct_access_change_acknowledged" => Self::DirectAccessChangeAcknowledged,
            "service_account_sponsor_changed" => Self::ServiceAccountSponsorChanged,
            "service_account_sponsor_lost" => Self::ServiceAccountSponsorLost,
            "sponsored_access_removed" => Self::SponsoredAccessRemoved,
            "environment_classified" => Self::EnvironmentClassified,
            "log_investigation" => Self::LogInvestigation,
            "code_session_action" => Self::CodeSessionAction,
            "argocd_connection_changed" => Self::ArgocdConnectionChanged,
            "argocd_sync_requested" => Self::ArgocdSyncRequested,
            "argocd_auto_sync_paused" => Self::ArgocdAutoSyncPaused,
            "argocd_auto_sync_resumed" => Self::ArgocdAutoSyncResumed,
            "argocd_revision_changed" => Self::ArgocdRevisionChanged,
            "argocd_application_deleted" => Self::ArgocdApplicationDeleted,
            "mcp_tool_call" => Self::McpToolCall,
            "mcp_gateway_call" => Self::McpGatewayCall,
            "federation_peer_call" => Self::FederationPeerCall,
            "security_rule_changed" => Self::SecurityRuleChanged,
            "cve_rule_changed" => Self::CveRuleChanged,
            "workload_vulnerabilities_exported" => Self::WorkloadVulnerabilitiesExported,
            "mcp_server_changed" => Self::McpServerChanged,
            "tags_rewrite" => Self::TagsRewrite,
            "egress_list_changed" => Self::EgressListChanged,
            "egress_item_reviewed" => Self::EgressItemReviewed,
            "egress_organization_list_changed" => Self::EgressOrganizationListChanged,
            "egress_environment_list_changed" => Self::EgressEnvironmentListChanged,
            "egress_offer_accepted" => Self::EgressOfferAccepted,
            "egress_entry_expiring" => Self::EgressEntryExpiring,
            "egress_entry_expired" => Self::EgressEntryExpired,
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
