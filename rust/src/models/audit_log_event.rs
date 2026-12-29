// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    audit_log_event_access_relinquished_variant::AuditLogEventAccessRelinquishedVariant,
    audit_log_event_access_request_applied_variant::AuditLogEventAccessRequestAppliedVariant,
    audit_log_event_access_request_apply_failed_variant::AuditLogEventAccessRequestApplyFailedVariant,
    audit_log_event_access_request_approval_invalidated_variant::AuditLogEventAccessRequestApprovalInvalidatedVariant,
    audit_log_event_access_request_approved_variant::AuditLogEventAccessRequestApprovedVariant,
    audit_log_event_access_request_cancelled_variant::AuditLogEventAccessRequestCancelledVariant,
    audit_log_event_access_request_created_variant::AuditLogEventAccessRequestCreatedVariant,
    audit_log_event_access_request_escalated_variant::AuditLogEventAccessRequestEscalatedVariant,
    audit_log_event_access_request_expired_variant::AuditLogEventAccessRequestExpiredVariant,
    audit_log_event_access_request_narrowed_variant::AuditLogEventAccessRequestNarrowedVariant,
    audit_log_event_access_request_platform_approved_variant::AuditLogEventAccessRequestPlatformApprovedVariant,
    audit_log_event_access_request_rejected_variant::AuditLogEventAccessRequestRejectedVariant,
    audit_log_event_access_request_replaced_variant::AuditLogEventAccessRequestReplacedVariant,
    audit_log_event_access_request_retried_variant::AuditLogEventAccessRequestRetriedVariant,
    audit_log_event_ai_agent_matrix_relogin_requested_variant::AuditLogEventAiAgentMatrixReloginRequestedVariant,
    audit_log_event_approval_rule_changed_variant::AuditLogEventApprovalRuleChangedVariant,
    audit_log_event_archive_transfer_variant::AuditLogEventArchiveTransferVariant,
    audit_log_event_argocd_application_deleted_variant::AuditLogEventArgocdApplicationDeletedVariant,
    audit_log_event_argocd_auto_sync_paused_variant::AuditLogEventArgocdAutoSyncPausedVariant,
    audit_log_event_argocd_auto_sync_resumed_variant::AuditLogEventArgocdAutoSyncResumedVariant,
    audit_log_event_argocd_connection_changed_variant::AuditLogEventArgocdConnectionChangedVariant,
    audit_log_event_argocd_revision_changed_variant::AuditLogEventArgocdRevisionChangedVariant,
    audit_log_event_argocd_sync_requested_variant::AuditLogEventArgocdSyncRequestedVariant,
    audit_log_event_authz_break_glass_used_variant::AuditLogEventAuthzBreakGlassUsedVariant,
    audit_log_event_authz_organization_policy_revoked_variant::AuditLogEventAuthzOrganizationPolicyRevokedVariant,
    audit_log_event_bucket_created_variant::AuditLogEventBucketCreatedVariant,
    audit_log_event_bucket_lifecycle_updated_variant::AuditLogEventBucketLifecycleUpdatedVariant,
    audit_log_event_bucket_object_lock_updated_variant::AuditLogEventBucketObjectLockUpdatedVariant,
    audit_log_event_bucket_objects_copy_variant::AuditLogEventBucketObjectsCopyVariant,
    audit_log_event_bucket_objects_move_variant::AuditLogEventBucketObjectsMoveVariant,
    audit_log_event_code_session_action_variant::AuditLogEventCodeSessionActionVariant,
    audit_log_event_console_authz_decision_variant::AuditLogEventConsoleAuthzDecisionVariant,
    audit_log_event_container_app_image_synced_variant::AuditLogEventContainerAppImageSyncedVariant,
    audit_log_event_cve_rule_changed_variant::AuditLogEventCveRuleChangedVariant,
    audit_log_event_data_dock_opa_evaluation_variant::AuditLogEventDataDockOpaEvaluationVariant,
    audit_log_event_direct_access_change_acknowledged_variant::AuditLogEventDirectAccessChangeAcknowledgedVariant,
    audit_log_event_direct_access_change_bypassed_rule_variant::AuditLogEventDirectAccessChangeBypassedRuleVariant,
    audit_log_event_direct_access_changed_variant::AuditLogEventDirectAccessChangedVariant,
    audit_log_event_egress_entry_expired_variant::AuditLogEventEgressEntryExpiredVariant,
    audit_log_event_egress_entry_expiring_variant::AuditLogEventEgressEntryExpiringVariant,
    audit_log_event_egress_environment_list_changed_variant::AuditLogEventEgressEnvironmentListChangedVariant,
    audit_log_event_egress_item_reviewed_variant::AuditLogEventEgressItemReviewedVariant,
    audit_log_event_egress_list_changed_variant::AuditLogEventEgressListChangedVariant,
    audit_log_event_egress_offer_accepted_variant::AuditLogEventEgressOfferAcceptedVariant,
    audit_log_event_egress_organization_list_changed_variant::AuditLogEventEgressOrganizationListChangedVariant,
    audit_log_event_environment_classified_variant::AuditLogEventEnvironmentClassifiedVariant,
    audit_log_event_federation_peer_call_variant::AuditLogEventFederationPeerCallVariant,
    audit_log_event_helm_conversion_branch_pushed_variant::AuditLogEventHelmConversionBranchPushedVariant,
    audit_log_event_helm_conversion_delivery_attempted_variant::AuditLogEventHelmConversionDeliveryAttemptedVariant,
    audit_log_event_helm_conversion_delivery_failed_variant::AuditLogEventHelmConversionDeliveryFailedVariant,
    audit_log_event_helm_conversion_pull_request_opened_variant::AuditLogEventHelmConversionPullRequestOpenedVariant,
    audit_log_event_helm_conversion_pull_requests_consent_variant::AuditLogEventHelmConversionPullRequestsConsentVariant,
    audit_log_event_helm_conversion_repository_deleted_variant::AuditLogEventHelmConversionRepositoryDeletedVariant,
    audit_log_event_helm_conversion_repository_registered_variant::AuditLogEventHelmConversionRepositoryRegisteredVariant,
    audit_log_event_helm_conversion_run_cancelled_variant::AuditLogEventHelmConversionRunCancelledVariant,
    audit_log_event_helm_conversion_run_started_variant::AuditLogEventHelmConversionRunStartedVariant,
    audit_log_event_helm_conversion_settings_updated_variant::AuditLogEventHelmConversionSettingsUpdatedVariant,
    audit_log_event_kafka_data_plane_variant::AuditLogEventKafkaDataPlaneVariant,
    audit_log_event_log_investigation_variant::AuditLogEventLogInvestigationVariant,
    audit_log_event_managed_postgresql_identity_login_enrolled_variant::AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant,
    audit_log_event_managed_postgresql_identity_login_unenrolled_variant::AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant,
    audit_log_event_managed_postgresql_identity_role_password_cleared_variant::AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant,
    audit_log_event_managed_postgresql_import_created_variant::AuditLogEventManagedPostgresqlImportCreatedVariant,
    audit_log_event_managed_postgresql_temporary_password_issued_variant::AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant,
    audit_log_event_managed_postgresql_temporary_password_revoked_variant::AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant,
    audit_log_event_manifests_applied_variant::AuditLogEventManifestsAppliedVariant,
    audit_log_event_matrix_bot_relogin_requested_variant::AuditLogEventMatrixBotReloginRequestedVariant,
    audit_log_event_mcp_gateway_call_variant::AuditLogEventMcpGatewayCallVariant,
    audit_log_event_mcp_server_changed_variant::AuditLogEventMcpServerChangedVariant,
    audit_log_event_mcp_tool_call_variant::AuditLogEventMcpToolCallVariant,
    audit_log_event_network_edge_cut_variant::AuditLogEventNetworkEdgeCutVariant,
    audit_log_event_network_edge_restored_variant::AuditLogEventNetworkEdgeRestoredVariant,
    audit_log_event_object_storage_owner_key_revealed_variant::AuditLogEventObjectStorageOwnerKeyRevealedVariant,
    audit_log_event_object_storage_replicated_variant::AuditLogEventObjectStorageReplicatedVariant,
    audit_log_event_object_storage_usage_collected_variant::AuditLogEventObjectStorageUsageCollectedVariant,
    audit_log_event_platform_admin_action_variant::AuditLogEventPlatformAdminActionVariant,
    audit_log_event_platform_uplink_event_variant::AuditLogEventPlatformUplinkEventVariant,
    audit_log_event_port_forward_variant::AuditLogEventPortForwardVariant,
    audit_log_event_quota_temporary_raise_reverted_variant::AuditLogEventQuotaTemporaryRaiseRevertedVariant,
    audit_log_event_red_team_finding_handed_off_variant::AuditLogEventRedTeamFindingHandedOffVariant,
    audit_log_event_red_team_finding_triaged_variant::AuditLogEventRedTeamFindingTriagedVariant,
    audit_log_event_red_team_findings_exported_variant::AuditLogEventRedTeamFindingsExportedVariant,
    audit_log_event_red_team_repository_registered_variant::AuditLogEventRedTeamRepositoryRegisteredVariant,
    audit_log_event_red_team_run_cancelled_variant::AuditLogEventRedTeamRunCancelledVariant,
    audit_log_event_red_team_run_requested_variant::AuditLogEventRedTeamRunRequestedVariant,
    audit_log_event_red_team_schedule_disabled_variant::AuditLogEventRedTeamScheduleDisabledVariant,
    audit_log_event_red_team_settings_changed_variant::AuditLogEventRedTeamSettingsChangedVariant,
    audit_log_event_runtime_security_alert_variant::AuditLogEventRuntimeSecurityAlertVariant,
    audit_log_event_s3_gateway_access_summary_variant::AuditLogEventS3GatewayAccessSummaryVariant,
    audit_log_event_s3_gateway_decision_variant::AuditLogEventS3GatewayDecisionVariant,
    audit_log_event_s3_gateway_delegated_variant::AuditLogEventS3GatewayDelegatedVariant,
    audit_log_event_s3_gateway_gate_denied_variant::AuditLogEventS3GatewayGateDeniedVariant,
    audit_log_event_s3_gateway_session_issued_variant::AuditLogEventS3GatewaySessionIssuedVariant,
    audit_log_event_scm_credential_changed_variant::AuditLogEventScmCredentialChangedVariant,
    audit_log_event_security_decision_variant::AuditLogEventSecurityDecisionVariant,
    audit_log_event_security_rule_changed_variant::AuditLogEventSecurityRuleChangedVariant,
    audit_log_event_service_account_credentials_issued_variant::AuditLogEventServiceAccountCredentialsIssuedVariant,
    audit_log_event_service_account_sponsor_changed_variant::AuditLogEventServiceAccountSponsorChangedVariant,
    audit_log_event_service_account_sponsor_lost_variant::AuditLogEventServiceAccountSponsorLostVariant,
    audit_log_event_service_link_created_variant::AuditLogEventServiceLinkCreatedVariant,
    audit_log_event_service_link_deleted_variant::AuditLogEventServiceLinkDeletedVariant,
    audit_log_event_sftp_account_created_variant::AuditLogEventSftpAccountCreatedVariant,
    audit_log_event_sftp_account_deleted_variant::AuditLogEventSftpAccountDeletedVariant,
    audit_log_event_sftp_account_updated_variant::AuditLogEventSftpAccountUpdatedVariant,
    audit_log_event_sftp_exposure_changed_variant::AuditLogEventSftpExposureChangedVariant,
    audit_log_event_sftp_key_added_variant::AuditLogEventSftpKeyAddedVariant,
    audit_log_event_sftp_key_revoked_variant::AuditLogEventSftpKeyRevokedVariant,
    audit_log_event_sftp_session_variant::AuditLogEventSftpSessionVariant,
    audit_log_event_sponsored_access_removed_variant::AuditLogEventSponsoredAccessRemovedVariant,
    audit_log_event_tags_rewrite_variant::AuditLogEventTagsRewriteVariant,
    audit_log_event_temporary_grant_expired_variant::AuditLogEventTemporaryGrantExpiredVariant,
    audit_log_event_trino_query_completed_variant::AuditLogEventTrinoQueryCompletedVariant,
    audit_log_event_virtual_desktop_channel_rules_variant::AuditLogEventVirtualDesktopChannelRulesVariant,
    audit_log_event_virtual_desktop_channel_variant::AuditLogEventVirtualDesktopChannelVariant,
    audit_log_event_virtual_desktop_session_variant::AuditLogEventVirtualDesktopSessionVariant,
    audit_log_event_virtual_desktop_transport_variant::AuditLogEventVirtualDesktopTransportVariant,
    audit_log_event_virtual_machine_change_variant::AuditLogEventVirtualMachineChangeVariant,
    audit_log_event_virtual_machine_console_session_variant::AuditLogEventVirtualMachineConsoleSessionVariant,
    audit_log_event_volume_backup_action_variant::AuditLogEventVolumeBackupActionVariant,
    audit_log_event_volume_backup_workspace_accessed_variant::AuditLogEventVolumeBackupWorkspaceAccessedVariant,
    audit_log_event_volume_lifecycle_variant::AuditLogEventVolumeLifecycleVariant,
    audit_log_event_workload_vulnerabilities_exported_variant::AuditLogEventWorkloadVulnerabilitiesExportedVariant,
    audit_log_event_workstation_agent_request_variant::AuditLogEventWorkstationAgentRequestVariant,
    audit_log_event_workstation_file_access_variant::AuditLogEventWorkstationFileAccessVariant,
    audit_log_event_workstation_preview_session_variant::AuditLogEventWorkstationPreviewSessionVariant,
    audit_log_event_workstation_terminal_command_variant::AuditLogEventWorkstationTerminalCommandVariant,
    audit_log_event_yggdrasil_process_variant::AuditLogEventYggdrasilProcessVariant,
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
    S3GatewayDelegated(AuditLogEventS3GatewayDelegatedVariant),
    SftpSession(AuditLogEventSftpSessionVariant),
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
    MatrixBotReloginRequested(AuditLogEventMatrixBotReloginRequestedVariant),
    VolumeBackupWorkspaceAccessed(AuditLogEventVolumeBackupWorkspaceAccessedVariant),
    VolumeBackupAction(AuditLogEventVolumeBackupActionVariant),
    ServiceLinkCreated(AuditLogEventServiceLinkCreatedVariant),
    ServiceLinkDeleted(AuditLogEventServiceLinkDeletedVariant),
    NetworkEdgeCut(AuditLogEventNetworkEdgeCutVariant),
    NetworkEdgeRestored(AuditLogEventNetworkEdgeRestoredVariant),
    VolumeLifecycle(AuditLogEventVolumeLifecycleVariant),
    VirtualMachineChange(AuditLogEventVirtualMachineChangeVariant),
    ArchiveTransfer(AuditLogEventArchiveTransferVariant),
    BucketObjectsCopy(AuditLogEventBucketObjectsCopyVariant),
    BucketObjectsMove(AuditLogEventBucketObjectsMoveVariant),
    PortForward(AuditLogEventPortForwardVariant),
    PlatformUplinkEvent(AuditLogEventPlatformUplinkEventVariant),
    ServiceAccountCredentialsIssued(AuditLogEventServiceAccountCredentialsIssuedVariant),
    KafkaDataPlane(AuditLogEventKafkaDataPlaneVariant),
    RedTeamRepositoryRegistered(AuditLogEventRedTeamRepositoryRegisteredVariant),
    RedTeamRunRequested(AuditLogEventRedTeamRunRequestedVariant),
    RedTeamRunCancelled(AuditLogEventRedTeamRunCancelledVariant),
    RedTeamFindingTriaged(AuditLogEventRedTeamFindingTriagedVariant),
    RedTeamFindingsExported(AuditLogEventRedTeamFindingsExportedVariant),
    RedTeamFindingHandedOff(AuditLogEventRedTeamFindingHandedOffVariant),
    RedTeamSettingsChanged(AuditLogEventRedTeamSettingsChangedVariant),
    RedTeamScheduleDisabled(AuditLogEventRedTeamScheduleDisabledVariant),
    ManifestsApplied(AuditLogEventManifestsAppliedVariant),
    HelmConversionRepositoryRegistered(AuditLogEventHelmConversionRepositoryRegisteredVariant),
    HelmConversionRepositoryDeleted(AuditLogEventHelmConversionRepositoryDeletedVariant),
    HelmConversionPullRequestsConsent(AuditLogEventHelmConversionPullRequestsConsentVariant),
    HelmConversionSettingsUpdated(AuditLogEventHelmConversionSettingsUpdatedVariant),
    HelmConversionRunStarted(AuditLogEventHelmConversionRunStartedVariant),
    HelmConversionRunCancelled(AuditLogEventHelmConversionRunCancelledVariant),
    HelmConversionDeliveryAttempted(AuditLogEventHelmConversionDeliveryAttemptedVariant),
    HelmConversionBranchPushed(AuditLogEventHelmConversionBranchPushedVariant),
    HelmConversionPullRequestOpened(AuditLogEventHelmConversionPullRequestOpenedVariant),
    HelmConversionDeliveryFailed(AuditLogEventHelmConversionDeliveryFailedVariant),
    BucketCreated(AuditLogEventBucketCreatedVariant),
    BucketObjectLockUpdated(AuditLogEventBucketObjectLockUpdatedVariant),
    BucketLifecycleUpdated(AuditLogEventBucketLifecycleUpdatedVariant),
    SftpExposureChanged(AuditLogEventSftpExposureChangedVariant),
    SftpAccountCreated(AuditLogEventSftpAccountCreatedVariant),
    SftpAccountDeleted(AuditLogEventSftpAccountDeletedVariant),
    SftpAccountUpdated(AuditLogEventSftpAccountUpdatedVariant),
    SftpKeyAdded(AuditLogEventSftpKeyAddedVariant),
    SftpKeyRevoked(AuditLogEventSftpKeyRevokedVariant),
    ManagedPostgresqlIdentityLoginEnrolled(
        AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant,
    ),
    ManagedPostgresqlIdentityLoginUnenrolled(
        AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant,
    ),
    ManagedPostgresqlIdentityRolePasswordCleared(
        AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant,
    ),
    ManagedPostgresqlTemporaryPasswordIssued(
        AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant,
    ),
    ManagedPostgresqlTemporaryPasswordRevoked(
        AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant,
    ),
    YggdrasilProcess(AuditLogEventYggdrasilProcessVariant),
    VirtualDesktopSession(AuditLogEventVirtualDesktopSessionVariant),
    VirtualDesktopTransport(AuditLogEventVirtualDesktopTransportVariant),
    VirtualDesktopChannelRules(AuditLogEventVirtualDesktopChannelRulesVariant),
    VirtualDesktopChannel(AuditLogEventVirtualDesktopChannelVariant),
    AccessRequestCreated(AuditLogEventAccessRequestCreatedVariant),
    AccessRequestApproved(AuditLogEventAccessRequestApprovedVariant),
    AccessRequestApprovalInvalidated(AuditLogEventAccessRequestApprovalInvalidatedVariant),
    AccessRequestNarrowed(AuditLogEventAccessRequestNarrowedVariant),
    AccessRequestRejected(AuditLogEventAccessRequestRejectedVariant),
    AccessRequestCancelled(AuditLogEventAccessRequestCancelledVariant),
    AccessRequestReplaced(AuditLogEventAccessRequestReplacedVariant),
    AccessRelinquished(AuditLogEventAccessRelinquishedVariant),
    AccessRequestExpired(AuditLogEventAccessRequestExpiredVariant),
    AccessRequestApplied(AuditLogEventAccessRequestAppliedVariant),
    AccessRequestApplyFailed(AuditLogEventAccessRequestApplyFailedVariant),
    AccessRequestRetried(AuditLogEventAccessRequestRetriedVariant),
    AccessRequestEscalated(AuditLogEventAccessRequestEscalatedVariant),
    AccessRequestPlatformApproved(AuditLogEventAccessRequestPlatformApprovedVariant),
    QuotaTemporaryRaiseReverted(AuditLogEventQuotaTemporaryRaiseRevertedVariant),
    ApprovalRuleChanged(AuditLogEventApprovalRuleChangedVariant),
    TemporaryGrantExpired(AuditLogEventTemporaryGrantExpiredVariant),
    DirectAccessChangeBypassedRule(AuditLogEventDirectAccessChangeBypassedRuleVariant),
    DirectAccessChanged(AuditLogEventDirectAccessChangedVariant),
    DirectAccessChangeAcknowledged(AuditLogEventDirectAccessChangeAcknowledgedVariant),
    ServiceAccountSponsorChanged(AuditLogEventServiceAccountSponsorChangedVariant),
    ServiceAccountSponsorLost(AuditLogEventServiceAccountSponsorLostVariant),
    SponsoredAccessRemoved(AuditLogEventSponsoredAccessRemovedVariant),
    EnvironmentClassified(AuditLogEventEnvironmentClassifiedVariant),
    LogInvestigation(AuditLogEventLogInvestigationVariant),
    CodeSessionAction(AuditLogEventCodeSessionActionVariant),
    ArgocdConnectionChanged(AuditLogEventArgocdConnectionChangedVariant),
    ArgocdSyncRequested(AuditLogEventArgocdSyncRequestedVariant),
    ArgocdAutoSyncPaused(AuditLogEventArgocdAutoSyncPausedVariant),
    ArgocdAutoSyncResumed(AuditLogEventArgocdAutoSyncResumedVariant),
    ArgocdRevisionChanged(AuditLogEventArgocdRevisionChangedVariant),
    ArgocdApplicationDeleted(AuditLogEventArgocdApplicationDeletedVariant),
    McpToolCall(AuditLogEventMcpToolCallVariant),
    McpGatewayCall(AuditLogEventMcpGatewayCallVariant),
    FederationPeerCall(AuditLogEventFederationPeerCallVariant),
    SecurityRuleChanged(AuditLogEventSecurityRuleChangedVariant),
    CveRuleChanged(AuditLogEventCveRuleChangedVariant),
    WorkloadVulnerabilitiesExported(AuditLogEventWorkloadVulnerabilitiesExportedVariant),
    McpServerChanged(AuditLogEventMcpServerChangedVariant),
    TagsRewrite(AuditLogEventTagsRewriteVariant),
    EgressListChanged(AuditLogEventEgressListChangedVariant),
    EgressItemReviewed(AuditLogEventEgressItemReviewedVariant),
    EgressOrganizationListChanged(AuditLogEventEgressOrganizationListChangedVariant),
    EgressEnvironmentListChanged(AuditLogEventEgressEnvironmentListChangedVariant),
    EgressOfferAccepted(AuditLogEventEgressOfferAcceptedVariant),
    EgressEntryExpiring(AuditLogEventEgressEntryExpiringVariant),
    EgressEntryExpired(AuditLogEventEgressEntryExpiredVariant),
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
            Self::S3GatewayDelegated(_) => Some("s3_gateway_delegated"),
            Self::SftpSession(_) => Some("sftp_session"),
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
            Self::MatrixBotReloginRequested(_) => Some("matrix_bot_relogin_requested"),
            Self::VolumeBackupWorkspaceAccessed(_) => Some("volume_backup_workspace_accessed"),
            Self::VolumeBackupAction(_) => Some("volume_backup_action"),
            Self::ServiceLinkCreated(_) => Some("service_link_created"),
            Self::ServiceLinkDeleted(_) => Some("service_link_deleted"),
            Self::NetworkEdgeCut(_) => Some("network_edge_cut"),
            Self::NetworkEdgeRestored(_) => Some("network_edge_restored"),
            Self::VolumeLifecycle(_) => Some("volume_lifecycle"),
            Self::VirtualMachineChange(_) => Some("virtual_machine_change"),
            Self::ArchiveTransfer(_) => Some("archive_transfer"),
            Self::BucketObjectsCopy(_) => Some("bucket_objects_copy"),
            Self::BucketObjectsMove(_) => Some("bucket_objects_move"),
            Self::PortForward(_) => Some("port_forward"),
            Self::PlatformUplinkEvent(_) => Some("platform_uplink_event"),
            Self::ServiceAccountCredentialsIssued(_) => Some("service_account_credentials_issued"),
            Self::KafkaDataPlane(_) => Some("kafka_data_plane"),
            Self::RedTeamRepositoryRegistered(_) => Some("red_team_repository_registered"),
            Self::RedTeamRunRequested(_) => Some("red_team_run_requested"),
            Self::RedTeamRunCancelled(_) => Some("red_team_run_cancelled"),
            Self::RedTeamFindingTriaged(_) => Some("red_team_finding_triaged"),
            Self::RedTeamFindingsExported(_) => Some("red_team_findings_exported"),
            Self::RedTeamFindingHandedOff(_) => Some("red_team_finding_handed_off"),
            Self::RedTeamSettingsChanged(_) => Some("red_team_settings_changed"),
            Self::RedTeamScheduleDisabled(_) => Some("red_team_schedule_disabled"),
            Self::ManifestsApplied(_) => Some("manifests_applied"),
            Self::HelmConversionRepositoryRegistered(_) => {
                Some("helm_conversion_repository_registered")
            }
            Self::HelmConversionRepositoryDeleted(_) => Some("helm_conversion_repository_deleted"),
            Self::HelmConversionPullRequestsConsent(_) => {
                Some("helm_conversion_pull_requests_consent")
            }
            Self::HelmConversionSettingsUpdated(_) => Some("helm_conversion_settings_updated"),
            Self::HelmConversionRunStarted(_) => Some("helm_conversion_run_started"),
            Self::HelmConversionRunCancelled(_) => Some("helm_conversion_run_cancelled"),
            Self::HelmConversionDeliveryAttempted(_) => Some("helm_conversion_delivery_attempted"),
            Self::HelmConversionBranchPushed(_) => Some("helm_conversion_branch_pushed"),
            Self::HelmConversionPullRequestOpened(_) => Some("helm_conversion_pull_request_opened"),
            Self::HelmConversionDeliveryFailed(_) => Some("helm_conversion_delivery_failed"),
            Self::BucketCreated(_) => Some("bucket_created"),
            Self::BucketObjectLockUpdated(_) => Some("bucket_object_lock_updated"),
            Self::BucketLifecycleUpdated(_) => Some("bucket_lifecycle_updated"),
            Self::SftpExposureChanged(_) => Some("sftp_exposure_changed"),
            Self::SftpAccountCreated(_) => Some("sftp_account_created"),
            Self::SftpAccountDeleted(_) => Some("sftp_account_deleted"),
            Self::SftpAccountUpdated(_) => Some("sftp_account_updated"),
            Self::SftpKeyAdded(_) => Some("sftp_key_added"),
            Self::SftpKeyRevoked(_) => Some("sftp_key_revoked"),
            Self::ManagedPostgresqlIdentityLoginEnrolled(_) => {
                Some("managed_postgresql_identity_login_enrolled")
            }
            Self::ManagedPostgresqlIdentityLoginUnenrolled(_) => {
                Some("managed_postgresql_identity_login_unenrolled")
            }
            Self::ManagedPostgresqlIdentityRolePasswordCleared(_) => {
                Some("managed_postgresql_identity_role_password_cleared")
            }
            Self::ManagedPostgresqlTemporaryPasswordIssued(_) => {
                Some("managed_postgresql_temporary_password_issued")
            }
            Self::ManagedPostgresqlTemporaryPasswordRevoked(_) => {
                Some("managed_postgresql_temporary_password_revoked")
            }
            Self::YggdrasilProcess(_) => Some("yggdrasil_process"),
            Self::VirtualDesktopSession(_) => Some("virtual_desktop_session"),
            Self::VirtualDesktopTransport(_) => Some("virtual_desktop_transport"),
            Self::VirtualDesktopChannelRules(_) => Some("virtual_desktop_channel_rules"),
            Self::VirtualDesktopChannel(_) => Some("virtual_desktop_channel"),
            Self::AccessRequestCreated(_) => Some("access_request_created"),
            Self::AccessRequestApproved(_) => Some("access_request_approved"),
            Self::AccessRequestApprovalInvalidated(_) => {
                Some("access_request_approval_invalidated")
            }
            Self::AccessRequestNarrowed(_) => Some("access_request_narrowed"),
            Self::AccessRequestRejected(_) => Some("access_request_rejected"),
            Self::AccessRequestCancelled(_) => Some("access_request_cancelled"),
            Self::AccessRequestReplaced(_) => Some("access_request_replaced"),
            Self::AccessRelinquished(_) => Some("access_relinquished"),
            Self::AccessRequestExpired(_) => Some("access_request_expired"),
            Self::AccessRequestApplied(_) => Some("access_request_applied"),
            Self::AccessRequestApplyFailed(_) => Some("access_request_apply_failed"),
            Self::AccessRequestRetried(_) => Some("access_request_retried"),
            Self::AccessRequestEscalated(_) => Some("access_request_escalated"),
            Self::AccessRequestPlatformApproved(_) => Some("access_request_platform_approved"),
            Self::QuotaTemporaryRaiseReverted(_) => Some("quota_temporary_raise_reverted"),
            Self::ApprovalRuleChanged(_) => Some("approval_rule_changed"),
            Self::TemporaryGrantExpired(_) => Some("temporary_grant_expired"),
            Self::DirectAccessChangeBypassedRule(_) => Some("direct_access_change_bypassed_rule"),
            Self::DirectAccessChanged(_) => Some("direct_access_changed"),
            Self::DirectAccessChangeAcknowledged(_) => Some("direct_access_change_acknowledged"),
            Self::ServiceAccountSponsorChanged(_) => Some("service_account_sponsor_changed"),
            Self::ServiceAccountSponsorLost(_) => Some("service_account_sponsor_lost"),
            Self::SponsoredAccessRemoved(_) => Some("sponsored_access_removed"),
            Self::EnvironmentClassified(_) => Some("environment_classified"),
            Self::LogInvestigation(_) => Some("log_investigation"),
            Self::CodeSessionAction(_) => Some("code_session_action"),
            Self::ArgocdConnectionChanged(_) => Some("argocd_connection_changed"),
            Self::ArgocdSyncRequested(_) => Some("argocd_sync_requested"),
            Self::ArgocdAutoSyncPaused(_) => Some("argocd_auto_sync_paused"),
            Self::ArgocdAutoSyncResumed(_) => Some("argocd_auto_sync_resumed"),
            Self::ArgocdRevisionChanged(_) => Some("argocd_revision_changed"),
            Self::ArgocdApplicationDeleted(_) => Some("argocd_application_deleted"),
            Self::McpToolCall(_) => Some("mcp_tool_call"),
            Self::McpGatewayCall(_) => Some("mcp_gateway_call"),
            Self::FederationPeerCall(_) => Some("federation_peer_call"),
            Self::SecurityRuleChanged(_) => Some("security_rule_changed"),
            Self::CveRuleChanged(_) => Some("cve_rule_changed"),
            Self::WorkloadVulnerabilitiesExported(_) => Some("workload_vulnerabilities_exported"),
            Self::McpServerChanged(_) => Some("mcp_server_changed"),
            Self::TagsRewrite(_) => Some("tags_rewrite"),
            Self::EgressListChanged(_) => Some("egress_list_changed"),
            Self::EgressItemReviewed(_) => Some("egress_item_reviewed"),
            Self::EgressOrganizationListChanged(_) => Some("egress_organization_list_changed"),
            Self::EgressEnvironmentListChanged(_) => Some("egress_environment_list_changed"),
            Self::EgressOfferAccepted(_) => Some("egress_offer_accepted"),
            Self::EgressEntryExpiring(_) => Some("egress_entry_expiring"),
            Self::EgressEntryExpired(_) => Some("egress_entry_expired"),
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

