// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Security rules the platform sets for an organization.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SecurityPolicy>))]
public readonly partial record struct SecurityPolicy(string Value) : IStringEnum<SecurityPolicy>
{
    /// <summary><c>container_apps_git_auto_sync</c></summary>
    public static SecurityPolicy ContainerAppsGitAutoSync { get; } = new("container_apps_git_auto_sync");

    /// <summary><c>container_apps_command_override</c></summary>
    public static SecurityPolicy ContainerAppsCommandOverride { get; } = new("container_apps_command_override");

    /// <summary><c>invitation_links</c></summary>
    public static SecurityPolicy InvitationLinks { get; } = new("invitation_links");

    /// <summary><c>dev_workstations_service_link_consumer</c></summary>
    public static SecurityPolicy DevWorkstationsServiceLinkConsumer { get; } =
        new("dev_workstations_service_link_consumer");

    /// <summary><c>port_forward</c></summary>
    public static SecurityPolicy PortForward { get; } = new("port_forward");

    /// <summary><c>virtual_machines_port_forward</c></summary>
    public static SecurityPolicy VirtualMachinesPortForward { get; } = new("virtual_machines_port_forward");

    /// <summary><c>virtual_machines_udp_under_strict_mesh</c></summary>
    public static SecurityPolicy VirtualMachinesUdpUnderStrictMesh { get; } =
        new("virtual_machines_udp_under_strict_mesh");

    /// <summary><c>container_apps_port_forward</c></summary>
    public static SecurityPolicy ContainerAppsPortForward { get; } = new("container_apps_port_forward");

    /// <summary><c>managed_postgresql_port_forward</c></summary>
    public static SecurityPolicy ManagedPostgresqlPortForward { get; } = new("managed_postgresql_port_forward");

    /// <summary><c>key_value_caches_port_forward</c></summary>
    public static SecurityPolicy KeyValueCachesPortForward { get; } = new("key_value_caches_port_forward");

    /// <summary><c>red_team_allowed_models</c></summary>
    public static SecurityPolicy RedTeamAllowedModels { get; } = new("red_team_allowed_models");

    /// <summary><c>virtual_desktops_clipboard</c></summary>
    public static SecurityPolicy VirtualDesktopsClipboard { get; } = new("virtual_desktops_clipboard");

    /// <summary><c>virtual_desktops_file_transfer</c></summary>
    public static SecurityPolicy VirtualDesktopsFileTransfer { get; } = new("virtual_desktops_file_transfer");

    /// <summary><c>virtual_desktops_audio</c></summary>
    public static SecurityPolicy VirtualDesktopsAudio { get; } = new("virtual_desktops_audio");

    /// <summary><c>virtual_desktops_microphone</c></summary>
    public static SecurityPolicy VirtualDesktopsMicrophone { get; } = new("virtual_desktops_microphone");

    /// <summary><c>virtual_desktops_display_resize</c></summary>
    public static SecurityPolicy VirtualDesktopsDisplayResize { get; } = new("virtual_desktops_display_resize");

    /// <summary><c>virtual_desktops_drive</c></summary>
    public static SecurityPolicy VirtualDesktopsDrive { get; } = new("virtual_desktops_drive");

    /// <summary><c>virtual_desktops_recording_required</c></summary>
    public static SecurityPolicy VirtualDesktopsRecordingRequired { get; } = new("virtual_desktops_recording_required");

    /// <summary><c>red_team_max_profile</c></summary>
    public static SecurityPolicy RedTeamMaxProfile { get; } = new("red_team_max_profile");

    /// <summary><c>red_team_branch_runs</c></summary>
    public static SecurityPolicy RedTeamBranchRuns { get; } = new("red_team_branch_runs");

    /// <summary><c>red_team_scheduled_runs</c></summary>
    public static SecurityPolicy RedTeamScheduledRuns { get; } = new("red_team_scheduled_runs");

    /// <summary><c>red_team_service_account_runs</c></summary>
    public static SecurityPolicy RedTeamServiceAccountRuns { get; } = new("red_team_service_account_runs");

    /// <summary><c>red_team_public_repositories</c></summary>
    public static SecurityPolicy RedTeamPublicRepositories { get; } = new("red_team_public_repositories");

    /// <summary><c>red_team_findings_export</c></summary>
    public static SecurityPolicy RedTeamFindingsExport { get; } = new("red_team_findings_export");

    /// <summary><c>red_team_fix_handoff</c></summary>
    public static SecurityPolicy RedTeamFixHandoff { get; } = new("red_team_fix_handoff");

    /// <summary><c>volume_backups_required</c></summary>
    public static SecurityPolicy VolumeBackupsRequired { get; } = new("volume_backups_required");

    /// <summary><c>helm_conversion_external_engine</c></summary>
    public static SecurityPolicy HelmConversionExternalEngine { get; } = new("helm_conversion_external_engine");

    /// <summary><c>helm_conversion_pull_requests</c></summary>
    public static SecurityPolicy HelmConversionPullRequests { get; } = new("helm_conversion_pull_requests");

    /// <summary><c>code_external_model_providers</c></summary>
    public static SecurityPolicy CodeExternalModelProviders { get; } = new("code_external_model_providers");

    /// <summary><c>code_session_retention_days</c></summary>
    public static SecurityPolicy CodeSessionRetentionDays { get; } = new("code_session_retention_days");

    /// <summary><c>access_requests_min_sensitive_approvers</c></summary>
    public static SecurityPolicy AccessRequestsMinSensitiveApprovers { get; } =
        new("access_requests_min_sensitive_approvers");

    /// <summary><c>access_requests_approver_names</c></summary>
    public static SecurityPolicy AccessRequestsApproverNames { get; } = new("access_requests_approver_names");

    /// <summary><c>access_requests_max_duration_hours</c></summary>
    public static SecurityPolicy AccessRequestsMaxDurationHours { get; } = new("access_requests_max_duration_hours");

    /// <summary><c>access_requests_permanent</c></summary>
    public static SecurityPolicy AccessRequestsPermanent { get; } = new("access_requests_permanent");

    /// <summary><c>direct_access_under_dual_approval</c></summary>
    public static SecurityPolicy DirectAccessUnderDualApproval { get; } = new("direct_access_under_dual_approval");

    /// <summary><c>environment_directory</c></summary>
    public static SecurityPolicy EnvironmentDirectory { get; } = new("environment_directory");

    /// <summary><c>mcp_access</c></summary>
    public static SecurityPolicy McpAccess { get; } = new("mcp_access");

    /// <summary><c>mcp_write_tools</c></summary>
    public static SecurityPolicy McpWriteTools { get; } = new("mcp_write_tools");

    /// <summary><c>mcp_hosted_agents</c></summary>
    public static SecurityPolicy McpHostedAgents { get; } = new("mcp_hosted_agents");

    /// <summary><c>databases_internet_exposure</c></summary>
    public static SecurityPolicy DatabasesInternetExposure { get; } = new("databases_internet_exposure");

    /// <summary><c>signed_images_only</c></summary>
    public static SecurityPolicy SignedImagesOnly { get; } = new("signed_images_only");

    /// <summary><c>crd_docs</c></summary>
    public static SecurityPolicy CrdDocs { get; } = new("crd_docs");

    /// <summary><c>log_investigation_agent</c></summary>
    public static SecurityPolicy LogInvestigationAgent { get; } = new("log_investigation_agent");

    /// <summary><c>allowed_images</c></summary>
    public static SecurityPolicy AllowedImages { get; } = new("allowed_images");

    /// <summary><c>allowed_images_org_additions</c></summary>
    public static SecurityPolicy AllowedImagesOrgAdditions { get; } = new("allowed_images_org_additions");

    /// <summary><c>user_pools_open_sign_up</c></summary>
    public static SecurityPolicy UserPoolsOpenSignUp { get; } = new("user_pools_open_sign_up");

    /// <summary><c>user_pools_without_mfa</c></summary>
    public static SecurityPolicy UserPoolsWithoutMfa { get; } = new("user_pools_without_mfa");

    /// <summary><c>user_pools_social_connections</c></summary>
    public static SecurityPolicy UserPoolsSocialConnections { get; } = new("user_pools_social_connections");

    /// <summary><c>user_pools_organization_connections</c></summary>
    public static SecurityPolicy UserPoolsOrganizationConnections { get; } = new("user_pools_organization_connections");

    /// <summary><c>hfctl_device_login</c></summary>
    public static SecurityPolicy HfctlDeviceLogin { get; } = new("hfctl_device_login");

    /// <summary><c>managed_postgresql_identity_login</c></summary>
    public static SecurityPolicy ManagedPostgresqlIdentityLogin { get; } = new("managed_postgresql_identity_login");

    /// <summary><c>managed_postgresql_temporary_password_max_minutes</c></summary>
    public static SecurityPolicy ManagedPostgresqlTemporaryPasswordMaxMinutes { get; } =
        new("managed_postgresql_temporary_password_max_minutes");

    /// <summary><c>inference_overflow_federation</c></summary>
    public static SecurityPolicy InferenceOverflowFederation { get; } = new("inference_overflow_federation");

    /// <summary><c>inference_overflow_external</c></summary>
    public static SecurityPolicy InferenceOverflowExternal { get; } = new("inference_overflow_external");

    /// <summary><c>inference_required_certifications</c></summary>
    public static SecurityPolicy InferenceRequiredCertifications { get; } = new("inference_required_certifications");

    /// <summary><c>inference_client_tags</c></summary>
    public static SecurityPolicy InferenceClientTags { get; } = new("inference_client_tags");

    /// <summary><c>llm_async_retention_hours</c></summary>
    public static SecurityPolicy LlmAsyncRetentionHours { get; } = new("llm_async_retention_hours");

    /// <summary><c>kafka_external_access</c></summary>
    public static SecurityPolicy KafkaExternalAccess { get; } = new("kafka_external_access");

    /// <summary><c>stream_connect_external_endpoints</c></summary>
    public static SecurityPolicy StreamConnectExternalEndpoints { get; } = new("stream_connect_external_endpoints");

    /// <summary><c>mcp_gateway_write_tools</c></summary>
    public static SecurityPolicy McpGatewayWriteTools { get; } = new("mcp_gateway_write_tools");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "container_apps_git_auto_sync"
                or "container_apps_command_override"
                or "invitation_links"
                or "dev_workstations_service_link_consumer"
                or "port_forward"
                or "virtual_machines_port_forward"
                or "virtual_machines_udp_under_strict_mesh"
                or "container_apps_port_forward"
                or "managed_postgresql_port_forward"
                or "key_value_caches_port_forward"
                or "red_team_allowed_models"
                or "virtual_desktops_clipboard"
                or "virtual_desktops_file_transfer"
                or "virtual_desktops_audio"
                or "virtual_desktops_microphone"
                or "virtual_desktops_display_resize"
                or "virtual_desktops_drive"
                or "virtual_desktops_recording_required"
                or "red_team_max_profile"
                or "red_team_branch_runs"
                or "red_team_scheduled_runs"
                or "red_team_service_account_runs"
                or "red_team_public_repositories"
                or "red_team_findings_export"
                or "red_team_fix_handoff"
                or "volume_backups_required"
                or "helm_conversion_external_engine"
                or "helm_conversion_pull_requests"
                or "code_external_model_providers"
                or "code_session_retention_days"
                or "access_requests_min_sensitive_approvers"
                or "access_requests_approver_names"
                or "access_requests_max_duration_hours"
                or "access_requests_permanent"
                or "direct_access_under_dual_approval"
                or "environment_directory"
                or "mcp_access"
                or "mcp_write_tools"
                or "mcp_hosted_agents"
                or "databases_internet_exposure"
                or "signed_images_only"
                or "crd_docs"
                or "log_investigation_agent"
                or "allowed_images"
                or "allowed_images_org_additions"
                or "user_pools_open_sign_up"
                or "user_pools_without_mfa"
                or "user_pools_social_connections"
                or "user_pools_organization_connections"
                or "hfctl_device_login"
                or "managed_postgresql_identity_login"
                or "managed_postgresql_temporary_password_max_minutes"
                or "inference_overflow_federation"
                or "inference_overflow_external"
                or "inference_required_certifications"
                or "inference_client_tags"
                or "llm_async_retention_hours"
                or "kafka_external_access"
                or "stream_connect_external_endpoints"
                or "mcp_gateway_write_tools";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>container_apps_git_auto_sync</c></summary>
        public const string ContainerAppsGitAutoSync = "container_apps_git_auto_sync";

        /// <summary><c>container_apps_command_override</c></summary>
        public const string ContainerAppsCommandOverride = "container_apps_command_override";

        /// <summary><c>invitation_links</c></summary>
        public const string InvitationLinks = "invitation_links";

        /// <summary><c>dev_workstations_service_link_consumer</c></summary>
        public const string DevWorkstationsServiceLinkConsumer = "dev_workstations_service_link_consumer";

        /// <summary><c>port_forward</c></summary>
        public const string PortForward = "port_forward";

        /// <summary><c>virtual_machines_port_forward</c></summary>
        public const string VirtualMachinesPortForward = "virtual_machines_port_forward";

        /// <summary><c>virtual_machines_udp_under_strict_mesh</c></summary>
        public const string VirtualMachinesUdpUnderStrictMesh = "virtual_machines_udp_under_strict_mesh";

        /// <summary><c>container_apps_port_forward</c></summary>
        public const string ContainerAppsPortForward = "container_apps_port_forward";

        /// <summary><c>managed_postgresql_port_forward</c></summary>
        public const string ManagedPostgresqlPortForward = "managed_postgresql_port_forward";

        /// <summary><c>key_value_caches_port_forward</c></summary>
        public const string KeyValueCachesPortForward = "key_value_caches_port_forward";

        /// <summary><c>red_team_allowed_models</c></summary>
        public const string RedTeamAllowedModels = "red_team_allowed_models";

        /// <summary><c>virtual_desktops_clipboard</c></summary>
        public const string VirtualDesktopsClipboard = "virtual_desktops_clipboard";

        /// <summary><c>virtual_desktops_file_transfer</c></summary>
        public const string VirtualDesktopsFileTransfer = "virtual_desktops_file_transfer";

        /// <summary><c>virtual_desktops_audio</c></summary>
        public const string VirtualDesktopsAudio = "virtual_desktops_audio";

        /// <summary><c>virtual_desktops_microphone</c></summary>
        public const string VirtualDesktopsMicrophone = "virtual_desktops_microphone";

        /// <summary><c>virtual_desktops_display_resize</c></summary>
        public const string VirtualDesktopsDisplayResize = "virtual_desktops_display_resize";

        /// <summary><c>virtual_desktops_drive</c></summary>
        public const string VirtualDesktopsDrive = "virtual_desktops_drive";

        /// <summary><c>virtual_desktops_recording_required</c></summary>
        public const string VirtualDesktopsRecordingRequired = "virtual_desktops_recording_required";

        /// <summary><c>red_team_max_profile</c></summary>
        public const string RedTeamMaxProfile = "red_team_max_profile";

        /// <summary><c>red_team_branch_runs</c></summary>
        public const string RedTeamBranchRuns = "red_team_branch_runs";

        /// <summary><c>red_team_scheduled_runs</c></summary>
        public const string RedTeamScheduledRuns = "red_team_scheduled_runs";

        /// <summary><c>red_team_service_account_runs</c></summary>
        public const string RedTeamServiceAccountRuns = "red_team_service_account_runs";

        /// <summary><c>red_team_public_repositories</c></summary>
        public const string RedTeamPublicRepositories = "red_team_public_repositories";

        /// <summary><c>red_team_findings_export</c></summary>
        public const string RedTeamFindingsExport = "red_team_findings_export";

        /// <summary><c>red_team_fix_handoff</c></summary>
        public const string RedTeamFixHandoff = "red_team_fix_handoff";

        /// <summary><c>volume_backups_required</c></summary>
        public const string VolumeBackupsRequired = "volume_backups_required";

        /// <summary><c>helm_conversion_external_engine</c></summary>
        public const string HelmConversionExternalEngine = "helm_conversion_external_engine";

        /// <summary><c>helm_conversion_pull_requests</c></summary>
        public const string HelmConversionPullRequests = "helm_conversion_pull_requests";

        /// <summary><c>code_external_model_providers</c></summary>
        public const string CodeExternalModelProviders = "code_external_model_providers";

        /// <summary><c>code_session_retention_days</c></summary>
        public const string CodeSessionRetentionDays = "code_session_retention_days";

        /// <summary><c>access_requests_min_sensitive_approvers</c></summary>
        public const string AccessRequestsMinSensitiveApprovers = "access_requests_min_sensitive_approvers";

        /// <summary><c>access_requests_approver_names</c></summary>
        public const string AccessRequestsApproverNames = "access_requests_approver_names";

        /// <summary><c>access_requests_max_duration_hours</c></summary>
        public const string AccessRequestsMaxDurationHours = "access_requests_max_duration_hours";

        /// <summary><c>access_requests_permanent</c></summary>
        public const string AccessRequestsPermanent = "access_requests_permanent";

        /// <summary><c>direct_access_under_dual_approval</c></summary>
        public const string DirectAccessUnderDualApproval = "direct_access_under_dual_approval";

        /// <summary><c>environment_directory</c></summary>
        public const string EnvironmentDirectory = "environment_directory";

        /// <summary><c>mcp_access</c></summary>
        public const string McpAccess = "mcp_access";

        /// <summary><c>mcp_write_tools</c></summary>
        public const string McpWriteTools = "mcp_write_tools";

        /// <summary><c>mcp_hosted_agents</c></summary>
        public const string McpHostedAgents = "mcp_hosted_agents";

        /// <summary><c>databases_internet_exposure</c></summary>
        public const string DatabasesInternetExposure = "databases_internet_exposure";

        /// <summary><c>signed_images_only</c></summary>
        public const string SignedImagesOnly = "signed_images_only";

        /// <summary><c>crd_docs</c></summary>
        public const string CrdDocs = "crd_docs";

        /// <summary><c>log_investigation_agent</c></summary>
        public const string LogInvestigationAgent = "log_investigation_agent";

        /// <summary><c>allowed_images</c></summary>
        public const string AllowedImages = "allowed_images";

        /// <summary><c>allowed_images_org_additions</c></summary>
        public const string AllowedImagesOrgAdditions = "allowed_images_org_additions";

        /// <summary><c>user_pools_open_sign_up</c></summary>
        public const string UserPoolsOpenSignUp = "user_pools_open_sign_up";

        /// <summary><c>user_pools_without_mfa</c></summary>
        public const string UserPoolsWithoutMfa = "user_pools_without_mfa";

        /// <summary><c>user_pools_social_connections</c></summary>
        public const string UserPoolsSocialConnections = "user_pools_social_connections";

        /// <summary><c>user_pools_organization_connections</c></summary>
        public const string UserPoolsOrganizationConnections = "user_pools_organization_connections";

        /// <summary><c>hfctl_device_login</c></summary>
        public const string HfctlDeviceLogin = "hfctl_device_login";

        /// <summary><c>managed_postgresql_identity_login</c></summary>
        public const string ManagedPostgresqlIdentityLogin = "managed_postgresql_identity_login";

        /// <summary><c>managed_postgresql_temporary_password_max_minutes</c></summary>
        public const string ManagedPostgresqlTemporaryPasswordMaxMinutes =
            "managed_postgresql_temporary_password_max_minutes";

        /// <summary><c>inference_overflow_federation</c></summary>
        public const string InferenceOverflowFederation = "inference_overflow_federation";

        /// <summary><c>inference_overflow_external</c></summary>
        public const string InferenceOverflowExternal = "inference_overflow_external";

        /// <summary><c>inference_required_certifications</c></summary>
        public const string InferenceRequiredCertifications = "inference_required_certifications";

        /// <summary><c>inference_client_tags</c></summary>
        public const string InferenceClientTags = "inference_client_tags";

        /// <summary><c>llm_async_retention_hours</c></summary>
        public const string LlmAsyncRetentionHours = "llm_async_retention_hours";

        /// <summary><c>kafka_external_access</c></summary>
        public const string KafkaExternalAccess = "kafka_external_access";

        /// <summary><c>stream_connect_external_endpoints</c></summary>
        public const string StreamConnectExternalEndpoints = "stream_connect_external_endpoints";

        /// <summary><c>mcp_gateway_write_tools</c></summary>
        public const string McpGatewayWriteTools = "mcp_gateway_write_tools";
    }

    static SecurityPolicy IStringEnum<SecurityPolicy>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SecurityPolicy(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
