// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Security rules the platform sets for an organization.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum SecurityPolicy {
    ContainerAppsGitAutoSync,
    ContainerAppsCommandOverride,
    InvitationLinks,
    DevWorkstationsServiceLinkConsumer,
    PortForward,
    VirtualMachinesPortForward,
    VirtualMachinesUdpUnderStrictMesh,
    ContainerAppsPortForward,
    ManagedPostgresqlPortForward,
    KeyValueCachesPortForward,
    RedTeamAllowedModels,
    VirtualDesktopsClipboard,
    VirtualDesktopsFileTransfer,
    VirtualDesktopsAudio,
    VirtualDesktopsMicrophone,
    VirtualDesktopsDisplayResize,
    VirtualDesktopsDrive,
    VirtualDesktopsRecordingRequired,
    RedTeamMaxProfile,
    RedTeamBranchRuns,
    RedTeamScheduledRuns,
    RedTeamServiceAccountRuns,
    RedTeamPublicRepositories,
    RedTeamFindingsExport,
    RedTeamFixHandoff,
    VolumeBackupsRequired,
    HelmConversionExternalEngine,
    HelmConversionPullRequests,
    CodeExternalModelProviders,
    CodeSessionRetentionDays,
    AccessRequestsMinSensitiveApprovers,
    AccessRequestsApproverNames,
    AccessRequestsMaxDurationHours,
    AccessRequestsPermanent,
    DirectAccessUnderDualApproval,
    EnvironmentDirectory,
    McpAccess,
    McpWriteTools,
    McpHostedAgents,
    DatabasesInternetExposure,
    SignedImagesOnly,
    CrdDocs,
    LogInvestigationAgent,
    AllowedImages,
    AllowedImagesOrgAdditions,
    UserPoolsOpenSignUp,
    UserPoolsWithoutMfa,
    UserPoolsSocialConnections,
    UserPoolsOrganizationConnections,
    HfctlDeviceLogin,
    ManagedPostgresqlIdentityLogin,
    ManagedPostgresqlTemporaryPasswordMaxMinutes,
    InferenceOverflowFederation,
    InferenceOverflowExternal,
    InferenceRequiredCertifications,
    InferenceClientTags,
    LlmAsyncRetentionHours,
    KafkaExternalAccess,
    StreamConnectExternalEndpoints,
    McpGatewayWriteTools,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl SecurityPolicy {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ContainerAppsGitAutoSync => "container_apps_git_auto_sync",
            Self::ContainerAppsCommandOverride => "container_apps_command_override",
            Self::InvitationLinks => "invitation_links",
            Self::DevWorkstationsServiceLinkConsumer => "dev_workstations_service_link_consumer",
            Self::PortForward => "port_forward",
            Self::VirtualMachinesPortForward => "virtual_machines_port_forward",
            Self::VirtualMachinesUdpUnderStrictMesh => "virtual_machines_udp_under_strict_mesh",
            Self::ContainerAppsPortForward => "container_apps_port_forward",
            Self::ManagedPostgresqlPortForward => "managed_postgresql_port_forward",
            Self::KeyValueCachesPortForward => "key_value_caches_port_forward",
            Self::RedTeamAllowedModels => "red_team_allowed_models",
            Self::VirtualDesktopsClipboard => "virtual_desktops_clipboard",
            Self::VirtualDesktopsFileTransfer => "virtual_desktops_file_transfer",
            Self::VirtualDesktopsAudio => "virtual_desktops_audio",
            Self::VirtualDesktopsMicrophone => "virtual_desktops_microphone",
            Self::VirtualDesktopsDisplayResize => "virtual_desktops_display_resize",
            Self::VirtualDesktopsDrive => "virtual_desktops_drive",
            Self::VirtualDesktopsRecordingRequired => "virtual_desktops_recording_required",
            Self::RedTeamMaxProfile => "red_team_max_profile",
            Self::RedTeamBranchRuns => "red_team_branch_runs",
            Self::RedTeamScheduledRuns => "red_team_scheduled_runs",
            Self::RedTeamServiceAccountRuns => "red_team_service_account_runs",
            Self::RedTeamPublicRepositories => "red_team_public_repositories",
            Self::RedTeamFindingsExport => "red_team_findings_export",
            Self::RedTeamFixHandoff => "red_team_fix_handoff",
            Self::VolumeBackupsRequired => "volume_backups_required",
            Self::HelmConversionExternalEngine => "helm_conversion_external_engine",
            Self::HelmConversionPullRequests => "helm_conversion_pull_requests",
            Self::CodeExternalModelProviders => "code_external_model_providers",
            Self::CodeSessionRetentionDays => "code_session_retention_days",
            Self::AccessRequestsMinSensitiveApprovers => "access_requests_min_sensitive_approvers",
            Self::AccessRequestsApproverNames => "access_requests_approver_names",
            Self::AccessRequestsMaxDurationHours => "access_requests_max_duration_hours",
            Self::AccessRequestsPermanent => "access_requests_permanent",
            Self::DirectAccessUnderDualApproval => "direct_access_under_dual_approval",
            Self::EnvironmentDirectory => "environment_directory",
            Self::McpAccess => "mcp_access",
            Self::McpWriteTools => "mcp_write_tools",
            Self::McpHostedAgents => "mcp_hosted_agents",
            Self::DatabasesInternetExposure => "databases_internet_exposure",
            Self::SignedImagesOnly => "signed_images_only",
            Self::CrdDocs => "crd_docs",
            Self::LogInvestigationAgent => "log_investigation_agent",
            Self::AllowedImages => "allowed_images",
            Self::AllowedImagesOrgAdditions => "allowed_images_org_additions",
            Self::UserPoolsOpenSignUp => "user_pools_open_sign_up",
            Self::UserPoolsWithoutMfa => "user_pools_without_mfa",
            Self::UserPoolsSocialConnections => "user_pools_social_connections",
            Self::UserPoolsOrganizationConnections => "user_pools_organization_connections",
            Self::HfctlDeviceLogin => "hfctl_device_login",
            Self::ManagedPostgresqlIdentityLogin => "managed_postgresql_identity_login",
            Self::ManagedPostgresqlTemporaryPasswordMaxMinutes => {
                "managed_postgresql_temporary_password_max_minutes"
            }
            Self::InferenceOverflowFederation => "inference_overflow_federation",
            Self::InferenceOverflowExternal => "inference_overflow_external",
            Self::InferenceRequiredCertifications => "inference_required_certifications",
            Self::InferenceClientTags => "inference_client_tags",
            Self::LlmAsyncRetentionHours => "llm_async_retention_hours",
            Self::KafkaExternalAccess => "kafka_external_access",
            Self::StreamConnectExternalEndpoints => "stream_connect_external_endpoints",
            Self::McpGatewayWriteTools => "mcp_gateway_write_tools",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for SecurityPolicy {
    fn from(value: &str) -> Self {
        match value {
            "container_apps_git_auto_sync" => Self::ContainerAppsGitAutoSync,
            "container_apps_command_override" => Self::ContainerAppsCommandOverride,
            "invitation_links" => Self::InvitationLinks,
            "dev_workstations_service_link_consumer" => Self::DevWorkstationsServiceLinkConsumer,
            "port_forward" => Self::PortForward,
            "virtual_machines_port_forward" => Self::VirtualMachinesPortForward,
            "virtual_machines_udp_under_strict_mesh" => Self::VirtualMachinesUdpUnderStrictMesh,
            "container_apps_port_forward" => Self::ContainerAppsPortForward,
            "managed_postgresql_port_forward" => Self::ManagedPostgresqlPortForward,
            "key_value_caches_port_forward" => Self::KeyValueCachesPortForward,
            "red_team_allowed_models" => Self::RedTeamAllowedModels,
            "virtual_desktops_clipboard" => Self::VirtualDesktopsClipboard,
            "virtual_desktops_file_transfer" => Self::VirtualDesktopsFileTransfer,
            "virtual_desktops_audio" => Self::VirtualDesktopsAudio,
            "virtual_desktops_microphone" => Self::VirtualDesktopsMicrophone,
            "virtual_desktops_display_resize" => Self::VirtualDesktopsDisplayResize,
            "virtual_desktops_drive" => Self::VirtualDesktopsDrive,
            "virtual_desktops_recording_required" => Self::VirtualDesktopsRecordingRequired,
            "red_team_max_profile" => Self::RedTeamMaxProfile,
            "red_team_branch_runs" => Self::RedTeamBranchRuns,
            "red_team_scheduled_runs" => Self::RedTeamScheduledRuns,
            "red_team_service_account_runs" => Self::RedTeamServiceAccountRuns,
            "red_team_public_repositories" => Self::RedTeamPublicRepositories,
            "red_team_findings_export" => Self::RedTeamFindingsExport,
            "red_team_fix_handoff" => Self::RedTeamFixHandoff,
            "volume_backups_required" => Self::VolumeBackupsRequired,
            "helm_conversion_external_engine" => Self::HelmConversionExternalEngine,
            "helm_conversion_pull_requests" => Self::HelmConversionPullRequests,
            "code_external_model_providers" => Self::CodeExternalModelProviders,
            "code_session_retention_days" => Self::CodeSessionRetentionDays,
            "access_requests_min_sensitive_approvers" => Self::AccessRequestsMinSensitiveApprovers,
            "access_requests_approver_names" => Self::AccessRequestsApproverNames,
            "access_requests_max_duration_hours" => Self::AccessRequestsMaxDurationHours,
            "access_requests_permanent" => Self::AccessRequestsPermanent,
            "direct_access_under_dual_approval" => Self::DirectAccessUnderDualApproval,
            "environment_directory" => Self::EnvironmentDirectory,
            "mcp_access" => Self::McpAccess,
            "mcp_write_tools" => Self::McpWriteTools,
            "mcp_hosted_agents" => Self::McpHostedAgents,
            "databases_internet_exposure" => Self::DatabasesInternetExposure,
            "signed_images_only" => Self::SignedImagesOnly,
            "crd_docs" => Self::CrdDocs,
            "log_investigation_agent" => Self::LogInvestigationAgent,
            "allowed_images" => Self::AllowedImages,
            "allowed_images_org_additions" => Self::AllowedImagesOrgAdditions,
            "user_pools_open_sign_up" => Self::UserPoolsOpenSignUp,
            "user_pools_without_mfa" => Self::UserPoolsWithoutMfa,
            "user_pools_social_connections" => Self::UserPoolsSocialConnections,
            "user_pools_organization_connections" => Self::UserPoolsOrganizationConnections,
            "hfctl_device_login" => Self::HfctlDeviceLogin,
            "managed_postgresql_identity_login" => Self::ManagedPostgresqlIdentityLogin,
            "managed_postgresql_temporary_password_max_minutes" => {
                Self::ManagedPostgresqlTemporaryPasswordMaxMinutes
            }
            "inference_overflow_federation" => Self::InferenceOverflowFederation,
            "inference_overflow_external" => Self::InferenceOverflowExternal,
            "inference_required_certifications" => Self::InferenceRequiredCertifications,
            "inference_client_tags" => Self::InferenceClientTags,
            "llm_async_retention_hours" => Self::LlmAsyncRetentionHours,
            "kafka_external_access" => Self::KafkaExternalAccess,
            "stream_connect_external_endpoints" => Self::StreamConnectExternalEndpoints,
            "mcp_gateway_write_tools" => Self::McpGatewayWriteTools,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for SecurityPolicy {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for SecurityPolicy {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for SecurityPolicy {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for SecurityPolicy {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for SecurityPolicy {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for SecurityPolicy {
    fn encode(&self) -> String {
        self.to_string()
    }
}