impl From<AuditLogEventS3GatewayDelegatedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventS3GatewayDelegatedVariant) -> Self {
        Self::S3GatewayDelegated(value)
    }
}

impl From<AuditLogEventSftpSessionVariant> for AuditLogEvent {
    fn from(value: AuditLogEventSftpSessionVariant) -> Self {
        Self::SftpSession(value)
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

impl From<AuditLogEventMatrixBotReloginRequestedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventMatrixBotReloginRequestedVariant) -> Self {
        Self::MatrixBotReloginRequested(value)
    }
}

impl From<AuditLogEventVolumeBackupWorkspaceAccessedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventVolumeBackupWorkspaceAccessedVariant) -> Self {
        Self::VolumeBackupWorkspaceAccessed(value)
    }
}

impl From<AuditLogEventVolumeBackupActionVariant> for AuditLogEvent {
    fn from(value: AuditLogEventVolumeBackupActionVariant) -> Self {
        Self::VolumeBackupAction(value)
    }
}

impl From<AuditLogEventServiceLinkCreatedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventServiceLinkCreatedVariant) -> Self {
        Self::ServiceLinkCreated(value)
    }
}

impl From<AuditLogEventServiceLinkDeletedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventServiceLinkDeletedVariant) -> Self {
        Self::ServiceLinkDeleted(value)
    }
}

