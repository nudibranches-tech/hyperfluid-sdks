// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AuditLogEventType>))]
public readonly partial record struct AuditLogEventType(string Value) : IStringEnum<AuditLogEventType>
{
    /// <summary><c>data_dock_opa_evaluation</c></summary>
    public static AuditLogEventType DataDockOpaEvaluation { get; } = new("data_dock_opa_evaluation");

    /// <summary><c>security_decision</c></summary>
    public static AuditLogEventType SecurityDecision { get; } = new("security_decision");

    /// <summary><c>console_authz_decision</c></summary>
    public static AuditLogEventType ConsoleAuthzDecision { get; } = new("console_authz_decision");

    /// <summary><c>s3_gateway_decision</c></summary>
    public static AuditLogEventType S3GatewayDecision { get; } = new("s3_gateway_decision");

    /// <summary><c>authz_organization_policy_revoked</c></summary>
    public static AuditLogEventType AuthzOrganizationPolicyRevoked { get; } = new("authz_organization_policy_revoked");

    /// <summary><c>authz_break_glass_used</c></summary>
    public static AuditLogEventType AuthzBreakGlassUsed { get; } = new("authz_break_glass_used");

    /// <summary><c>s3_gateway_session_issued</c></summary>
    public static AuditLogEventType S3GatewaySessionIssued { get; } = new("s3_gateway_session_issued");

    /// <summary><c>s3_gateway_gate_denied</c></summary>
    public static AuditLogEventType S3GatewayGateDenied { get; } = new("s3_gateway_gate_denied");

    /// <summary><c>s3_gateway_access_summary</c></summary>
    public static AuditLogEventType S3GatewayAccessSummary { get; } = new("s3_gateway_access_summary");

    /// <summary><c>s3_gateway_delegated</c></summary>
    public static AuditLogEventType S3GatewayDelegated { get; } = new("s3_gateway_delegated");

    /// <summary><c>sftp_session</c></summary>
    public static AuditLogEventType SftpSession { get; } = new("sftp_session");

    /// <summary><c>platform_admin_action</c></summary>
    public static AuditLogEventType PlatformAdminAction { get; } = new("platform_admin_action");

    /// <summary><c>runtime_security_alert</c></summary>
    public static AuditLogEventType RuntimeSecurityAlert { get; } = new("runtime_security_alert");

    /// <summary><c>trino_query_completed</c></summary>
    public static AuditLogEventType TrinoQueryCompleted { get; } = new("trino_query_completed");

    /// <summary><c>workstation_agent_request</c></summary>
    public static AuditLogEventType WorkstationAgentRequest { get; } = new("workstation_agent_request");

    /// <summary><c>workstation_terminal_command</c></summary>
    public static AuditLogEventType WorkstationTerminalCommand { get; } = new("workstation_terminal_command");

    /// <summary><c>workstation_preview_session</c></summary>
    public static AuditLogEventType WorkstationPreviewSession { get; } = new("workstation_preview_session");

    /// <summary><c>workstation_file_access</c></summary>
    public static AuditLogEventType WorkstationFileAccess { get; } = new("workstation_file_access");

    /// <summary><c>managed_postgresql_import_created</c></summary>
    public static AuditLogEventType ManagedPostgresqlImportCreated { get; } = new("managed_postgresql_import_created");

    /// <summary><c>virtual_machine_console_session</c></summary>
    public static AuditLogEventType VirtualMachineConsoleSession { get; } = new("virtual_machine_console_session");

    /// <summary><c>container_app_image_synced</c></summary>
    public static AuditLogEventType ContainerAppImageSynced { get; } = new("container_app_image_synced");

    /// <summary><c>object_storage_owner_key_revealed</c></summary>
    public static AuditLogEventType ObjectStorageOwnerKeyRevealed { get; } = new("object_storage_owner_key_revealed");

    /// <summary><c>object_storage_usage_collected</c></summary>
    public static AuditLogEventType ObjectStorageUsageCollected { get; } = new("object_storage_usage_collected");

    /// <summary><c>object_storage_replicated</c></summary>
    public static AuditLogEventType ObjectStorageReplicated { get; } = new("object_storage_replicated");

    /// <summary><c>scm_credential_changed</c></summary>
    public static AuditLogEventType ScmCredentialChanged { get; } = new("scm_credential_changed");

    /// <summary><c>ai_agent_matrix_relogin_requested</c></summary>
    public static AuditLogEventType AiAgentMatrixReloginRequested { get; } = new("ai_agent_matrix_relogin_requested");

    /// <summary><c>matrix_bot_relogin_requested</c></summary>
    public static AuditLogEventType MatrixBotReloginRequested { get; } = new("matrix_bot_relogin_requested");

    /// <summary><c>volume_backup_workspace_accessed</c></summary>
    public static AuditLogEventType VolumeBackupWorkspaceAccessed { get; } = new("volume_backup_workspace_accessed");

    /// <summary><c>volume_backup_action</c></summary>
    public static AuditLogEventType VolumeBackupAction { get; } = new("volume_backup_action");

    /// <summary><c>service_link_created</c></summary>
    public static AuditLogEventType ServiceLinkCreated { get; } = new("service_link_created");

    /// <summary><c>service_link_deleted</c></summary>
    public static AuditLogEventType ServiceLinkDeleted { get; } = new("service_link_deleted");

    /// <summary><c>network_edge_cut</c></summary>
    public static AuditLogEventType NetworkEdgeCut { get; } = new("network_edge_cut");

    /// <summary><c>network_edge_restored</c></summary>
    public static AuditLogEventType NetworkEdgeRestored { get; } = new("network_edge_restored");

    /// <summary><c>volume_lifecycle</c></summary>
    public static AuditLogEventType VolumeLifecycle { get; } = new("volume_lifecycle");

    /// <summary><c>virtual_machine_change</c></summary>
    public static AuditLogEventType VirtualMachineChange { get; } = new("virtual_machine_change");

    /// <summary><c>archive_transfer</c></summary>
    public static AuditLogEventType ArchiveTransfer { get; } = new("archive_transfer");

    /// <summary><c>bucket_objects_copy</c></summary>
    public static AuditLogEventType BucketObjectsCopy { get; } = new("bucket_objects_copy");

    /// <summary><c>bucket_objects_move</c></summary>
    public static AuditLogEventType BucketObjectsMove { get; } = new("bucket_objects_move");

    /// <summary><c>port_forward</c></summary>
    public static AuditLogEventType PortForward { get; } = new("port_forward");

    /// <summary><c>platform_uplink_event</c></summary>
    public static AuditLogEventType PlatformUplinkEvent { get; } = new("platform_uplink_event");

    /// <summary><c>service_account_credentials_issued</c></summary>
    public static AuditLogEventType ServiceAccountCredentialsIssued { get; } =
        new("service_account_credentials_issued");

    /// <summary><c>kafka_data_plane</c></summary>
    public static AuditLogEventType KafkaDataPlane { get; } = new("kafka_data_plane");

    /// <summary><c>red_team_repository_registered</c></summary>
    public static AuditLogEventType RedTeamRepositoryRegistered { get; } = new("red_team_repository_registered");

    /// <summary><c>red_team_run_requested</c></summary>
    public static AuditLogEventType RedTeamRunRequested { get; } = new("red_team_run_requested");

    /// <summary><c>red_team_run_cancelled</c></summary>
    public static AuditLogEventType RedTeamRunCancelled { get; } = new("red_team_run_cancelled");

    /// <summary><c>red_team_finding_triaged</c></summary>
    public static AuditLogEventType RedTeamFindingTriaged { get; } = new("red_team_finding_triaged");

    /// <summary><c>red_team_findings_exported</c></summary>
    public static AuditLogEventType RedTeamFindingsExported { get; } = new("red_team_findings_exported");

    /// <summary><c>red_team_finding_handed_off</c></summary>
    public static AuditLogEventType RedTeamFindingHandedOff { get; } = new("red_team_finding_handed_off");

    /// <summary><c>red_team_settings_changed</c></summary>
    public static AuditLogEventType RedTeamSettingsChanged { get; } = new("red_team_settings_changed");

    /// <summary><c>red_team_schedule_disabled</c></summary>
    public static AuditLogEventType RedTeamScheduleDisabled { get; } = new("red_team_schedule_disabled");

    /// <summary><c>manifests_applied</c></summary>
    public static AuditLogEventType ManifestsApplied { get; } = new("manifests_applied");

    /// <summary><c>helm_conversion_repository_registered</c></summary>
    public static AuditLogEventType HelmConversionRepositoryRegistered { get; } =
        new("helm_conversion_repository_registered");

    /// <summary><c>helm_conversion_repository_deleted</c></summary>
    public static AuditLogEventType HelmConversionRepositoryDeleted { get; } =
        new("helm_conversion_repository_deleted");

    /// <summary><c>helm_conversion_pull_requests_consent</c></summary>
    public static AuditLogEventType HelmConversionPullRequestsConsent { get; } =
        new("helm_conversion_pull_requests_consent");

    /// <summary><c>helm_conversion_settings_updated</c></summary>
    public static AuditLogEventType HelmConversionSettingsUpdated { get; } = new("helm_conversion_settings_updated");

    /// <summary><c>helm_conversion_run_started</c></summary>
    public static AuditLogEventType HelmConversionRunStarted { get; } = new("helm_conversion_run_started");

    /// <summary><c>helm_conversion_run_cancelled</c></summary>
    public static AuditLogEventType HelmConversionRunCancelled { get; } = new("helm_conversion_run_cancelled");

    /// <summary><c>helm_conversion_delivery_attempted</c></summary>
    public static AuditLogEventType HelmConversionDeliveryAttempted { get; } =
        new("helm_conversion_delivery_attempted");

    /// <summary><c>helm_conversion_branch_pushed</c></summary>
    public static AuditLogEventType HelmConversionBranchPushed { get; } = new("helm_conversion_branch_pushed");

    /// <summary><c>helm_conversion_pull_request_opened</c></summary>
    public static AuditLogEventType HelmConversionPullRequestOpened { get; } =
        new("helm_conversion_pull_request_opened");

    /// <summary><c>helm_conversion_delivery_failed</c></summary>
    public static AuditLogEventType HelmConversionDeliveryFailed { get; } = new("helm_conversion_delivery_failed");

    /// <summary><c>bucket_created</c></summary>
    public static AuditLogEventType BucketCreated { get; } = new("bucket_created");

    /// <summary><c>bucket_object_lock_updated</c></summary>
    public static AuditLogEventType BucketObjectLockUpdated { get; } = new("bucket_object_lock_updated");

    /// <summary><c>bucket_lifecycle_updated</c></summary>
    public static AuditLogEventType BucketLifecycleUpdated { get; } = new("bucket_lifecycle_updated");

    /// <summary><c>sftp_exposure_changed</c></summary>
    public static AuditLogEventType SftpExposureChanged { get; } = new("sftp_exposure_changed");

    /// <summary><c>sftp_account_created</c></summary>
    public static AuditLogEventType SftpAccountCreated { get; } = new("sftp_account_created");

    /// <summary><c>sftp_account_deleted</c></summary>
    public static AuditLogEventType SftpAccountDeleted { get; } = new("sftp_account_deleted");

    /// <summary><c>sftp_account_updated</c></summary>
    public static AuditLogEventType SftpAccountUpdated { get; } = new("sftp_account_updated");

    /// <summary><c>sftp_key_added</c></summary>
    public static AuditLogEventType SftpKeyAdded { get; } = new("sftp_key_added");

    /// <summary><c>sftp_key_revoked</c></summary>
    public static AuditLogEventType SftpKeyRevoked { get; } = new("sftp_key_revoked");

    /// <summary><c>managed_postgresql_identity_login_enrolled</c></summary>
    public static AuditLogEventType ManagedPostgresqlIdentityLoginEnrolled { get; } =
        new("managed_postgresql_identity_login_enrolled");

    /// <summary><c>managed_postgresql_identity_login_unenrolled</c></summary>
    public static AuditLogEventType ManagedPostgresqlIdentityLoginUnenrolled { get; } =
        new("managed_postgresql_identity_login_unenrolled");

    /// <summary><c>managed_postgresql_identity_role_password_cleared</c></summary>
    public static AuditLogEventType ManagedPostgresqlIdentityRolePasswordCleared { get; } =
        new("managed_postgresql_identity_role_password_cleared");

    /// <summary><c>managed_postgresql_temporary_password_issued</c></summary>
    public static AuditLogEventType ManagedPostgresqlTemporaryPasswordIssued { get; } =
        new("managed_postgresql_temporary_password_issued");

    /// <summary><c>managed_postgresql_temporary_password_revoked</c></summary>
    public static AuditLogEventType ManagedPostgresqlTemporaryPasswordRevoked { get; } =
        new("managed_postgresql_temporary_password_revoked");

    /// <summary><c>yggdrasil_process</c></summary>
    public static AuditLogEventType YggdrasilProcess { get; } = new("yggdrasil_process");

    /// <summary><c>virtual_desktop_session</c></summary>
    public static AuditLogEventType VirtualDesktopSession { get; } = new("virtual_desktop_session");

    /// <summary><c>virtual_desktop_transport</c></summary>
    public static AuditLogEventType VirtualDesktopTransport { get; } = new("virtual_desktop_transport");

    /// <summary><c>virtual_desktop_channel_rules</c></summary>
    public static AuditLogEventType VirtualDesktopChannelRules { get; } = new("virtual_desktop_channel_rules");

    /// <summary><c>virtual_desktop_channel</c></summary>
    public static AuditLogEventType VirtualDesktopChannel { get; } = new("virtual_desktop_channel");

    /// <summary><c>access_request_created</c></summary>
    public static AuditLogEventType AccessRequestCreated { get; } = new("access_request_created");

    /// <summary><c>access_request_approved</c></summary>
    public static AuditLogEventType AccessRequestApproved { get; } = new("access_request_approved");

    /// <summary><c>access_request_approval_invalidated</c></summary>
    public static AuditLogEventType AccessRequestApprovalInvalidated { get; } =
        new("access_request_approval_invalidated");

    /// <summary><c>access_request_narrowed</c></summary>
    public static AuditLogEventType AccessRequestNarrowed { get; } = new("access_request_narrowed");

    /// <summary><c>access_request_rejected</c></summary>
    public static AuditLogEventType AccessRequestRejected { get; } = new("access_request_rejected");

    /// <summary><c>access_request_cancelled</c></summary>
    public static AuditLogEventType AccessRequestCancelled { get; } = new("access_request_cancelled");

    /// <summary><c>access_request_replaced</c></summary>
    public static AuditLogEventType AccessRequestReplaced { get; } = new("access_request_replaced");

    /// <summary><c>access_relinquished</c></summary>
    public static AuditLogEventType AccessRelinquished { get; } = new("access_relinquished");

    /// <summary><c>access_request_expired</c></summary>
    public static AuditLogEventType AccessRequestExpired { get; } = new("access_request_expired");

    /// <summary><c>access_request_applied</c></summary>
    public static AuditLogEventType AccessRequestApplied { get; } = new("access_request_applied");

    /// <summary><c>access_request_apply_failed</c></summary>
    public static AuditLogEventType AccessRequestApplyFailed { get; } = new("access_request_apply_failed");

    /// <summary><c>access_request_retried</c></summary>
    public static AuditLogEventType AccessRequestRetried { get; } = new("access_request_retried");

    /// <summary><c>access_request_escalated</c></summary>
    public static AuditLogEventType AccessRequestEscalated { get; } = new("access_request_escalated");

    /// <summary><c>access_request_platform_approved</c></summary>
    public static AuditLogEventType AccessRequestPlatformApproved { get; } = new("access_request_platform_approved");

    /// <summary><c>quota_temporary_raise_reverted</c></summary>
    public static AuditLogEventType QuotaTemporaryRaiseReverted { get; } = new("quota_temporary_raise_reverted");

    /// <summary><c>approval_rule_changed</c></summary>
    public static AuditLogEventType ApprovalRuleChanged { get; } = new("approval_rule_changed");

    /// <summary><c>temporary_grant_expired</c></summary>
    public static AuditLogEventType TemporaryGrantExpired { get; } = new("temporary_grant_expired");

    /// <summary><c>direct_access_change_bypassed_rule</c></summary>
    public static AuditLogEventType DirectAccessChangeBypassedRule { get; } = new("direct_access_change_bypassed_rule");

    /// <summary><c>direct_access_changed</c></summary>
    public static AuditLogEventType DirectAccessChanged { get; } = new("direct_access_changed");

    /// <summary><c>direct_access_change_acknowledged</c></summary>
    public static AuditLogEventType DirectAccessChangeAcknowledged { get; } = new("direct_access_change_acknowledged");

    /// <summary><c>service_account_sponsor_changed</c></summary>
    public static AuditLogEventType ServiceAccountSponsorChanged { get; } = new("service_account_sponsor_changed");

    /// <summary><c>service_account_sponsor_lost</c></summary>
    public static AuditLogEventType ServiceAccountSponsorLost { get; } = new("service_account_sponsor_lost");

    /// <summary><c>sponsored_access_removed</c></summary>
    public static AuditLogEventType SponsoredAccessRemoved { get; } = new("sponsored_access_removed");

    /// <summary><c>environment_classified</c></summary>
    public static AuditLogEventType EnvironmentClassified { get; } = new("environment_classified");

    /// <summary><c>log_investigation</c></summary>
    public static AuditLogEventType LogInvestigation { get; } = new("log_investigation");

    /// <summary><c>code_session_action</c></summary>
    public static AuditLogEventType CodeSessionAction { get; } = new("code_session_action");

    /// <summary><c>argocd_connection_changed</c></summary>
    public static AuditLogEventType ArgocdConnectionChanged { get; } = new("argocd_connection_changed");

    /// <summary><c>argocd_sync_requested</c></summary>
    public static AuditLogEventType ArgocdSyncRequested { get; } = new("argocd_sync_requested");

    /// <summary><c>argocd_auto_sync_paused</c></summary>
    public static AuditLogEventType ArgocdAutoSyncPaused { get; } = new("argocd_auto_sync_paused");

    /// <summary><c>argocd_auto_sync_resumed</c></summary>
    public static AuditLogEventType ArgocdAutoSyncResumed { get; } = new("argocd_auto_sync_resumed");

    /// <summary><c>argocd_revision_changed</c></summary>
    public static AuditLogEventType ArgocdRevisionChanged { get; } = new("argocd_revision_changed");

    /// <summary><c>argocd_application_deleted</c></summary>
    public static AuditLogEventType ArgocdApplicationDeleted { get; } = new("argocd_application_deleted");

    /// <summary><c>mcp_tool_call</c></summary>
    public static AuditLogEventType McpToolCall { get; } = new("mcp_tool_call");

    /// <summary><c>mcp_gateway_call</c></summary>
    public static AuditLogEventType McpGatewayCall { get; } = new("mcp_gateway_call");

    /// <summary><c>federation_peer_call</c></summary>
    public static AuditLogEventType FederationPeerCall { get; } = new("federation_peer_call");

    /// <summary><c>security_rule_changed</c></summary>
    public static AuditLogEventType SecurityRuleChanged { get; } = new("security_rule_changed");

    /// <summary><c>cve_rule_changed</c></summary>
    public static AuditLogEventType CveRuleChanged { get; } = new("cve_rule_changed");

    /// <summary><c>workload_vulnerabilities_exported</c></summary>
    public static AuditLogEventType WorkloadVulnerabilitiesExported { get; } = new("workload_vulnerabilities_exported");

    /// <summary><c>mcp_server_changed</c></summary>
    public static AuditLogEventType McpServerChanged { get; } = new("mcp_server_changed");

    /// <summary><c>tags_rewrite</c></summary>
    public static AuditLogEventType TagsRewrite { get; } = new("tags_rewrite");

    /// <summary><c>egress_list_changed</c></summary>
    public static AuditLogEventType EgressListChanged { get; } = new("egress_list_changed");

    /// <summary><c>egress_item_reviewed</c></summary>
    public static AuditLogEventType EgressItemReviewed { get; } = new("egress_item_reviewed");

    /// <summary><c>egress_organization_list_changed</c></summary>
    public static AuditLogEventType EgressOrganizationListChanged { get; } = new("egress_organization_list_changed");

    /// <summary><c>egress_environment_list_changed</c></summary>
    public static AuditLogEventType EgressEnvironmentListChanged { get; } = new("egress_environment_list_changed");

    /// <summary><c>egress_offer_accepted</c></summary>
    public static AuditLogEventType EgressOfferAccepted { get; } = new("egress_offer_accepted");

    /// <summary><c>egress_entry_expiring</c></summary>
    public static AuditLogEventType EgressEntryExpiring { get; } = new("egress_entry_expiring");

    /// <summary><c>egress_entry_expired</c></summary>
    public static AuditLogEventType EgressEntryExpired { get; } = new("egress_entry_expired");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "data_dock_opa_evaluation"
                or "security_decision"
                or "console_authz_decision"
                or "s3_gateway_decision"
                or "authz_organization_policy_revoked"
                or "authz_break_glass_used"
                or "s3_gateway_session_issued"
                or "s3_gateway_gate_denied"
                or "s3_gateway_access_summary"
                or "s3_gateway_delegated"
                or "sftp_session"
                or "platform_admin_action"
                or "runtime_security_alert"
                or "trino_query_completed"
                or "workstation_agent_request"
                or "workstation_terminal_command"
                or "workstation_preview_session"
                or "workstation_file_access"
                or "managed_postgresql_import_created"
                or "virtual_machine_console_session"
                or "container_app_image_synced"
                or "object_storage_owner_key_revealed"
                or "object_storage_usage_collected"
                or "object_storage_replicated"
                or "scm_credential_changed"
                or "ai_agent_matrix_relogin_requested"
                or "matrix_bot_relogin_requested"
                or "volume_backup_workspace_accessed"
                or "volume_backup_action"
                or "service_link_created"
                or "service_link_deleted"
                or "network_edge_cut"
                or "network_edge_restored"
                or "volume_lifecycle"
                or "virtual_machine_change"
                or "archive_transfer"
                or "bucket_objects_copy"
                or "bucket_objects_move"
                or "port_forward"
                or "platform_uplink_event"
                or "service_account_credentials_issued"
                or "kafka_data_plane"
                or "red_team_repository_registered"
                or "red_team_run_requested"
                or "red_team_run_cancelled"
                or "red_team_finding_triaged"
                or "red_team_findings_exported"
                or "red_team_finding_handed_off"
                or "red_team_settings_changed"
                or "red_team_schedule_disabled"
                or "manifests_applied"
                or "helm_conversion_repository_registered"
                or "helm_conversion_repository_deleted"
                or "helm_conversion_pull_requests_consent"
                or "helm_conversion_settings_updated"
                or "helm_conversion_run_started"
                or "helm_conversion_run_cancelled"
                or "helm_conversion_delivery_attempted"
                or "helm_conversion_branch_pushed"
                or "helm_conversion_pull_request_opened"
                or "helm_conversion_delivery_failed"
                or "bucket_created"
                or "bucket_object_lock_updated"
                or "bucket_lifecycle_updated"
                or "sftp_exposure_changed"
                or "sftp_account_created"
                or "sftp_account_deleted"
                or "sftp_account_updated"
                or "sftp_key_added"
                or "sftp_key_revoked"
                or "managed_postgresql_identity_login_enrolled"
                or "managed_postgresql_identity_login_unenrolled"
                or "managed_postgresql_identity_role_password_cleared"
                or "managed_postgresql_temporary_password_issued"
                or "managed_postgresql_temporary_password_revoked"
                or "yggdrasil_process"
                or "virtual_desktop_session"
                or "virtual_desktop_transport"
                or "virtual_desktop_channel_rules"
                or "virtual_desktop_channel"
                or "access_request_created"
                or "access_request_approved"
                or "access_request_approval_invalidated"
                or "access_request_narrowed"
                or "access_request_rejected"
                or "access_request_cancelled"
                or "access_request_replaced"
                or "access_relinquished"
                or "access_request_expired"
                or "access_request_applied"
                or "access_request_apply_failed"
                or "access_request_retried"
                or "access_request_escalated"
                or "access_request_platform_approved"
                or "quota_temporary_raise_reverted"
                or "approval_rule_changed"
                or "temporary_grant_expired"
                or "direct_access_change_bypassed_rule"
                or "direct_access_changed"
                or "direct_access_change_acknowledged"
                or "service_account_sponsor_changed"
                or "service_account_sponsor_lost"
                or "sponsored_access_removed"
                or "environment_classified"
                or "log_investigation"
                or "code_session_action"
                or "argocd_connection_changed"
                or "argocd_sync_requested"
                or "argocd_auto_sync_paused"
                or "argocd_auto_sync_resumed"
                or "argocd_revision_changed"
                or "argocd_application_deleted"
                or "mcp_tool_call"
                or "mcp_gateway_call"
                or "federation_peer_call"
                or "security_rule_changed"
                or "cve_rule_changed"
                or "workload_vulnerabilities_exported"
                or "mcp_server_changed"
                or "tags_rewrite"
                or "egress_list_changed"
                or "egress_item_reviewed"
                or "egress_organization_list_changed"
                or "egress_environment_list_changed"
                or "egress_offer_accepted"
                or "egress_entry_expiring"
                or "egress_entry_expired";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>data_dock_opa_evaluation</c></summary>
        public const string DataDockOpaEvaluation = "data_dock_opa_evaluation";

        /// <summary><c>security_decision</c></summary>
        public const string SecurityDecision = "security_decision";

        /// <summary><c>console_authz_decision</c></summary>
        public const string ConsoleAuthzDecision = "console_authz_decision";

        /// <summary><c>s3_gateway_decision</c></summary>
        public const string S3GatewayDecision = "s3_gateway_decision";

        /// <summary><c>authz_organization_policy_revoked</c></summary>
        public const string AuthzOrganizationPolicyRevoked = "authz_organization_policy_revoked";

        /// <summary><c>authz_break_glass_used</c></summary>
        public const string AuthzBreakGlassUsed = "authz_break_glass_used";

        /// <summary><c>s3_gateway_session_issued</c></summary>
        public const string S3GatewaySessionIssued = "s3_gateway_session_issued";

        /// <summary><c>s3_gateway_gate_denied</c></summary>
        public const string S3GatewayGateDenied = "s3_gateway_gate_denied";

        /// <summary><c>s3_gateway_access_summary</c></summary>
        public const string S3GatewayAccessSummary = "s3_gateway_access_summary";

        /// <summary><c>s3_gateway_delegated</c></summary>
        public const string S3GatewayDelegated = "s3_gateway_delegated";

        /// <summary><c>sftp_session</c></summary>
        public const string SftpSession = "sftp_session";

        /// <summary><c>platform_admin_action</c></summary>
        public const string PlatformAdminAction = "platform_admin_action";

        /// <summary><c>runtime_security_alert</c></summary>
        public const string RuntimeSecurityAlert = "runtime_security_alert";

        /// <summary><c>trino_query_completed</c></summary>
        public const string TrinoQueryCompleted = "trino_query_completed";

        /// <summary><c>workstation_agent_request</c></summary>
        public const string WorkstationAgentRequest = "workstation_agent_request";

        /// <summary><c>workstation_terminal_command</c></summary>
        public const string WorkstationTerminalCommand = "workstation_terminal_command";

        /// <summary><c>workstation_preview_session</c></summary>
        public const string WorkstationPreviewSession = "workstation_preview_session";

        /// <summary><c>workstation_file_access</c></summary>
        public const string WorkstationFileAccess = "workstation_file_access";

        /// <summary><c>managed_postgresql_import_created</c></summary>
        public const string ManagedPostgresqlImportCreated = "managed_postgresql_import_created";

        /// <summary><c>virtual_machine_console_session</c></summary>
        public const string VirtualMachineConsoleSession = "virtual_machine_console_session";

        /// <summary><c>container_app_image_synced</c></summary>
        public const string ContainerAppImageSynced = "container_app_image_synced";

        /// <summary><c>object_storage_owner_key_revealed</c></summary>
        public const string ObjectStorageOwnerKeyRevealed = "object_storage_owner_key_revealed";

        /// <summary><c>object_storage_usage_collected</c></summary>
        public const string ObjectStorageUsageCollected = "object_storage_usage_collected";

        /// <summary><c>object_storage_replicated</c></summary>
        public const string ObjectStorageReplicated = "object_storage_replicated";

        /// <summary><c>scm_credential_changed</c></summary>
        public const string ScmCredentialChanged = "scm_credential_changed";

        /// <summary><c>ai_agent_matrix_relogin_requested</c></summary>
        public const string AiAgentMatrixReloginRequested = "ai_agent_matrix_relogin_requested";

        /// <summary><c>matrix_bot_relogin_requested</c></summary>
        public const string MatrixBotReloginRequested = "matrix_bot_relogin_requested";

        /// <summary><c>volume_backup_workspace_accessed</c></summary>
        public const string VolumeBackupWorkspaceAccessed = "volume_backup_workspace_accessed";

        /// <summary><c>volume_backup_action</c></summary>
        public const string VolumeBackupAction = "volume_backup_action";

        /// <summary><c>service_link_created</c></summary>
        public const string ServiceLinkCreated = "service_link_created";

        /// <summary><c>service_link_deleted</c></summary>
        public const string ServiceLinkDeleted = "service_link_deleted";

        /// <summary><c>network_edge_cut</c></summary>
        public const string NetworkEdgeCut = "network_edge_cut";

        /// <summary><c>network_edge_restored</c></summary>
        public const string NetworkEdgeRestored = "network_edge_restored";

        /// <summary><c>volume_lifecycle</c></summary>
        public const string VolumeLifecycle = "volume_lifecycle";

        /// <summary><c>virtual_machine_change</c></summary>
        public const string VirtualMachineChange = "virtual_machine_change";

        /// <summary><c>archive_transfer</c></summary>
        public const string ArchiveTransfer = "archive_transfer";

        /// <summary><c>bucket_objects_copy</c></summary>
        public const string BucketObjectsCopy = "bucket_objects_copy";

        /// <summary><c>bucket_objects_move</c></summary>
        public const string BucketObjectsMove = "bucket_objects_move";

        /// <summary><c>port_forward</c></summary>
        public const string PortForward = "port_forward";

        /// <summary><c>platform_uplink_event</c></summary>
        public const string PlatformUplinkEvent = "platform_uplink_event";

        /// <summary><c>service_account_credentials_issued</c></summary>
        public const string ServiceAccountCredentialsIssued = "service_account_credentials_issued";

        /// <summary><c>kafka_data_plane</c></summary>
        public const string KafkaDataPlane = "kafka_data_plane";

        /// <summary><c>red_team_repository_registered</c></summary>
        public const string RedTeamRepositoryRegistered = "red_team_repository_registered";

        /// <summary><c>red_team_run_requested</c></summary>
        public const string RedTeamRunRequested = "red_team_run_requested";

        /// <summary><c>red_team_run_cancelled</c></summary>
        public const string RedTeamRunCancelled = "red_team_run_cancelled";

        /// <summary><c>red_team_finding_triaged</c></summary>
        public const string RedTeamFindingTriaged = "red_team_finding_triaged";

        /// <summary><c>red_team_findings_exported</c></summary>
        public const string RedTeamFindingsExported = "red_team_findings_exported";

        /// <summary><c>red_team_finding_handed_off</c></summary>
        public const string RedTeamFindingHandedOff = "red_team_finding_handed_off";

        /// <summary><c>red_team_settings_changed</c></summary>
        public const string RedTeamSettingsChanged = "red_team_settings_changed";

        /// <summary><c>red_team_schedule_disabled</c></summary>
        public const string RedTeamScheduleDisabled = "red_team_schedule_disabled";

        /// <summary><c>manifests_applied</c></summary>
        public const string ManifestsApplied = "manifests_applied";

        /// <summary><c>helm_conversion_repository_registered</c></summary>
        public const string HelmConversionRepositoryRegistered = "helm_conversion_repository_registered";

        /// <summary><c>helm_conversion_repository_deleted</c></summary>
        public const string HelmConversionRepositoryDeleted = "helm_conversion_repository_deleted";

        /// <summary><c>helm_conversion_pull_requests_consent</c></summary>
        public const string HelmConversionPullRequestsConsent = "helm_conversion_pull_requests_consent";

        /// <summary><c>helm_conversion_settings_updated</c></summary>
        public const string HelmConversionSettingsUpdated = "helm_conversion_settings_updated";

        /// <summary><c>helm_conversion_run_started</c></summary>
        public const string HelmConversionRunStarted = "helm_conversion_run_started";

        /// <summary><c>helm_conversion_run_cancelled</c></summary>
        public const string HelmConversionRunCancelled = "helm_conversion_run_cancelled";

        /// <summary><c>helm_conversion_delivery_attempted</c></summary>
        public const string HelmConversionDeliveryAttempted = "helm_conversion_delivery_attempted";

        /// <summary><c>helm_conversion_branch_pushed</c></summary>
        public const string HelmConversionBranchPushed = "helm_conversion_branch_pushed";

        /// <summary><c>helm_conversion_pull_request_opened</c></summary>
        public const string HelmConversionPullRequestOpened = "helm_conversion_pull_request_opened";

        /// <summary><c>helm_conversion_delivery_failed</c></summary>
        public const string HelmConversionDeliveryFailed = "helm_conversion_delivery_failed";

        /// <summary><c>bucket_created</c></summary>
        public const string BucketCreated = "bucket_created";

        /// <summary><c>bucket_object_lock_updated</c></summary>
        public const string BucketObjectLockUpdated = "bucket_object_lock_updated";

        /// <summary><c>bucket_lifecycle_updated</c></summary>
        public const string BucketLifecycleUpdated = "bucket_lifecycle_updated";

        /// <summary><c>sftp_exposure_changed</c></summary>
        public const string SftpExposureChanged = "sftp_exposure_changed";

        /// <summary><c>sftp_account_created</c></summary>
        public const string SftpAccountCreated = "sftp_account_created";

        /// <summary><c>sftp_account_deleted</c></summary>
        public const string SftpAccountDeleted = "sftp_account_deleted";

        /// <summary><c>sftp_account_updated</c></summary>
        public const string SftpAccountUpdated = "sftp_account_updated";

        /// <summary><c>sftp_key_added</c></summary>
        public const string SftpKeyAdded = "sftp_key_added";

        /// <summary><c>sftp_key_revoked</c></summary>
        public const string SftpKeyRevoked = "sftp_key_revoked";

        /// <summary><c>managed_postgresql_identity_login_enrolled</c></summary>
        public const string ManagedPostgresqlIdentityLoginEnrolled = "managed_postgresql_identity_login_enrolled";

        /// <summary><c>managed_postgresql_identity_login_unenrolled</c></summary>
        public const string ManagedPostgresqlIdentityLoginUnenrolled = "managed_postgresql_identity_login_unenrolled";

        /// <summary><c>managed_postgresql_identity_role_password_cleared</c></summary>
        public const string ManagedPostgresqlIdentityRolePasswordCleared =
            "managed_postgresql_identity_role_password_cleared";

        /// <summary><c>managed_postgresql_temporary_password_issued</c></summary>
        public const string ManagedPostgresqlTemporaryPasswordIssued = "managed_postgresql_temporary_password_issued";

        /// <summary><c>managed_postgresql_temporary_password_revoked</c></summary>
        public const string ManagedPostgresqlTemporaryPasswordRevoked = "managed_postgresql_temporary_password_revoked";

        /// <summary><c>yggdrasil_process</c></summary>
        public const string YggdrasilProcess = "yggdrasil_process";

        /// <summary><c>virtual_desktop_session</c></summary>
        public const string VirtualDesktopSession = "virtual_desktop_session";

        /// <summary><c>virtual_desktop_transport</c></summary>
        public const string VirtualDesktopTransport = "virtual_desktop_transport";

        /// <summary><c>virtual_desktop_channel_rules</c></summary>
        public const string VirtualDesktopChannelRules = "virtual_desktop_channel_rules";

        /// <summary><c>virtual_desktop_channel</c></summary>
        public const string VirtualDesktopChannel = "virtual_desktop_channel";

        /// <summary><c>access_request_created</c></summary>
        public const string AccessRequestCreated = "access_request_created";

        /// <summary><c>access_request_approved</c></summary>
        public const string AccessRequestApproved = "access_request_approved";

        /// <summary><c>access_request_approval_invalidated</c></summary>
        public const string AccessRequestApprovalInvalidated = "access_request_approval_invalidated";

        /// <summary><c>access_request_narrowed</c></summary>
        public const string AccessRequestNarrowed = "access_request_narrowed";

        /// <summary><c>access_request_rejected</c></summary>
        public const string AccessRequestRejected = "access_request_rejected";

        /// <summary><c>access_request_cancelled</c></summary>
        public const string AccessRequestCancelled = "access_request_cancelled";

        /// <summary><c>access_request_replaced</c></summary>
        public const string AccessRequestReplaced = "access_request_replaced";

        /// <summary><c>access_relinquished</c></summary>
        public const string AccessRelinquished = "access_relinquished";

        /// <summary><c>access_request_expired</c></summary>
        public const string AccessRequestExpired = "access_request_expired";

        /// <summary><c>access_request_applied</c></summary>
        public const string AccessRequestApplied = "access_request_applied";

        /// <summary><c>access_request_apply_failed</c></summary>
        public const string AccessRequestApplyFailed = "access_request_apply_failed";

        /// <summary><c>access_request_retried</c></summary>
        public const string AccessRequestRetried = "access_request_retried";

        /// <summary><c>access_request_escalated</c></summary>
        public const string AccessRequestEscalated = "access_request_escalated";

        /// <summary><c>access_request_platform_approved</c></summary>
        public const string AccessRequestPlatformApproved = "access_request_platform_approved";

        /// <summary><c>quota_temporary_raise_reverted</c></summary>
        public const string QuotaTemporaryRaiseReverted = "quota_temporary_raise_reverted";

        /// <summary><c>approval_rule_changed</c></summary>
        public const string ApprovalRuleChanged = "approval_rule_changed";

        /// <summary><c>temporary_grant_expired</c></summary>
        public const string TemporaryGrantExpired = "temporary_grant_expired";

        /// <summary><c>direct_access_change_bypassed_rule</c></summary>
        public const string DirectAccessChangeBypassedRule = "direct_access_change_bypassed_rule";

        /// <summary><c>direct_access_changed</c></summary>
        public const string DirectAccessChanged = "direct_access_changed";

        /// <summary><c>direct_access_change_acknowledged</c></summary>
        public const string DirectAccessChangeAcknowledged = "direct_access_change_acknowledged";

        /// <summary><c>service_account_sponsor_changed</c></summary>
        public const string ServiceAccountSponsorChanged = "service_account_sponsor_changed";

        /// <summary><c>service_account_sponsor_lost</c></summary>
        public const string ServiceAccountSponsorLost = "service_account_sponsor_lost";

        /// <summary><c>sponsored_access_removed</c></summary>
        public const string SponsoredAccessRemoved = "sponsored_access_removed";

        /// <summary><c>environment_classified</c></summary>
        public const string EnvironmentClassified = "environment_classified";

        /// <summary><c>log_investigation</c></summary>
        public const string LogInvestigation = "log_investigation";

        /// <summary><c>code_session_action</c></summary>
        public const string CodeSessionAction = "code_session_action";

        /// <summary><c>argocd_connection_changed</c></summary>
        public const string ArgocdConnectionChanged = "argocd_connection_changed";

        /// <summary><c>argocd_sync_requested</c></summary>
        public const string ArgocdSyncRequested = "argocd_sync_requested";

        /// <summary><c>argocd_auto_sync_paused</c></summary>
        public const string ArgocdAutoSyncPaused = "argocd_auto_sync_paused";

        /// <summary><c>argocd_auto_sync_resumed</c></summary>
        public const string ArgocdAutoSyncResumed = "argocd_auto_sync_resumed";

        /// <summary><c>argocd_revision_changed</c></summary>
        public const string ArgocdRevisionChanged = "argocd_revision_changed";

        /// <summary><c>argocd_application_deleted</c></summary>
        public const string ArgocdApplicationDeleted = "argocd_application_deleted";

        /// <summary><c>mcp_tool_call</c></summary>
        public const string McpToolCall = "mcp_tool_call";

        /// <summary><c>mcp_gateway_call</c></summary>
        public const string McpGatewayCall = "mcp_gateway_call";

        /// <summary><c>federation_peer_call</c></summary>
        public const string FederationPeerCall = "federation_peer_call";

        /// <summary><c>security_rule_changed</c></summary>
        public const string SecurityRuleChanged = "security_rule_changed";

        /// <summary><c>cve_rule_changed</c></summary>
        public const string CveRuleChanged = "cve_rule_changed";

        /// <summary><c>workload_vulnerabilities_exported</c></summary>
        public const string WorkloadVulnerabilitiesExported = "workload_vulnerabilities_exported";

        /// <summary><c>mcp_server_changed</c></summary>
        public const string McpServerChanged = "mcp_server_changed";

        /// <summary><c>tags_rewrite</c></summary>
        public const string TagsRewrite = "tags_rewrite";

        /// <summary><c>egress_list_changed</c></summary>
        public const string EgressListChanged = "egress_list_changed";

        /// <summary><c>egress_item_reviewed</c></summary>
        public const string EgressItemReviewed = "egress_item_reviewed";

        /// <summary><c>egress_organization_list_changed</c></summary>
        public const string EgressOrganizationListChanged = "egress_organization_list_changed";

        /// <summary><c>egress_environment_list_changed</c></summary>
        public const string EgressEnvironmentListChanged = "egress_environment_list_changed";

        /// <summary><c>egress_offer_accepted</c></summary>
        public const string EgressOfferAccepted = "egress_offer_accepted";

        /// <summary><c>egress_entry_expiring</c></summary>
        public const string EgressEntryExpiring = "egress_entry_expiring";

        /// <summary><c>egress_entry_expired</c></summary>
        public const string EgressEntryExpired = "egress_entry_expired";
    }

    static AuditLogEventType IStringEnum<AuditLogEventType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AuditLogEventType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