impl From<AuditLogEventNetworkEdgeCutVariant> for AuditLogEvent {
    fn from(value: AuditLogEventNetworkEdgeCutVariant) -> Self {
        Self::NetworkEdgeCut(value)
    }
}

impl From<AuditLogEventNetworkEdgeRestoredVariant> for AuditLogEvent {
    fn from(value: AuditLogEventNetworkEdgeRestoredVariant) -> Self {
        Self::NetworkEdgeRestored(value)
    }
}

impl From<AuditLogEventVolumeLifecycleVariant> for AuditLogEvent {
    fn from(value: AuditLogEventVolumeLifecycleVariant) -> Self {
        Self::VolumeLifecycle(value)
    }
}

impl From<AuditLogEventVirtualMachineChangeVariant> for AuditLogEvent {
    fn from(value: AuditLogEventVirtualMachineChangeVariant) -> Self {
        Self::VirtualMachineChange(value)
    }
}

impl From<AuditLogEventArchiveTransferVariant> for AuditLogEvent {
    fn from(value: AuditLogEventArchiveTransferVariant) -> Self {
        Self::ArchiveTransfer(value)
    }
}

impl From<AuditLogEventBucketObjectsCopyVariant> for AuditLogEvent {
    fn from(value: AuditLogEventBucketObjectsCopyVariant) -> Self {
        Self::BucketObjectsCopy(value)
    }
}

impl From<AuditLogEventBucketObjectsMoveVariant> for AuditLogEvent {
    fn from(value: AuditLogEventBucketObjectsMoveVariant) -> Self {
        Self::BucketObjectsMove(value)
    }
}

impl From<AuditLogEventPortForwardVariant> for AuditLogEvent {
    fn from(value: AuditLogEventPortForwardVariant) -> Self {
        Self::PortForward(value)
    }
}

impl From<AuditLogEventPlatformUplinkEventVariant> for AuditLogEvent {
    fn from(value: AuditLogEventPlatformUplinkEventVariant) -> Self {
        Self::PlatformUplinkEvent(value)
    }
}

impl From<AuditLogEventServiceAccountCredentialsIssuedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventServiceAccountCredentialsIssuedVariant) -> Self {
        Self::ServiceAccountCredentialsIssued(value)
    }
}

impl From<AuditLogEventKafkaDataPlaneVariant> for AuditLogEvent {
    fn from(value: AuditLogEventKafkaDataPlaneVariant) -> Self {
        Self::KafkaDataPlane(value)
    }
}

impl From<AuditLogEventRedTeamRepositoryRegisteredVariant> for AuditLogEvent {
    fn from(value: AuditLogEventRedTeamRepositoryRegisteredVariant) -> Self {
        Self::RedTeamRepositoryRegistered(value)
    }
}

impl From<AuditLogEventRedTeamRunRequestedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventRedTeamRunRequestedVariant) -> Self {
        Self::RedTeamRunRequested(value)
    }
}

impl From<AuditLogEventRedTeamRunCancelledVariant> for AuditLogEvent {
    fn from(value: AuditLogEventRedTeamRunCancelledVariant) -> Self {
        Self::RedTeamRunCancelled(value)
    }
}

impl From<AuditLogEventRedTeamFindingTriagedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventRedTeamFindingTriagedVariant) -> Self {
        Self::RedTeamFindingTriaged(value)
    }
}

impl From<AuditLogEventRedTeamFindingsExportedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventRedTeamFindingsExportedVariant) -> Self {
        Self::RedTeamFindingsExported(value)
    }
}

impl From<AuditLogEventRedTeamFindingHandedOffVariant> for AuditLogEvent {
    fn from(value: AuditLogEventRedTeamFindingHandedOffVariant) -> Self {
        Self::RedTeamFindingHandedOff(value)
    }
}

impl From<AuditLogEventRedTeamSettingsChangedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventRedTeamSettingsChangedVariant) -> Self {
        Self::RedTeamSettingsChanged(value)
    }
}

impl From<AuditLogEventRedTeamScheduleDisabledVariant> for AuditLogEvent {
    fn from(value: AuditLogEventRedTeamScheduleDisabledVariant) -> Self {
        Self::RedTeamScheduleDisabled(value)
    }
}

impl From<AuditLogEventManifestsAppliedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventManifestsAppliedVariant) -> Self {
        Self::ManifestsApplied(value)
    }
}

impl From<AuditLogEventHelmConversionRepositoryRegisteredVariant> for AuditLogEvent {
    fn from(value: AuditLogEventHelmConversionRepositoryRegisteredVariant) -> Self {
        Self::HelmConversionRepositoryRegistered(value)
    }
}

impl From<AuditLogEventHelmConversionRepositoryDeletedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventHelmConversionRepositoryDeletedVariant) -> Self {
        Self::HelmConversionRepositoryDeleted(value)
    }
}

impl From<AuditLogEventHelmConversionPullRequestsConsentVariant> for AuditLogEvent {
    fn from(value: AuditLogEventHelmConversionPullRequestsConsentVariant) -> Self {
        Self::HelmConversionPullRequestsConsent(value)
    }
}

impl From<AuditLogEventHelmConversionSettingsUpdatedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventHelmConversionSettingsUpdatedVariant) -> Self {
        Self::HelmConversionSettingsUpdated(value)
    }
}

impl From<AuditLogEventHelmConversionRunStartedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventHelmConversionRunStartedVariant) -> Self {
        Self::HelmConversionRunStarted(value)
    }
}

impl From<AuditLogEventHelmConversionRunCancelledVariant> for AuditLogEvent {
    fn from(value: AuditLogEventHelmConversionRunCancelledVariant) -> Self {
        Self::HelmConversionRunCancelled(value)
    }
}

impl From<AuditLogEventHelmConversionDeliveryAttemptedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventHelmConversionDeliveryAttemptedVariant) -> Self {
        Self::HelmConversionDeliveryAttempted(value)
    }
}

impl From<AuditLogEventHelmConversionBranchPushedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventHelmConversionBranchPushedVariant) -> Self {
        Self::HelmConversionBranchPushed(value)
    }
}

impl From<AuditLogEventHelmConversionPullRequestOpenedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventHelmConversionPullRequestOpenedVariant) -> Self {
        Self::HelmConversionPullRequestOpened(value)
    }
}

impl From<AuditLogEventHelmConversionDeliveryFailedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventHelmConversionDeliveryFailedVariant) -> Self {
        Self::HelmConversionDeliveryFailed(value)
    }
}

impl From<AuditLogEventBucketCreatedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventBucketCreatedVariant) -> Self {
        Self::BucketCreated(value)
    }
}

impl From<AuditLogEventBucketObjectLockUpdatedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventBucketObjectLockUpdatedVariant) -> Self {
        Self::BucketObjectLockUpdated(value)
    }
}

impl From<AuditLogEventBucketLifecycleUpdatedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventBucketLifecycleUpdatedVariant) -> Self {
        Self::BucketLifecycleUpdated(value)
    }
}

impl From<AuditLogEventSftpExposureChangedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventSftpExposureChangedVariant) -> Self {
        Self::SftpExposureChanged(value)
    }
}

impl From<AuditLogEventSftpAccountCreatedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventSftpAccountCreatedVariant) -> Self {
        Self::SftpAccountCreated(value)
    }
}

impl From<AuditLogEventSftpAccountDeletedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventSftpAccountDeletedVariant) -> Self {
        Self::SftpAccountDeleted(value)
    }
}

impl From<AuditLogEventSftpAccountUpdatedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventSftpAccountUpdatedVariant) -> Self {
        Self::SftpAccountUpdated(value)
    }
}

impl From<AuditLogEventSftpKeyAddedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventSftpKeyAddedVariant) -> Self {
        Self::SftpKeyAdded(value)
    }
}

impl From<AuditLogEventSftpKeyRevokedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventSftpKeyRevokedVariant) -> Self {
        Self::SftpKeyRevoked(value)
    }
}

impl From<AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant> for AuditLogEvent {
    fn from(value: AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant) -> Self {
        Self::ManagedPostgresqlIdentityLoginEnrolled(value)
    }
}

impl From<AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant> for AuditLogEvent {
    fn from(value: AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant) -> Self {
        Self::ManagedPostgresqlIdentityLoginUnenrolled(value)
    }
}

impl From<AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant) -> Self {
        Self::ManagedPostgresqlIdentityRolePasswordCleared(value)
    }
}

impl From<AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant) -> Self {
        Self::ManagedPostgresqlTemporaryPasswordIssued(value)
    }
}

impl From<AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant) -> Self {
        Self::ManagedPostgresqlTemporaryPasswordRevoked(value)
    }
}

impl From<AuditLogEventYggdrasilProcessVariant> for AuditLogEvent {
    fn from(value: AuditLogEventYggdrasilProcessVariant) -> Self {
        Self::YggdrasilProcess(value)
    }
}

impl From<AuditLogEventVirtualDesktopSessionVariant> for AuditLogEvent {
    fn from(value: AuditLogEventVirtualDesktopSessionVariant) -> Self {
        Self::VirtualDesktopSession(value)
    }
}

impl From<AuditLogEventVirtualDesktopTransportVariant> for AuditLogEvent {
    fn from(value: AuditLogEventVirtualDesktopTransportVariant) -> Self {
        Self::VirtualDesktopTransport(value)
    }
}

impl From<AuditLogEventVirtualDesktopChannelRulesVariant> for AuditLogEvent {
    fn from(value: AuditLogEventVirtualDesktopChannelRulesVariant) -> Self {
        Self::VirtualDesktopChannelRules(value)
    }
}

impl From<AuditLogEventVirtualDesktopChannelVariant> for AuditLogEvent {
    fn from(value: AuditLogEventVirtualDesktopChannelVariant) -> Self {
        Self::VirtualDesktopChannel(value)
    }
}

impl From<AuditLogEventAccessRequestCreatedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventAccessRequestCreatedVariant) -> Self {
        Self::AccessRequestCreated(value)
    }
}

impl From<AuditLogEventAccessRequestApprovedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventAccessRequestApprovedVariant) -> Self {
        Self::AccessRequestApproved(value)
    }
}

impl From<AuditLogEventAccessRequestApprovalInvalidatedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventAccessRequestApprovalInvalidatedVariant) -> Self {
        Self::AccessRequestApprovalInvalidated(value)
    }
}

impl From<AuditLogEventAccessRequestNarrowedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventAccessRequestNarrowedVariant) -> Self {
        Self::AccessRequestNarrowed(value)
    }
}

impl From<AuditLogEventAccessRequestRejectedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventAccessRequestRejectedVariant) -> Self {
        Self::AccessRequestRejected(value)
    }
}

impl From<AuditLogEventAccessRequestCancelledVariant> for AuditLogEvent {
    fn from(value: AuditLogEventAccessRequestCancelledVariant) -> Self {
        Self::AccessRequestCancelled(value)
    }
}

impl From<AuditLogEventAccessRequestReplacedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventAccessRequestReplacedVariant) -> Self {
        Self::AccessRequestReplaced(value)
    }
}

impl From<AuditLogEventAccessRelinquishedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventAccessRelinquishedVariant) -> Self {
        Self::AccessRelinquished(value)
    }
}

impl From<AuditLogEventAccessRequestExpiredVariant> for AuditLogEvent {
    fn from(value: AuditLogEventAccessRequestExpiredVariant) -> Self {
        Self::AccessRequestExpired(value)
    }
}

impl From<AuditLogEventAccessRequestAppliedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventAccessRequestAppliedVariant) -> Self {
        Self::AccessRequestApplied(value)
    }
}

impl From<AuditLogEventAccessRequestApplyFailedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventAccessRequestApplyFailedVariant) -> Self {
        Self::AccessRequestApplyFailed(value)
    }
}

impl From<AuditLogEventAccessRequestRetriedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventAccessRequestRetriedVariant) -> Self {
        Self::AccessRequestRetried(value)
    }
}

impl From<AuditLogEventAccessRequestEscalatedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventAccessRequestEscalatedVariant) -> Self {
        Self::AccessRequestEscalated(value)
    }
}

impl From<AuditLogEventAccessRequestPlatformApprovedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventAccessRequestPlatformApprovedVariant) -> Self {
        Self::AccessRequestPlatformApproved(value)
    }
}

impl From<AuditLogEventQuotaTemporaryRaiseRevertedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventQuotaTemporaryRaiseRevertedVariant) -> Self {
        Self::QuotaTemporaryRaiseReverted(value)
    }
}

impl From<AuditLogEventApprovalRuleChangedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventApprovalRuleChangedVariant) -> Self {
        Self::ApprovalRuleChanged(value)
    }
}

impl From<AuditLogEventTemporaryGrantExpiredVariant> for AuditLogEvent {
    fn from(value: AuditLogEventTemporaryGrantExpiredVariant) -> Self {
        Self::TemporaryGrantExpired(value)
    }
}

impl From<AuditLogEventDirectAccessChangeBypassedRuleVariant> for AuditLogEvent {
    fn from(value: AuditLogEventDirectAccessChangeBypassedRuleVariant) -> Self {
        Self::DirectAccessChangeBypassedRule(value)
    }
}

impl From<AuditLogEventDirectAccessChangedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventDirectAccessChangedVariant) -> Self {
        Self::DirectAccessChanged(value)
    }
}

impl From<AuditLogEventDirectAccessChangeAcknowledgedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventDirectAccessChangeAcknowledgedVariant) -> Self {
        Self::DirectAccessChangeAcknowledged(value)
    }
}

impl From<AuditLogEventServiceAccountSponsorChangedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventServiceAccountSponsorChangedVariant) -> Self {
        Self::ServiceAccountSponsorChanged(value)
    }
}

impl From<AuditLogEventServiceAccountSponsorLostVariant> for AuditLogEvent {
    fn from(value: AuditLogEventServiceAccountSponsorLostVariant) -> Self {
        Self::ServiceAccountSponsorLost(value)
    }
}

impl From<AuditLogEventSponsoredAccessRemovedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventSponsoredAccessRemovedVariant) -> Self {
        Self::SponsoredAccessRemoved(value)
    }
}

impl From<AuditLogEventEnvironmentClassifiedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventEnvironmentClassifiedVariant) -> Self {
        Self::EnvironmentClassified(value)
    }
}

impl From<AuditLogEventLogInvestigationVariant> for AuditLogEvent {
    fn from(value: AuditLogEventLogInvestigationVariant) -> Self {
        Self::LogInvestigation(value)
    }
}

impl From<AuditLogEventCodeSessionActionVariant> for AuditLogEvent {
    fn from(value: AuditLogEventCodeSessionActionVariant) -> Self {
        Self::CodeSessionAction(value)
    }
}

impl From<AuditLogEventArgocdConnectionChangedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventArgocdConnectionChangedVariant) -> Self {
        Self::ArgocdConnectionChanged(value)
    }
}

impl From<AuditLogEventArgocdSyncRequestedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventArgocdSyncRequestedVariant) -> Self {
        Self::ArgocdSyncRequested(value)
    }
}

impl From<AuditLogEventArgocdAutoSyncPausedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventArgocdAutoSyncPausedVariant) -> Self {
        Self::ArgocdAutoSyncPaused(value)
    }
}

impl From<AuditLogEventArgocdAutoSyncResumedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventArgocdAutoSyncResumedVariant) -> Self {
        Self::ArgocdAutoSyncResumed(value)
    }
}

impl From<AuditLogEventArgocdRevisionChangedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventArgocdRevisionChangedVariant) -> Self {
        Self::ArgocdRevisionChanged(value)
    }
}

impl From<AuditLogEventArgocdApplicationDeletedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventArgocdApplicationDeletedVariant) -> Self {
        Self::ArgocdApplicationDeleted(value)
    }
}

impl From<AuditLogEventMcpToolCallVariant> for AuditLogEvent {
    fn from(value: AuditLogEventMcpToolCallVariant) -> Self {
        Self::McpToolCall(value)
    }
}

impl From<AuditLogEventMcpGatewayCallVariant> for AuditLogEvent {
    fn from(value: AuditLogEventMcpGatewayCallVariant) -> Self {
        Self::McpGatewayCall(value)
    }
}

impl From<AuditLogEventFederationPeerCallVariant> for AuditLogEvent {
    fn from(value: AuditLogEventFederationPeerCallVariant) -> Self {
        Self::FederationPeerCall(value)
    }
}

impl From<AuditLogEventSecurityRuleChangedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventSecurityRuleChangedVariant) -> Self {
        Self::SecurityRuleChanged(value)
    }
}

impl From<AuditLogEventCveRuleChangedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventCveRuleChangedVariant) -> Self {
        Self::CveRuleChanged(value)
    }
}

impl From<AuditLogEventWorkloadVulnerabilitiesExportedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventWorkloadVulnerabilitiesExportedVariant) -> Self {
        Self::WorkloadVulnerabilitiesExported(value)
    }
}

impl From<AuditLogEventMcpServerChangedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventMcpServerChangedVariant) -> Self {
        Self::McpServerChanged(value)
    }
}

impl From<AuditLogEventTagsRewriteVariant> for AuditLogEvent {
    fn from(value: AuditLogEventTagsRewriteVariant) -> Self {
        Self::TagsRewrite(value)
    }
}

impl From<AuditLogEventEgressListChangedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventEgressListChangedVariant) -> Self {
        Self::EgressListChanged(value)
    }
}

impl From<AuditLogEventEgressItemReviewedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventEgressItemReviewedVariant) -> Self {
        Self::EgressItemReviewed(value)
    }
}

impl From<AuditLogEventEgressOrganizationListChangedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventEgressOrganizationListChangedVariant) -> Self {
        Self::EgressOrganizationListChanged(value)
    }
}

impl From<AuditLogEventEgressEnvironmentListChangedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventEgressEnvironmentListChangedVariant) -> Self {
        Self::EgressEnvironmentListChanged(value)
    }
}

impl From<AuditLogEventEgressOfferAcceptedVariant> for AuditLogEvent {
    fn from(value: AuditLogEventEgressOfferAcceptedVariant) -> Self {
        Self::EgressOfferAccepted(value)
    }
}

impl From<AuditLogEventEgressEntryExpiringVariant> for AuditLogEvent {
    fn from(value: AuditLogEventEgressEntryExpiringVariant) -> Self {
        Self::EgressEntryExpiring(value)
    }
}

impl From<AuditLogEventEgressEntryExpiredVariant> for AuditLogEvent {
    fn from(value: AuditLogEventEgressEntryExpiredVariant) -> Self {
        Self::EgressEntryExpired(value)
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
            Self::S3GatewayDelegated(value) => {
                codec::internally_tagged(serializer, "type", "s3_gateway_delegated", value)
            }
            Self::SftpSession(value) => {
                codec::internally_tagged(serializer, "type", "sftp_session", value)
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
            Self::MatrixBotReloginRequested(value) => {
                codec::internally_tagged(serializer, "type", "matrix_bot_relogin_requested", value)
            }
            Self::VolumeBackupWorkspaceAccessed(value) => codec::internally_tagged(
                serializer,
                "type",
                "volume_backup_workspace_accessed",
                value,
            ),
            Self::VolumeBackupAction(value) => {
                codec::internally_tagged(serializer, "type", "volume_backup_action", value)
            }
            Self::ServiceLinkCreated(value) => {
                codec::internally_tagged(serializer, "type", "service_link_created", value)
            }
            Self::ServiceLinkDeleted(value) => {
                codec::internally_tagged(serializer, "type", "service_link_deleted", value)
            }
            Self::NetworkEdgeCut(value) => {
                codec::internally_tagged(serializer, "type", "network_edge_cut", value)
            }
            Self::NetworkEdgeRestored(value) => {
                codec::internally_tagged(serializer, "type", "network_edge_restored", value)
            }
            Self::VolumeLifecycle(value) => {
                codec::internally_tagged(serializer, "type", "volume_lifecycle", value)
            }
            Self::VirtualMachineChange(value) => {
                codec::internally_tagged(serializer, "type", "virtual_machine_change", value)
            }
            Self::ArchiveTransfer(value) => {
                codec::internally_tagged(serializer, "type", "archive_transfer", value)
            }
            Self::BucketObjectsCopy(value) => {
                codec::internally_tagged(serializer, "type", "bucket_objects_copy", value)
            }
            Self::BucketObjectsMove(value) => {
                codec::internally_tagged(serializer, "type", "bucket_objects_move", value)
            }
            Self::PortForward(value) => {
                codec::internally_tagged(serializer, "type", "port_forward", value)
            }
            Self::PlatformUplinkEvent(value) => {
                codec::internally_tagged(serializer, "type", "platform_uplink_event", value)
            }
            Self::ServiceAccountCredentialsIssued(value) => codec::internally_tagged(
                serializer,
                "type",
                "service_account_credentials_issued",
                value,
            ),
            Self::KafkaDataPlane(value) => {
                codec::internally_tagged(serializer, "type", "kafka_data_plane", value)
            }
            Self::RedTeamRepositoryRegistered(value) => codec::internally_tagged(
                serializer,
                "type",
                "red_team_repository_registered",
                value,
            ),
            Self::RedTeamRunRequested(value) => {
                codec::internally_tagged(serializer, "type", "red_team_run_requested", value)
            }
            Self::RedTeamRunCancelled(value) => {
                codec::internally_tagged(serializer, "type", "red_team_run_cancelled", value)
            }
            Self::RedTeamFindingTriaged(value) => {
                codec::internally_tagged(serializer, "type", "red_team_finding_triaged", value)
            }
            Self::RedTeamFindingsExported(value) => {
                codec::internally_tagged(serializer, "type", "red_team_findings_exported", value)
            }
            Self::RedTeamFindingHandedOff(value) => {
                codec::internally_tagged(serializer, "type", "red_team_finding_handed_off", value)
            }
            Self::RedTeamSettingsChanged(value) => {
                codec::internally_tagged(serializer, "type", "red_team_settings_changed", value)
            }
            Self::RedTeamScheduleDisabled(value) => {
                codec::internally_tagged(serializer, "type", "red_team_schedule_disabled", value)
            }
            Self::ManifestsApplied(value) => {
                codec::internally_tagged(serializer, "type", "manifests_applied", value)
            }
            Self::HelmConversionRepositoryRegistered(value) => codec::internally_tagged(
                serializer,
                "type",
                "helm_conversion_repository_registered",
                value,
            ),
            Self::HelmConversionRepositoryDeleted(value) => codec::internally_tagged(
                serializer,
                "type",
                "helm_conversion_repository_deleted",
                value,
            ),
            Self::HelmConversionPullRequestsConsent(value) => codec::internally_tagged(
                serializer,
                "type",
                "helm_conversion_pull_requests_consent",
                value,
            ),
            Self::HelmConversionSettingsUpdated(value) => codec::internally_tagged(
                serializer,
                "type",
                "helm_conversion_settings_updated",
                value,
            ),
            Self::HelmConversionRunStarted(value) => {
                codec::internally_tagged(serializer, "type", "helm_conversion_run_started", value)
            }
            Self::HelmConversionRunCancelled(value) => {
                codec::internally_tagged(serializer, "type", "helm_conversion_run_cancelled", value)
            }
            Self::HelmConversionDeliveryAttempted(value) => codec::internally_tagged(
                serializer,
                "type",
                "helm_conversion_delivery_attempted",
                value,
            ),
            Self::HelmConversionBranchPushed(value) => {
                codec::internally_tagged(serializer, "type", "helm_conversion_branch_pushed", value)
            }
            Self::HelmConversionPullRequestOpened(value) => codec::internally_tagged(
                serializer,
                "type",
                "helm_conversion_pull_request_opened",
                value,
            ),
            Self::HelmConversionDeliveryFailed(value) => codec::internally_tagged(
                serializer,
                "type",
                "helm_conversion_delivery_failed",
                value,
            ),
            Self::BucketCreated(value) => {
                codec::internally_tagged(serializer, "type", "bucket_created", value)
            }
            Self::BucketObjectLockUpdated(value) => {
                codec::internally_tagged(serializer, "type", "bucket_object_lock_updated", value)
            }
            Self::BucketLifecycleUpdated(value) => {
                codec::internally_tagged(serializer, "type", "bucket_lifecycle_updated", value)
            }
            Self::SftpExposureChanged(value) => {
                codec::internally_tagged(serializer, "type", "sftp_exposure_changed", value)
            }
            Self::SftpAccountCreated(value) => {
                codec::internally_tagged(serializer, "type", "sftp_account_created", value)
            }
            Self::SftpAccountDeleted(value) => {
                codec::internally_tagged(serializer, "type", "sftp_account_deleted", value)
            }
            Self::SftpAccountUpdated(value) => {
                codec::internally_tagged(serializer, "type", "sftp_account_updated", value)
            }
            Self::SftpKeyAdded(value) => {
                codec::internally_tagged(serializer, "type", "sftp_key_added", value)
            }
            Self::SftpKeyRevoked(value) => {
                codec::internally_tagged(serializer, "type", "sftp_key_revoked", value)
            }
            Self::ManagedPostgresqlIdentityLoginEnrolled(value) => codec::internally_tagged(
                serializer,
                "type",
                "managed_postgresql_identity_login_enrolled",
                value,
            ),
            Self::ManagedPostgresqlIdentityLoginUnenrolled(value) => codec::internally_tagged(
                serializer,
                "type",
                "managed_postgresql_identity_login_unenrolled",
                value,
            ),
            Self::ManagedPostgresqlIdentityRolePasswordCleared(value) => codec::internally_tagged(
                serializer,
                "type",
                "managed_postgresql_identity_role_password_cleared",
                value,
            ),
            Self::ManagedPostgresqlTemporaryPasswordIssued(value) => codec::internally_tagged(
                serializer,
                "type",
                "managed_postgresql_temporary_password_issued",
                value,
            ),
            Self::ManagedPostgresqlTemporaryPasswordRevoked(value) => codec::internally_tagged(
                serializer,
                "type",
                "managed_postgresql_temporary_password_revoked",
                value,
            ),
            Self::YggdrasilProcess(value) => {
                codec::internally_tagged(serializer, "type", "yggdrasil_process", value)
            }
            Self::VirtualDesktopSession(value) => {
                codec::internally_tagged(serializer, "type", "virtual_desktop_session", value)
            }
            Self::VirtualDesktopTransport(value) => {
                codec::internally_tagged(serializer, "type", "virtual_desktop_transport", value)
            }
            Self::VirtualDesktopChannelRules(value) => {
                codec::internally_tagged(serializer, "type", "virtual_desktop_channel_rules", value)
            }
            Self::VirtualDesktopChannel(value) => {
                codec::internally_tagged(serializer, "type", "virtual_desktop_channel", value)
            }
            Self::AccessRequestCreated(value) => {
                codec::internally_tagged(serializer, "type", "access_request_created", value)
            }
            Self::AccessRequestApproved(value) => {
                codec::internally_tagged(serializer, "type", "access_request_approved", value)
            }
            Self::AccessRequestApprovalInvalidated(value) => codec::internally_tagged(
                serializer,
                "type",
                "access_request_approval_invalidated",
                value,
            ),
            Self::AccessRequestNarrowed(value) => {
                codec::internally_tagged(serializer, "type", "access_request_narrowed", value)
            }
            Self::AccessRequestRejected(value) => {
                codec::internally_tagged(serializer, "type", "access_request_rejected", value)
            }
            Self::AccessRequestCancelled(value) => {
                codec::internally_tagged(serializer, "type", "access_request_cancelled", value)
            }
            Self::AccessRequestReplaced(value) => {
                codec::internally_tagged(serializer, "type", "access_request_replaced", value)
            }
            Self::AccessRelinquished(value) => {
                codec::internally_tagged(serializer, "type", "access_relinquished", value)
            }
            Self::AccessRequestExpired(value) => {
                codec::internally_tagged(serializer, "type", "access_request_expired", value)
            }
            Self::AccessRequestApplied(value) => {
                codec::internally_tagged(serializer, "type", "access_request_applied", value)
            }
            Self::AccessRequestApplyFailed(value) => {
                codec::internally_tagged(serializer, "type", "access_request_apply_failed", value)
            }
            Self::AccessRequestRetried(value) => {
                codec::internally_tagged(serializer, "type", "access_request_retried", value)
            }
            Self::AccessRequestEscalated(value) => {
                codec::internally_tagged(serializer, "type", "access_request_escalated", value)
            }
            Self::AccessRequestPlatformApproved(value) => codec::internally_tagged(
                serializer,
                "type",
                "access_request_platform_approved",
                value,
            ),
            Self::QuotaTemporaryRaiseReverted(value) => codec::internally_tagged(
                serializer,
                "type",
                "quota_temporary_raise_reverted",
                value,
            ),
            Self::ApprovalRuleChanged(value) => {
                codec::internally_tagged(serializer, "type", "approval_rule_changed", value)
            }
            Self::TemporaryGrantExpired(value) => {
                codec::internally_tagged(serializer, "type", "temporary_grant_expired", value)
            }
            Self::DirectAccessChangeBypassedRule(value) => codec::internally_tagged(
                serializer,
                "type",
                "direct_access_change_bypassed_rule",
                value,
            ),
            Self::DirectAccessChanged(value) => {
                codec::internally_tagged(serializer, "type", "direct_access_changed", value)
            }
            Self::DirectAccessChangeAcknowledged(value) => codec::internally_tagged(
                serializer,
                "type",
                "direct_access_change_acknowledged",
                value,
            ),
            Self::ServiceAccountSponsorChanged(value) => codec::internally_tagged(
                serializer,
                "type",
                "service_account_sponsor_changed",
                value,
            ),
            Self::ServiceAccountSponsorLost(value) => {
                codec::internally_tagged(serializer, "type", "service_account_sponsor_lost", value)
            }
            Self::SponsoredAccessRemoved(value) => {
                codec::internally_tagged(serializer, "type", "sponsored_access_removed", value)
            }
            Self::EnvironmentClassified(value) => {
                codec::internally_tagged(serializer, "type", "environment_classified", value)
            }
            Self::LogInvestigation(value) => {
                codec::internally_tagged(serializer, "type", "log_investigation", value)
            }
            Self::CodeSessionAction(value) => {
                codec::internally_tagged(serializer, "type", "code_session_action", value)
            }
            Self::ArgocdConnectionChanged(value) => {
                codec::internally_tagged(serializer, "type", "argocd_connection_changed", value)
            }
            Self::ArgocdSyncRequested(value) => {
                codec::internally_tagged(serializer, "type", "argocd_sync_requested", value)
            }
            Self::ArgocdAutoSyncPaused(value) => {
                codec::internally_tagged(serializer, "type", "argocd_auto_sync_paused", value)
            }
            Self::ArgocdAutoSyncResumed(value) => {
                codec::internally_tagged(serializer, "type", "argocd_auto_sync_resumed", value)
            }
            Self::ArgocdRevisionChanged(value) => {
                codec::internally_tagged(serializer, "type", "argocd_revision_changed", value)
            }
            Self::ArgocdApplicationDeleted(value) => {
                codec::internally_tagged(serializer, "type", "argocd_application_deleted", value)
            }
            Self::McpToolCall(value) => {
                codec::internally_tagged(serializer, "type", "mcp_tool_call", value)
            }
            Self::McpGatewayCall(value) => {
                codec::internally_tagged(serializer, "type", "mcp_gateway_call", value)
            }
            Self::FederationPeerCall(value) => {
                codec::internally_tagged(serializer, "type", "federation_peer_call", value)
            }
            Self::SecurityRuleChanged(value) => {
                codec::internally_tagged(serializer, "type", "security_rule_changed", value)
            }
            Self::CveRuleChanged(value) => {
                codec::internally_tagged(serializer, "type", "cve_rule_changed", value)
            }
            Self::WorkloadVulnerabilitiesExported(value) => codec::internally_tagged(
                serializer,
                "type",
                "workload_vulnerabilities_exported",
                value,
            ),
            Self::McpServerChanged(value) => {
                codec::internally_tagged(serializer, "type", "mcp_server_changed", value)
            }
            Self::TagsRewrite(value) => {
                codec::internally_tagged(serializer, "type", "tags_rewrite", value)
            }
            Self::EgressListChanged(value) => {
                codec::internally_tagged(serializer, "type", "egress_list_changed", value)
            }
            Self::EgressItemReviewed(value) => {
                codec::internally_tagged(serializer, "type", "egress_item_reviewed", value)
            }
            Self::EgressOrganizationListChanged(value) => codec::internally_tagged(
                serializer,
                "type",
                "egress_organization_list_changed",
                value,
            ),
            Self::EgressEnvironmentListChanged(value) => codec::internally_tagged(
                serializer,
                "type",
                "egress_environment_list_changed",
                value,
            ),
            Self::EgressOfferAccepted(value) => {
                codec::internally_tagged(serializer, "type", "egress_offer_accepted", value)
            }
            Self::EgressEntryExpiring(value) => {
                codec::internally_tagged(serializer, "type", "egress_entry_expiring", value)
            }
            Self::EgressEntryExpired(value) => {
                codec::internally_tagged(serializer, "type", "egress_entry_expired", value)
            }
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
            "s3_gateway_delegated" => Self::S3GatewayDelegated(codec::from_value(value)?),
            "sftp_session" => Self::SftpSession(codec::from_value(value)?),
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
            "matrix_bot_relogin_requested" => {
                Self::MatrixBotReloginRequested(codec::from_value(value)?)
            }
            "volume_backup_workspace_accessed" => {
                Self::VolumeBackupWorkspaceAccessed(codec::from_value(value)?)
            }
            "volume_backup_action" => Self::VolumeBackupAction(codec::from_value(value)?),
            "service_link_created" => Self::ServiceLinkCreated(codec::from_value(value)?),
            "service_link_deleted" => Self::ServiceLinkDeleted(codec::from_value(value)?),
            "network_edge_cut" => Self::NetworkEdgeCut(codec::from_value(value)?),
            "network_edge_restored" => Self::NetworkEdgeRestored(codec::from_value(value)?),
            "volume_lifecycle" => Self::VolumeLifecycle(codec::from_value(value)?),
            "virtual_machine_change" => Self::VirtualMachineChange(codec::from_value(value)?),
            "archive_transfer" => Self::ArchiveTransfer(codec::from_value(value)?),
            "bucket_objects_copy" => Self::BucketObjectsCopy(codec::from_value(value)?),
            "bucket_objects_move" => Self::BucketObjectsMove(codec::from_value(value)?),
            "port_forward" => Self::PortForward(codec::from_value(value)?),
            "platform_uplink_event" => Self::PlatformUplinkEvent(codec::from_value(value)?),
            "service_account_credentials_issued" => {
                Self::ServiceAccountCredentialsIssued(codec::from_value(value)?)
            }
            "kafka_data_plane" => Self::KafkaDataPlane(codec::from_value(value)?),
            "red_team_repository_registered" => {
                Self::RedTeamRepositoryRegistered(codec::from_value(value)?)
            }
            "red_team_run_requested" => Self::RedTeamRunRequested(codec::from_value(value)?),
            "red_team_run_cancelled" => Self::RedTeamRunCancelled(codec::from_value(value)?),
            "red_team_finding_triaged" => Self::RedTeamFindingTriaged(codec::from_value(value)?),
            "red_team_findings_exported" => {
                Self::RedTeamFindingsExported(codec::from_value(value)?)
            }
            "red_team_finding_handed_off" => {
                Self::RedTeamFindingHandedOff(codec::from_value(value)?)
            }
            "red_team_settings_changed" => Self::RedTeamSettingsChanged(codec::from_value(value)?),
            "red_team_schedule_disabled" => {
                Self::RedTeamScheduleDisabled(codec::from_value(value)?)
            }
            "manifests_applied" => Self::ManifestsApplied(codec::from_value(value)?),
            "helm_conversion_repository_registered" => {
                Self::HelmConversionRepositoryRegistered(codec::from_value(value)?)
            }
            "helm_conversion_repository_deleted" => {
                Self::HelmConversionRepositoryDeleted(codec::from_value(value)?)
            }
            "helm_conversion_pull_requests_consent" => {
                Self::HelmConversionPullRequestsConsent(codec::from_value(value)?)
            }
            "helm_conversion_settings_updated" => {
                Self::HelmConversionSettingsUpdated(codec::from_value(value)?)
            }
            "helm_conversion_run_started" => {
                Self::HelmConversionRunStarted(codec::from_value(value)?)
            }
            "helm_conversion_run_cancelled" => {
                Self::HelmConversionRunCancelled(codec::from_value(value)?)
            }
            "helm_conversion_delivery_attempted" => {
                Self::HelmConversionDeliveryAttempted(codec::from_value(value)?)
            }
            "helm_conversion_branch_pushed" => {
                Self::HelmConversionBranchPushed(codec::from_value(value)?)
            }
            "helm_conversion_pull_request_opened" => {
                Self::HelmConversionPullRequestOpened(codec::from_value(value)?)
            }
            "helm_conversion_delivery_failed" => {
                Self::HelmConversionDeliveryFailed(codec::from_value(value)?)
            }
            "bucket_created" => Self::BucketCreated(codec::from_value(value)?),
            "bucket_object_lock_updated" => {
                Self::BucketObjectLockUpdated(codec::from_value(value)?)
            }
            "bucket_lifecycle_updated" => Self::BucketLifecycleUpdated(codec::from_value(value)?),
            "sftp_exposure_changed" => Self::SftpExposureChanged(codec::from_value(value)?),
            "sftp_account_created" => Self::SftpAccountCreated(codec::from_value(value)?),
            "sftp_account_deleted" => Self::SftpAccountDeleted(codec::from_value(value)?),
            "sftp_account_updated" => Self::SftpAccountUpdated(codec::from_value(value)?),
            "sftp_key_added" => Self::SftpKeyAdded(codec::from_value(value)?),
            "sftp_key_revoked" => Self::SftpKeyRevoked(codec::from_value(value)?),
            "managed_postgresql_identity_login_enrolled" => {
                Self::ManagedPostgresqlIdentityLoginEnrolled(codec::from_value(value)?)
            }
            "managed_postgresql_identity_login_unenrolled" => {
                Self::ManagedPostgresqlIdentityLoginUnenrolled(codec::from_value(value)?)
            }
            "managed_postgresql_identity_role_password_cleared" => {
                Self::ManagedPostgresqlIdentityRolePasswordCleared(codec::from_value(value)?)
            }
            "managed_postgresql_temporary_password_issued" => {
                Self::ManagedPostgresqlTemporaryPasswordIssued(codec::from_value(value)?)
            }
            "managed_postgresql_temporary_password_revoked" => {
                Self::ManagedPostgresqlTemporaryPasswordRevoked(codec::from_value(value)?)
            }
            "yggdrasil_process" => Self::YggdrasilProcess(codec::from_value(value)?),
            "virtual_desktop_session" => Self::VirtualDesktopSession(codec::from_value(value)?),
            "virtual_desktop_transport" => Self::VirtualDesktopTransport(codec::from_value(value)?),
            "virtual_desktop_channel_rules" => {
                Self::VirtualDesktopChannelRules(codec::from_value(value)?)
            }
            "virtual_desktop_channel" => Self::VirtualDesktopChannel(codec::from_value(value)?),
            "access_request_created" => Self::AccessRequestCreated(codec::from_value(value)?),
            "access_request_approved" => Self::AccessRequestApproved(codec::from_value(value)?),
            "access_request_approval_invalidated" => {
                Self::AccessRequestApprovalInvalidated(codec::from_value(value)?)
            }
            "access_request_narrowed" => Self::AccessRequestNarrowed(codec::from_value(value)?),
            "access_request_rejected" => Self::AccessRequestRejected(codec::from_value(value)?),
            "access_request_cancelled" => Self::AccessRequestCancelled(codec::from_value(value)?),
            "access_request_replaced" => Self::AccessRequestReplaced(codec::from_value(value)?),
            "access_relinquished" => Self::AccessRelinquished(codec::from_value(value)?),
            "access_request_expired" => Self::AccessRequestExpired(codec::from_value(value)?),
            "access_request_applied" => Self::AccessRequestApplied(codec::from_value(value)?),
            "access_request_apply_failed" => {
                Self::AccessRequestApplyFailed(codec::from_value(value)?)
            }
            "access_request_retried" => Self::AccessRequestRetried(codec::from_value(value)?),
            "access_request_escalated" => Self::AccessRequestEscalated(codec::from_value(value)?),
            "access_request_platform_approved" => {
                Self::AccessRequestPlatformApproved(codec::from_value(value)?)
            }
            "quota_temporary_raise_reverted" => {
                Self::QuotaTemporaryRaiseReverted(codec::from_value(value)?)
            }
            "approval_rule_changed" => Self::ApprovalRuleChanged(codec::from_value(value)?),
            "temporary_grant_expired" => Self::TemporaryGrantExpired(codec::from_value(value)?),
            "direct_access_change_bypassed_rule" => {
                Self::DirectAccessChangeBypassedRule(codec::from_value(value)?)
            }
            "direct_access_changed" => Self::DirectAccessChanged(codec::from_value(value)?),
            "direct_access_change_acknowledged" => {
                Self::DirectAccessChangeAcknowledged(codec::from_value(value)?)
            }
            "service_account_sponsor_changed" => {
                Self::ServiceAccountSponsorChanged(codec::from_value(value)?)
            }
            "service_account_sponsor_lost" => {
                Self::ServiceAccountSponsorLost(codec::from_value(value)?)
            }
            "sponsored_access_removed" => Self::SponsoredAccessRemoved(codec::from_value(value)?),
            "environment_classified" => Self::EnvironmentClassified(codec::from_value(value)?),
            "log_investigation" => Self::LogInvestigation(codec::from_value(value)?),
            "code_session_action" => Self::CodeSessionAction(codec::from_value(value)?),
            "argocd_connection_changed" => Self::ArgocdConnectionChanged(codec::from_value(value)?),
            "argocd_sync_requested" => Self::ArgocdSyncRequested(codec::from_value(value)?),
            "argocd_auto_sync_paused" => Self::ArgocdAutoSyncPaused(codec::from_value(value)?),
            "argocd_auto_sync_resumed" => Self::ArgocdAutoSyncResumed(codec::from_value(value)?),
            "argocd_revision_changed" => Self::ArgocdRevisionChanged(codec::from_value(value)?),
            "argocd_application_deleted" => {
                Self::ArgocdApplicationDeleted(codec::from_value(value)?)
            }
            "mcp_tool_call" => Self::McpToolCall(codec::from_value(value)?),
            "mcp_gateway_call" => Self::McpGatewayCall(codec::from_value(value)?),
            "federation_peer_call" => Self::FederationPeerCall(codec::from_value(value)?),
            "security_rule_changed" => Self::SecurityRuleChanged(codec::from_value(value)?),
            "cve_rule_changed" => Self::CveRuleChanged(codec::from_value(value)?),
            "workload_vulnerabilities_exported" => {
                Self::WorkloadVulnerabilitiesExported(codec::from_value(value)?)
            }
            "mcp_server_changed" => Self::McpServerChanged(codec::from_value(value)?),
            "tags_rewrite" => Self::TagsRewrite(codec::from_value(value)?),
            "egress_list_changed" => Self::EgressListChanged(codec::from_value(value)?),
            "egress_item_reviewed" => Self::EgressItemReviewed(codec::from_value(value)?),
            "egress_organization_list_changed" => {
                Self::EgressOrganizationListChanged(codec::from_value(value)?)
            }
            "egress_environment_list_changed" => {
                Self::EgressEnvironmentListChanged(codec::from_value(value)?)
            }
            "egress_offer_accepted" => Self::EgressOfferAccepted(codec::from_value(value)?),
            "egress_entry_expiring" => Self::EgressEntryExpiring(codec::from_value(value)?),
            "egress_entry_expired" => Self::EgressEntryExpired(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
