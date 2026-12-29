// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * One of the variants below, told apart by {@code type}. A value this version of the SDK does not
 * know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = AuditLogEvent.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(
            value = AuditLogEvent.DataDockOpaEvaluation.class,
            name = "data_dock_opa_evaluation"),
    @JsonSubTypes.Type(value = AuditLogEvent.SecurityDecision.class, name = "security_decision"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ConsoleAuthzDecision.class,
            name = "console_authz_decision"),
    @JsonSubTypes.Type(value = AuditLogEvent.S3GatewayDecision.class, name = "s3_gateway_decision"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.S3GatewaySessionIssued.class,
            name = "s3_gateway_session_issued"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.S3GatewayGateDenied.class,
            name = "s3_gateway_gate_denied"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.S3GatewayAccessSummary.class,
            name = "s3_gateway_access_summary"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.S3GatewayDelegated.class,
            name = "s3_gateway_delegated"),
    @JsonSubTypes.Type(value = AuditLogEvent.SftpSession.class, name = "sftp_session"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.AuthzOrganizationPolicyRevoked.class,
            name = "authz_organization_policy_revoked"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.AuthzBreakGlassUsed.class,
            name = "authz_break_glass_used"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.PlatformAdminAction.class,
            name = "platform_admin_action"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.RuntimeSecurityAlert.class,
            name = "runtime_security_alert"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.TrinoQueryCompleted.class,
            name = "trino_query_completed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.WorkstationAgentRequest.class,
            name = "workstation_agent_request"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.WorkstationTerminalCommand.class,
            name = "workstation_terminal_command"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.WorkstationPreviewSession.class,
            name = "workstation_preview_session"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.WorkstationFileAccess.class,
            name = "workstation_file_access"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ManagedPostgresqlImportCreated.class,
            name = "managed_postgresql_import_created"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.VirtualMachineConsoleSession.class,
            name = "virtual_machine_console_session"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ContainerAppImageSynced.class,
            name = "container_app_image_synced"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ObjectStorageOwnerKeyRevealed.class,
            name = "object_storage_owner_key_revealed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ObjectStorageUsageCollected.class,
            name = "object_storage_usage_collected"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ObjectStorageReplicated.class,
            name = "object_storage_replicated"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ScmCredentialChanged.class,
            name = "scm_credential_changed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.AiAgentMatrixReloginRequested.class,
            name = "ai_agent_matrix_relogin_requested"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.MatrixBotReloginRequested.class,
            name = "matrix_bot_relogin_requested"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.VolumeBackupWorkspaceAccessed.class,
            name = "volume_backup_workspace_accessed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.VolumeBackupAction.class,
            name = "volume_backup_action"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ServiceLinkCreated.class,
            name = "service_link_created"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ServiceLinkDeleted.class,
            name = "service_link_deleted"),
    @JsonSubTypes.Type(value = AuditLogEvent.NetworkEdgeCut.class, name = "network_edge_cut"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.NetworkEdgeRestored.class,
            name = "network_edge_restored"),
    @JsonSubTypes.Type(value = AuditLogEvent.VolumeLifecycle.class, name = "volume_lifecycle"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.VirtualMachineChange.class,
            name = "virtual_machine_change"),
    @JsonSubTypes.Type(value = AuditLogEvent.ArchiveTransfer.class, name = "archive_transfer"),
    @JsonSubTypes.Type(value = AuditLogEvent.BucketObjectsCopy.class, name = "bucket_objects_copy"),
    @JsonSubTypes.Type(value = AuditLogEvent.BucketObjectsMove.class, name = "bucket_objects_move"),
    @JsonSubTypes.Type(value = AuditLogEvent.PortForward.class, name = "port_forward"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.PlatformUplinkEvent.class,
            name = "platform_uplink_event"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ServiceAccountCredentialsIssued.class,
            name = "service_account_credentials_issued"),
    @JsonSubTypes.Type(value = AuditLogEvent.KafkaDataPlane.class, name = "kafka_data_plane"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.RedTeamRepositoryRegistered.class,
            name = "red_team_repository_registered"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.RedTeamRunRequested.class,
            name = "red_team_run_requested"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.RedTeamRunCancelled.class,
            name = "red_team_run_cancelled"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.RedTeamFindingTriaged.class,
            name = "red_team_finding_triaged"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.RedTeamFindingsExported.class,
            name = "red_team_findings_exported"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.RedTeamFindingHandedOff.class,
            name = "red_team_finding_handed_off"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.RedTeamSettingsChanged.class,
            name = "red_team_settings_changed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.RedTeamScheduleDisabled.class,
            name = "red_team_schedule_disabled"),
    @JsonSubTypes.Type(value = AuditLogEvent.ManifestsApplied.class, name = "manifests_applied"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.HelmConversionRepositoryRegistered.class,
            name = "helm_conversion_repository_registered"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.HelmConversionRepositoryDeleted.class,
            name = "helm_conversion_repository_deleted"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.HelmConversionPullRequestsConsent.class,
            name = "helm_conversion_pull_requests_consent"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.HelmConversionSettingsUpdated.class,
            name = "helm_conversion_settings_updated"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.HelmConversionRunStarted.class,
            name = "helm_conversion_run_started"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.HelmConversionRunCancelled.class,
            name = "helm_conversion_run_cancelled"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.HelmConversionDeliveryAttempted.class,
            name = "helm_conversion_delivery_attempted"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.HelmConversionBranchPushed.class,
            name = "helm_conversion_branch_pushed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.HelmConversionPullRequestOpened.class,
            name = "helm_conversion_pull_request_opened"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.HelmConversionDeliveryFailed.class,
            name = "helm_conversion_delivery_failed"),
    @JsonSubTypes.Type(value = AuditLogEvent.BucketCreated.class, name = "bucket_created"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.BucketObjectLockUpdated.class,
            name = "bucket_object_lock_updated"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.BucketLifecycleUpdated.class,
            name = "bucket_lifecycle_updated"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.SftpExposureChanged.class,
            name = "sftp_exposure_changed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.SftpAccountCreated.class,
            name = "sftp_account_created"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.SftpAccountDeleted.class,
            name = "sftp_account_deleted"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.SftpAccountUpdated.class,
            name = "sftp_account_updated"),
    @JsonSubTypes.Type(value = AuditLogEvent.SftpKeyAdded.class, name = "sftp_key_added"),
    @JsonSubTypes.Type(value = AuditLogEvent.SftpKeyRevoked.class, name = "sftp_key_revoked"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ManagedPostgresqlIdentityLoginEnrolled.class,
            name = "managed_postgresql_identity_login_enrolled"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ManagedPostgresqlIdentityLoginUnenrolled.class,
            name = "managed_postgresql_identity_login_unenrolled"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ManagedPostgresqlIdentityRolePasswordCleared.class,
            name = "managed_postgresql_identity_role_password_cleared"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ManagedPostgresqlTemporaryPasswordIssued.class,
            name = "managed_postgresql_temporary_password_issued"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ManagedPostgresqlTemporaryPasswordRevoked.class,
            name = "managed_postgresql_temporary_password_revoked"),
    @JsonSubTypes.Type(value = AuditLogEvent.YggdrasilProcess.class, name = "yggdrasil_process"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.VirtualDesktopSession.class,
            name = "virtual_desktop_session"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.VirtualDesktopTransport.class,
            name = "virtual_desktop_transport"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.VirtualDesktopChannelRules.class,
            name = "virtual_desktop_channel_rules"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.VirtualDesktopChannel.class,
            name = "virtual_desktop_channel"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.AccessRequestCreated.class,
            name = "access_request_created"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.AccessRequestApproved.class,
            name = "access_request_approved"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.AccessRequestApprovalInvalidated.class,
            name = "access_request_approval_invalidated"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.AccessRequestNarrowed.class,
            name = "access_request_narrowed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.AccessRequestRejected.class,
            name = "access_request_rejected"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.AccessRequestCancelled.class,
            name = "access_request_cancelled"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.AccessRequestReplaced.class,
            name = "access_request_replaced"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.AccessRelinquished.class,
            name = "access_relinquished"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.AccessRequestExpired.class,
            name = "access_request_expired"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.AccessRequestApplied.class,
            name = "access_request_applied"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.AccessRequestApplyFailed.class,
            name = "access_request_apply_failed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.AccessRequestRetried.class,
            name = "access_request_retried"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.AccessRequestEscalated.class,
            name = "access_request_escalated"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.AccessRequestPlatformApproved.class,
            name = "access_request_platform_approved"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.QuotaTemporaryRaiseReverted.class,
            name = "quota_temporary_raise_reverted"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ApprovalRuleChanged.class,
            name = "approval_rule_changed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.TemporaryGrantExpired.class,
            name = "temporary_grant_expired"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.DirectAccessChangeBypassedRule.class,
            name = "direct_access_change_bypassed_rule"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.DirectAccessChanged.class,
            name = "direct_access_changed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.DirectAccessChangeAcknowledged.class,
            name = "direct_access_change_acknowledged"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ServiceAccountSponsorChanged.class,
            name = "service_account_sponsor_changed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ServiceAccountSponsorLost.class,
            name = "service_account_sponsor_lost"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.SponsoredAccessRemoved.class,
            name = "sponsored_access_removed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.EnvironmentClassified.class,
            name = "environment_classified"),
    @JsonSubTypes.Type(value = AuditLogEvent.LogInvestigation.class, name = "log_investigation"),
    @JsonSubTypes.Type(value = AuditLogEvent.CodeSessionAction.class, name = "code_session_action"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ArgocdConnectionChanged.class,
            name = "argocd_connection_changed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ArgocdSyncRequested.class,
            name = "argocd_sync_requested"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ArgocdAutoSyncPaused.class,
            name = "argocd_auto_sync_paused"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ArgocdAutoSyncResumed.class,
            name = "argocd_auto_sync_resumed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ArgocdRevisionChanged.class,
            name = "argocd_revision_changed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ArgocdApplicationDeleted.class,
            name = "argocd_application_deleted"),
    @JsonSubTypes.Type(value = AuditLogEvent.McpToolCall.class, name = "mcp_tool_call"),
    @JsonSubTypes.Type(value = AuditLogEvent.McpGatewayCall.class, name = "mcp_gateway_call"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.FederationPeerCall.class,
            name = "federation_peer_call"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.SecurityRuleChanged.class,
            name = "security_rule_changed"),
    @JsonSubTypes.Type(value = AuditLogEvent.CveRuleChanged.class, name = "cve_rule_changed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.WorkloadVulnerabilitiesExported.class,
            name = "workload_vulnerabilities_exported"),
    @JsonSubTypes.Type(value = AuditLogEvent.McpServerChanged.class, name = "mcp_server_changed"),
    @JsonSubTypes.Type(value = AuditLogEvent.TagsRewrite.class, name = "tags_rewrite"),
    @JsonSubTypes.Type(value = AuditLogEvent.EgressListChanged.class, name = "egress_list_changed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.EgressItemReviewed.class,
            name = "egress_item_reviewed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.EgressOrganizationListChanged.class,
            name = "egress_organization_list_changed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.EgressEnvironmentListChanged.class,
            name = "egress_environment_list_changed"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.EgressOfferAccepted.class,
            name = "egress_offer_accepted"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.EgressEntryExpiring.class,
            name = "egress_entry_expiring"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.EgressEntryExpired.class,
            name = "egress_entry_expired")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class AuditLogEvent {

    private AuditLogEvent() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code data_dock_opa_evaluation} variant.
     *
     * @return whether it is
     */
    public final boolean isDataDockOpaEvaluation() {
        return this instanceof DataDockOpaEvaluation;
    }

    /**
     * This value as the {@code data_dock_opa_evaluation} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final DataDockOpaEvaluation asDataDockOpaEvaluation() {
        if (this instanceof DataDockOpaEvaluation) {
            return (DataDockOpaEvaluation) this;
        }
        throw new IllegalStateException("not the data_dock_opa_evaluation variant: " + type());
    }

    /**
     * Whether this is the {@code security_decision} variant.
     *
     * @return whether it is
     */
    public final boolean isSecurityDecision() {
        return this instanceof SecurityDecision;
    }

    /**
     * This value as the {@code security_decision} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SecurityDecision asSecurityDecision() {
        if (this instanceof SecurityDecision) {
            return (SecurityDecision) this;
        }
        throw new IllegalStateException("not the security_decision variant: " + type());
    }

    /**
     * Whether this is the {@code console_authz_decision} variant.
     *
     * @return whether it is
     */
    public final boolean isConsoleAuthzDecision() {
        return this instanceof ConsoleAuthzDecision;
    }

    /**
     * This value as the {@code console_authz_decision} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ConsoleAuthzDecision asConsoleAuthzDecision() {
        if (this instanceof ConsoleAuthzDecision) {
            return (ConsoleAuthzDecision) this;
        }
        throw new IllegalStateException("not the console_authz_decision variant: " + type());
    }

    /**
     * Whether this is the {@code s3_gateway_decision} variant.
     *
     * @return whether it is
     */
    public final boolean isS3GatewayDecision() {
        return this instanceof S3GatewayDecision;
    }

    /**
     * This value as the {@code s3_gateway_decision} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final S3GatewayDecision asS3GatewayDecision() {
        if (this instanceof S3GatewayDecision) {
            return (S3GatewayDecision) this;
        }
        throw new IllegalStateException("not the s3_gateway_decision variant: " + type());
    }

    /**
     * Whether this is the {@code s3_gateway_session_issued} variant.
     *
     * @return whether it is
     */
    public final boolean isS3GatewaySessionIssued() {
        return this instanceof S3GatewaySessionIssued;
    }

    /**
     * This value as the {@code s3_gateway_session_issued} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final S3GatewaySessionIssued asS3GatewaySessionIssued() {
        if (this instanceof S3GatewaySessionIssued) {
            return (S3GatewaySessionIssued) this;
        }
        throw new IllegalStateException("not the s3_gateway_session_issued variant: " + type());
    }

    /**
     * Whether this is the {@code s3_gateway_gate_denied} variant.
     *
     * @return whether it is
     */
    public final boolean isS3GatewayGateDenied() {
        return this instanceof S3GatewayGateDenied;
    }

    /**
     * This value as the {@code s3_gateway_gate_denied} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final S3GatewayGateDenied asS3GatewayGateDenied() {
        if (this instanceof S3GatewayGateDenied) {
            return (S3GatewayGateDenied) this;
        }
        throw new IllegalStateException("not the s3_gateway_gate_denied variant: " + type());
    }

    /**
     * Whether this is the {@code s3_gateway_access_summary} variant.
     *
     * @return whether it is
     */
    public final boolean isS3GatewayAccessSummary() {
        return this instanceof S3GatewayAccessSummary;
    }

    /**
     * This value as the {@code s3_gateway_access_summary} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final S3GatewayAccessSummary asS3GatewayAccessSummary() {
        if (this instanceof S3GatewayAccessSummary) {
            return (S3GatewayAccessSummary) this;
        }
        throw new IllegalStateException("not the s3_gateway_access_summary variant: " + type());
    }

    /**
     * Whether this is the {@code s3_gateway_delegated} variant.
     *
     * @return whether it is
     */
    public final boolean isS3GatewayDelegated() {
        return this instanceof S3GatewayDelegated;
    }

    /**
     * This value as the {@code s3_gateway_delegated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final S3GatewayDelegated asS3GatewayDelegated() {
        if (this instanceof S3GatewayDelegated) {
            return (S3GatewayDelegated) this;
        }
        throw new IllegalStateException("not the s3_gateway_delegated variant: " + type());
    }

    /**
     * Whether this is the {@code sftp_session} variant.
     *
     * @return whether it is
     */
    public final boolean isSftpSession() {
        return this instanceof SftpSession;
    }

    /**
     * This value as the {@code sftp_session} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SftpSession asSftpSession() {
        if (this instanceof SftpSession) {
            return (SftpSession) this;
        }
        throw new IllegalStateException("not the sftp_session variant: " + type());
    }

    /**
     * Whether this is the {@code authz_organization_policy_revoked} variant.
     *
     * @return whether it is
     */
    public final boolean isAuthzOrganizationPolicyRevoked() {
        return this instanceof AuthzOrganizationPolicyRevoked;
    }

    /**
     * This value as the {@code authz_organization_policy_revoked} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AuthzOrganizationPolicyRevoked asAuthzOrganizationPolicyRevoked() {
        if (this instanceof AuthzOrganizationPolicyRevoked) {
            return (AuthzOrganizationPolicyRevoked) this;
        }
        throw new IllegalStateException(
                "not the authz_organization_policy_revoked variant: " + type());
    }

    /**
     * Whether this is the {@code authz_break_glass_used} variant.
     *
     * @return whether it is
     */
    public final boolean isAuthzBreakGlassUsed() {
        return this instanceof AuthzBreakGlassUsed;
    }

    /**
     * This value as the {@code authz_break_glass_used} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AuthzBreakGlassUsed asAuthzBreakGlassUsed() {
        if (this instanceof AuthzBreakGlassUsed) {
            return (AuthzBreakGlassUsed) this;
        }
        throw new IllegalStateException("not the authz_break_glass_used variant: " + type());
    }

    /**
     * Whether this is the {@code platform_admin_action} variant.
     *
     * @return whether it is
     */
    public final boolean isPlatformAdminAction() {
        return this instanceof PlatformAdminAction;
    }

    /**
     * This value as the {@code platform_admin_action} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final PlatformAdminAction asPlatformAdminAction() {
        if (this instanceof PlatformAdminAction) {
            return (PlatformAdminAction) this;
        }
        throw new IllegalStateException("not the platform_admin_action variant: " + type());
    }

    /**
     * Whether this is the {@code runtime_security_alert} variant.
     *
     * @return whether it is
     */
    public final boolean isRuntimeSecurityAlert() {
        return this instanceof RuntimeSecurityAlert;
    }

    /**
     * This value as the {@code runtime_security_alert} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final RuntimeSecurityAlert asRuntimeSecurityAlert() {
        if (this instanceof RuntimeSecurityAlert) {
            return (RuntimeSecurityAlert) this;
        }
        throw new IllegalStateException("not the runtime_security_alert variant: " + type());
    }

    /**
     * Whether this is the {@code trino_query_completed} variant.
     *
     * @return whether it is
     */
    public final boolean isTrinoQueryCompleted() {
        return this instanceof TrinoQueryCompleted;
    }

    /**
     * This value as the {@code trino_query_completed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final TrinoQueryCompleted asTrinoQueryCompleted() {
        if (this instanceof TrinoQueryCompleted) {
            return (TrinoQueryCompleted) this;
        }
        throw new IllegalStateException("not the trino_query_completed variant: " + type());
    }

    /**
     * Whether this is the {@code workstation_agent_request} variant.
     *
     * @return whether it is
     */
    public final boolean isWorkstationAgentRequest() {
        return this instanceof WorkstationAgentRequest;
    }

    /**
     * This value as the {@code workstation_agent_request} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final WorkstationAgentRequest asWorkstationAgentRequest() {
        if (this instanceof WorkstationAgentRequest) {
            return (WorkstationAgentRequest) this;
        }
        throw new IllegalStateException("not the workstation_agent_request variant: " + type());
    }

    /**
     * Whether this is the {@code workstation_terminal_command} variant.
     *
     * @return whether it is
     */
    public final boolean isWorkstationTerminalCommand() {
        return this instanceof WorkstationTerminalCommand;
    }

    /**
     * This value as the {@code workstation_terminal_command} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final WorkstationTerminalCommand asWorkstationTerminalCommand() {
        if (this instanceof WorkstationTerminalCommand) {
            return (WorkstationTerminalCommand) this;
        }
        throw new IllegalStateException("not the workstation_terminal_command variant: " + type());
    }

    /**
     * Whether this is the {@code workstation_preview_session} variant.
     *
     * @return whether it is
     */
    public final boolean isWorkstationPreviewSession() {
        return this instanceof WorkstationPreviewSession;
    }

    /**
     * This value as the {@code workstation_preview_session} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final WorkstationPreviewSession asWorkstationPreviewSession() {
        if (this instanceof WorkstationPreviewSession) {
            return (WorkstationPreviewSession) this;
        }
        throw new IllegalStateException("not the workstation_preview_session variant: " + type());
    }

    /**
     * Whether this is the {@code workstation_file_access} variant.
     *
     * @return whether it is
     */
    public final boolean isWorkstationFileAccess() {
        return this instanceof WorkstationFileAccess;
    }

    /**
     * This value as the {@code workstation_file_access} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final WorkstationFileAccess asWorkstationFileAccess() {
        if (this instanceof WorkstationFileAccess) {
            return (WorkstationFileAccess) this;
        }
        throw new IllegalStateException("not the workstation_file_access variant: " + type());
    }

    /**
     * Whether this is the {@code managed_postgresql_import_created} variant.
     *
     * @return whether it is
     */
    public final boolean isManagedPostgresqlImportCreated() {
        return this instanceof ManagedPostgresqlImportCreated;
    }

    /**
     * This value as the {@code managed_postgresql_import_created} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ManagedPostgresqlImportCreated asManagedPostgresqlImportCreated() {
        if (this instanceof ManagedPostgresqlImportCreated) {
            return (ManagedPostgresqlImportCreated) this;
        }
        throw new IllegalStateException(
                "not the managed_postgresql_import_created variant: " + type());
    }

    /**
     * Whether this is the {@code virtual_machine_console_session} variant.
     *
     * @return whether it is
     */
    public final boolean isVirtualMachineConsoleSession() {
        return this instanceof VirtualMachineConsoleSession;
    }

    /**
     * This value as the {@code virtual_machine_console_session} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final VirtualMachineConsoleSession asVirtualMachineConsoleSession() {
        if (this instanceof VirtualMachineConsoleSession) {
            return (VirtualMachineConsoleSession) this;
        }
        throw new IllegalStateException(
                "not the virtual_machine_console_session variant: " + type());
    }

    /**
     * Whether this is the {@code container_app_image_synced} variant.
     *
     * @return whether it is
     */
    public final boolean isContainerAppImageSynced() {
        return this instanceof ContainerAppImageSynced;
    }

    /**
     * This value as the {@code container_app_image_synced} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ContainerAppImageSynced asContainerAppImageSynced() {
        if (this instanceof ContainerAppImageSynced) {
            return (ContainerAppImageSynced) this;
        }
        throw new IllegalStateException("not the container_app_image_synced variant: " + type());
    }

    /**
     * Whether this is the {@code object_storage_owner_key_revealed} variant.
     *
     * @return whether it is
     */
    public final boolean isObjectStorageOwnerKeyRevealed() {
        return this instanceof ObjectStorageOwnerKeyRevealed;
    }

    /**
     * This value as the {@code object_storage_owner_key_revealed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ObjectStorageOwnerKeyRevealed asObjectStorageOwnerKeyRevealed() {
        if (this instanceof ObjectStorageOwnerKeyRevealed) {
            return (ObjectStorageOwnerKeyRevealed) this;
        }
        throw new IllegalStateException(
                "not the object_storage_owner_key_revealed variant: " + type());
    }

    /**
     * Whether this is the {@code object_storage_usage_collected} variant.
     *
     * @return whether it is
     */
    public final boolean isObjectStorageUsageCollected() {
        return this instanceof ObjectStorageUsageCollected;
    }

    /**
     * This value as the {@code object_storage_usage_collected} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ObjectStorageUsageCollected asObjectStorageUsageCollected() {
        if (this instanceof ObjectStorageUsageCollected) {
            return (ObjectStorageUsageCollected) this;
        }
        throw new IllegalStateException(
                "not the object_storage_usage_collected variant: " + type());
    }

    /**
     * Whether this is the {@code object_storage_replicated} variant.
     *
     * @return whether it is
     */
    public final boolean isObjectStorageReplicated() {
        return this instanceof ObjectStorageReplicated;
    }

    /**
     * This value as the {@code object_storage_replicated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ObjectStorageReplicated asObjectStorageReplicated() {
        if (this instanceof ObjectStorageReplicated) {
            return (ObjectStorageReplicated) this;
        }
        throw new IllegalStateException("not the object_storage_replicated variant: " + type());
    }

    /**
     * Whether this is the {@code scm_credential_changed} variant.
     *
     * @return whether it is
     */
    public final boolean isScmCredentialChanged() {
        return this instanceof ScmCredentialChanged;
    }

    /**
     * This value as the {@code scm_credential_changed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ScmCredentialChanged asScmCredentialChanged() {
        if (this instanceof ScmCredentialChanged) {
            return (ScmCredentialChanged) this;
        }
        throw new IllegalStateException("not the scm_credential_changed variant: " + type());
    }

    /**
     * Whether this is the {@code ai_agent_matrix_relogin_requested} variant.
     *
     * @return whether it is
     */
    public final boolean isAiAgentMatrixReloginRequested() {
        return this instanceof AiAgentMatrixReloginRequested;
    }

    /**
     * This value as the {@code ai_agent_matrix_relogin_requested} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AiAgentMatrixReloginRequested asAiAgentMatrixReloginRequested() {
        if (this instanceof AiAgentMatrixReloginRequested) {
            return (AiAgentMatrixReloginRequested) this;
        }
        throw new IllegalStateException(
                "not the ai_agent_matrix_relogin_requested variant: " + type());
    }

    /**
     * Whether this is the {@code matrix_bot_relogin_requested} variant.
     *
     * @return whether it is
     */
    public final boolean isMatrixBotReloginRequested() {
        return this instanceof MatrixBotReloginRequested;
    }

    /**
     * This value as the {@code matrix_bot_relogin_requested} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final MatrixBotReloginRequested asMatrixBotReloginRequested() {
        if (this instanceof MatrixBotReloginRequested) {
            return (MatrixBotReloginRequested) this;
        }
        throw new IllegalStateException("not the matrix_bot_relogin_requested variant: " + type());
    }

    /**
     * Whether this is the {@code volume_backup_workspace_accessed} variant.
     *
     * @return whether it is
     */
    public final boolean isVolumeBackupWorkspaceAccessed() {
        return this instanceof VolumeBackupWorkspaceAccessed;
    }

    /**
     * This value as the {@code volume_backup_workspace_accessed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final VolumeBackupWorkspaceAccessed asVolumeBackupWorkspaceAccessed() {
        if (this instanceof VolumeBackupWorkspaceAccessed) {
            return (VolumeBackupWorkspaceAccessed) this;
        }
        throw new IllegalStateException(
                "not the volume_backup_workspace_accessed variant: " + type());
    }

    /**
     * Whether this is the {@code volume_backup_action} variant.
     *
     * @return whether it is
     */
    public final boolean isVolumeBackupAction() {
        return this instanceof VolumeBackupAction;
    }

    /**
     * This value as the {@code volume_backup_action} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final VolumeBackupAction asVolumeBackupAction() {
        if (this instanceof VolumeBackupAction) {
            return (VolumeBackupAction) this;
        }
        throw new IllegalStateException("not the volume_backup_action variant: " + type());
    }

    /**
     * Whether this is the {@code service_link_created} variant.
     *
     * @return whether it is
     */
    public final boolean isServiceLinkCreated() {
        return this instanceof ServiceLinkCreated;
    }

    /**
     * This value as the {@code service_link_created} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ServiceLinkCreated asServiceLinkCreated() {
        if (this instanceof ServiceLinkCreated) {
            return (ServiceLinkCreated) this;
        }
        throw new IllegalStateException("not the service_link_created variant: " + type());
    }

    /**
     * Whether this is the {@code service_link_deleted} variant.
     *
     * @return whether it is
     */
    public final boolean isServiceLinkDeleted() {
        return this instanceof ServiceLinkDeleted;
    }

    /**
     * This value as the {@code service_link_deleted} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ServiceLinkDeleted asServiceLinkDeleted() {
        if (this instanceof ServiceLinkDeleted) {
            return (ServiceLinkDeleted) this;
        }
        throw new IllegalStateException("not the service_link_deleted variant: " + type());
    }

    /**
     * Whether this is the {@code network_edge_cut} variant.
     *
     * @return whether it is
     */
    public final boolean isNetworkEdgeCut() {
        return this instanceof NetworkEdgeCut;
    }

    /**
     * This value as the {@code network_edge_cut} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final NetworkEdgeCut asNetworkEdgeCut() {
        if (this instanceof NetworkEdgeCut) {
            return (NetworkEdgeCut) this;
        }
        throw new IllegalStateException("not the network_edge_cut variant: " + type());
    }

    /**
     * Whether this is the {@code network_edge_restored} variant.
     *
     * @return whether it is
     */
    public final boolean isNetworkEdgeRestored() {
        return this instanceof NetworkEdgeRestored;
    }

    /**
     * This value as the {@code network_edge_restored} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final NetworkEdgeRestored asNetworkEdgeRestored() {
        if (this instanceof NetworkEdgeRestored) {
            return (NetworkEdgeRestored) this;
        }
        throw new IllegalStateException("not the network_edge_restored variant: " + type());
    }

    /**
     * Whether this is the {@code volume_lifecycle} variant.
     *
     * @return whether it is
     */
    public final boolean isVolumeLifecycle() {
        return this instanceof VolumeLifecycle;
    }

    /**
     * This value as the {@code volume_lifecycle} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final VolumeLifecycle asVolumeLifecycle() {
        if (this instanceof VolumeLifecycle) {
            return (VolumeLifecycle) this;
        }
        throw new IllegalStateException("not the volume_lifecycle variant: " + type());
    }

    /**
     * Whether this is the {@code virtual_machine_change} variant.
     *
     * @return whether it is
     */
    public final boolean isVirtualMachineChange() {
        return this instanceof VirtualMachineChange;
    }

    /**
     * This value as the {@code virtual_machine_change} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final VirtualMachineChange asVirtualMachineChange() {
        if (this instanceof VirtualMachineChange) {
            return (VirtualMachineChange) this;
        }
        throw new IllegalStateException("not the virtual_machine_change variant: " + type());
    }

    /**
     * Whether this is the {@code archive_transfer} variant.
     *
     * @return whether it is
     */
    public final boolean isArchiveTransfer() {
        return this instanceof ArchiveTransfer;
    }

    /**
     * This value as the {@code archive_transfer} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ArchiveTransfer asArchiveTransfer() {
        if (this instanceof ArchiveTransfer) {
            return (ArchiveTransfer) this;
        }
        throw new IllegalStateException("not the archive_transfer variant: " + type());
    }

    /**
     * Whether this is the {@code bucket_objects_copy} variant.
     *
     * @return whether it is
     */
    public final boolean isBucketObjectsCopy() {
        return this instanceof BucketObjectsCopy;
    }

    /**
     * This value as the {@code bucket_objects_copy} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final BucketObjectsCopy asBucketObjectsCopy() {
        if (this instanceof BucketObjectsCopy) {
            return (BucketObjectsCopy) this;
        }
        throw new IllegalStateException("not the bucket_objects_copy variant: " + type());
    }

    /**
     * Whether this is the {@code bucket_objects_move} variant.
     *
     * @return whether it is
     */
    public final boolean isBucketObjectsMove() {
        return this instanceof BucketObjectsMove;
    }

    /**
     * This value as the {@code bucket_objects_move} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final BucketObjectsMove asBucketObjectsMove() {
        if (this instanceof BucketObjectsMove) {
            return (BucketObjectsMove) this;
        }
        throw new IllegalStateException("not the bucket_objects_move variant: " + type());
    }

    /**
     * Whether this is the {@code port_forward} variant.
     *
     * @return whether it is
     */
    public final boolean isPortForward() {
        return this instanceof PortForward;
    }

    /**
     * This value as the {@code port_forward} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final PortForward asPortForward() {
        if (this instanceof PortForward) {
            return (PortForward) this;
        }
        throw new IllegalStateException("not the port_forward variant: " + type());
    }

    /**
     * Whether this is the {@code platform_uplink_event} variant.
     *
     * @return whether it is
     */
    public final boolean isPlatformUplinkEvent() {
        return this instanceof PlatformUplinkEvent;
    }

    /**
     * This value as the {@code platform_uplink_event} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final PlatformUplinkEvent asPlatformUplinkEvent() {
        if (this instanceof PlatformUplinkEvent) {
            return (PlatformUplinkEvent) this;
        }
        throw new IllegalStateException("not the platform_uplink_event variant: " + type());
    }

    /**
     * Whether this is the {@code service_account_credentials_issued} variant.
     *
     * @return whether it is
     */
    public final boolean isServiceAccountCredentialsIssued() {
        return this instanceof ServiceAccountCredentialsIssued;
    }

    /**
     * This value as the {@code service_account_credentials_issued} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ServiceAccountCredentialsIssued asServiceAccountCredentialsIssued() {
        if (this instanceof ServiceAccountCredentialsIssued) {
            return (ServiceAccountCredentialsIssued) this;
        }
        throw new IllegalStateException(
                "not the service_account_credentials_issued variant: " + type());
    }

    /**
     * Whether this is the {@code kafka_data_plane} variant.
     *
     * @return whether it is
     */
    public final boolean isKafkaDataPlane() {
        return this instanceof KafkaDataPlane;
    }

    /**
     * This value as the {@code kafka_data_plane} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final KafkaDataPlane asKafkaDataPlane() {
        if (this instanceof KafkaDataPlane) {
            return (KafkaDataPlane) this;
        }
        throw new IllegalStateException("not the kafka_data_plane variant: " + type());
    }

    /**
     * Whether this is the {@code red_team_repository_registered} variant.
     *
     * @return whether it is
     */
    public final boolean isRedTeamRepositoryRegistered() {
        return this instanceof RedTeamRepositoryRegistered;
    }

    /**
     * This value as the {@code red_team_repository_registered} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final RedTeamRepositoryRegistered asRedTeamRepositoryRegistered() {
        if (this instanceof RedTeamRepositoryRegistered) {
            return (RedTeamRepositoryRegistered) this;
        }
        throw new IllegalStateException(
                "not the red_team_repository_registered variant: " + type());
    }

    /**
     * Whether this is the {@code red_team_run_requested} variant.
     *
     * @return whether it is
     */
    public final boolean isRedTeamRunRequested() {
        return this instanceof RedTeamRunRequested;
    }

    /**
     * This value as the {@code red_team_run_requested} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final RedTeamRunRequested asRedTeamRunRequested() {
        if (this instanceof RedTeamRunRequested) {
            return (RedTeamRunRequested) this;
        }
        throw new IllegalStateException("not the red_team_run_requested variant: " + type());
    }

    /**
     * Whether this is the {@code red_team_run_cancelled} variant.
     *
     * @return whether it is
     */
    public final boolean isRedTeamRunCancelled() {
        return this instanceof RedTeamRunCancelled;
    }

    /**
     * This value as the {@code red_team_run_cancelled} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final RedTeamRunCancelled asRedTeamRunCancelled() {
        if (this instanceof RedTeamRunCancelled) {
            return (RedTeamRunCancelled) this;
        }
        throw new IllegalStateException("not the red_team_run_cancelled variant: " + type());
    }

    /**
     * Whether this is the {@code red_team_finding_triaged} variant.
     *
     * @return whether it is
     */
    public final boolean isRedTeamFindingTriaged() {
        return this instanceof RedTeamFindingTriaged;
    }

    /**
     * This value as the {@code red_team_finding_triaged} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final RedTeamFindingTriaged asRedTeamFindingTriaged() {
        if (this instanceof RedTeamFindingTriaged) {
            return (RedTeamFindingTriaged) this;
        }
        throw new IllegalStateException("not the red_team_finding_triaged variant: " + type());
    }

    /**
     * Whether this is the {@code red_team_findings_exported} variant.
     *
     * @return whether it is
     */
    public final boolean isRedTeamFindingsExported() {
        return this instanceof RedTeamFindingsExported;
    }

    /**
     * This value as the {@code red_team_findings_exported} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final RedTeamFindingsExported asRedTeamFindingsExported() {
        if (this instanceof RedTeamFindingsExported) {
            return (RedTeamFindingsExported) this;
        }
        throw new IllegalStateException("not the red_team_findings_exported variant: " + type());
    }

    /**
     * Whether this is the {@code red_team_finding_handed_off} variant.
     *
     * @return whether it is
     */
    public final boolean isRedTeamFindingHandedOff() {
        return this instanceof RedTeamFindingHandedOff;
    }

    /**
     * This value as the {@code red_team_finding_handed_off} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final RedTeamFindingHandedOff asRedTeamFindingHandedOff() {
        if (this instanceof RedTeamFindingHandedOff) {
            return (RedTeamFindingHandedOff) this;
        }
        throw new IllegalStateException("not the red_team_finding_handed_off variant: " + type());
    }

    /**
     * Whether this is the {@code red_team_settings_changed} variant.
     *
     * @return whether it is
     */
    public final boolean isRedTeamSettingsChanged() {
        return this instanceof RedTeamSettingsChanged;
    }

    /**
     * This value as the {@code red_team_settings_changed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final RedTeamSettingsChanged asRedTeamSettingsChanged() {
        if (this instanceof RedTeamSettingsChanged) {
            return (RedTeamSettingsChanged) this;
        }
        throw new IllegalStateException("not the red_team_settings_changed variant: " + type());
    }

    /**
     * Whether this is the {@code red_team_schedule_disabled} variant.
     *
     * @return whether it is
     */
    public final boolean isRedTeamScheduleDisabled() {
        return this instanceof RedTeamScheduleDisabled;
    }

    /**
     * This value as the {@code red_team_schedule_disabled} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final RedTeamScheduleDisabled asRedTeamScheduleDisabled() {
        if (this instanceof RedTeamScheduleDisabled) {
            return (RedTeamScheduleDisabled) this;
        }
        throw new IllegalStateException("not the red_team_schedule_disabled variant: " + type());
    }

    /**
     * Whether this is the {@code manifests_applied} variant.
     *
     * @return whether it is
     */
    public final boolean isManifestsApplied() {
        return this instanceof ManifestsApplied;
    }

    /**
     * This value as the {@code manifests_applied} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ManifestsApplied asManifestsApplied() {
        if (this instanceof ManifestsApplied) {
            return (ManifestsApplied) this;
        }
        throw new IllegalStateException("not the manifests_applied variant: " + type());
    }

    /**
     * Whether this is the {@code helm_conversion_repository_registered} variant.
     *
     * @return whether it is
     */
    public final boolean isHelmConversionRepositoryRegistered() {
        return this instanceof HelmConversionRepositoryRegistered;
    }

    /**
     * This value as the {@code helm_conversion_repository_registered} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final HelmConversionRepositoryRegistered asHelmConversionRepositoryRegistered() {
        if (this instanceof HelmConversionRepositoryRegistered) {
            return (HelmConversionRepositoryRegistered) this;
        }
        throw new IllegalStateException(
                "not the helm_conversion_repository_registered variant: " + type());
    }

    /**
     * Whether this is the {@code helm_conversion_repository_deleted} variant.
     *
     * @return whether it is
     */
    public final boolean isHelmConversionRepositoryDeleted() {
        return this instanceof HelmConversionRepositoryDeleted;
    }

    /**
     * This value as the {@code helm_conversion_repository_deleted} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final HelmConversionRepositoryDeleted asHelmConversionRepositoryDeleted() {
        if (this instanceof HelmConversionRepositoryDeleted) {
            return (HelmConversionRepositoryDeleted) this;
        }
        throw new IllegalStateException(
                "not the helm_conversion_repository_deleted variant: " + type());
    }

    /**
     * Whether this is the {@code helm_conversion_pull_requests_consent} variant.
     *
     * @return whether it is
     */
    public final boolean isHelmConversionPullRequestsConsent() {
        return this instanceof HelmConversionPullRequestsConsent;
    }

    /**
     * This value as the {@code helm_conversion_pull_requests_consent} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final HelmConversionPullRequestsConsent asHelmConversionPullRequestsConsent() {
        if (this instanceof HelmConversionPullRequestsConsent) {
            return (HelmConversionPullRequestsConsent) this;
        }
        throw new IllegalStateException(
                "not the helm_conversion_pull_requests_consent variant: " + type());
    }

    /**
     * Whether this is the {@code helm_conversion_settings_updated} variant.
     *
     * @return whether it is
     */
    public final boolean isHelmConversionSettingsUpdated() {
        return this instanceof HelmConversionSettingsUpdated;
    }

    /**
     * This value as the {@code helm_conversion_settings_updated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final HelmConversionSettingsUpdated asHelmConversionSettingsUpdated() {
        if (this instanceof HelmConversionSettingsUpdated) {
            return (HelmConversionSettingsUpdated) this;
        }
        throw new IllegalStateException(
                "not the helm_conversion_settings_updated variant: " + type());
    }

    /**
     * Whether this is the {@code helm_conversion_run_started} variant.
     *
     * @return whether it is
     */
    public final boolean isHelmConversionRunStarted() {
        return this instanceof HelmConversionRunStarted;
    }

    /**
     * This value as the {@code helm_conversion_run_started} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final HelmConversionRunStarted asHelmConversionRunStarted() {
        if (this instanceof HelmConversionRunStarted) {
            return (HelmConversionRunStarted) this;
        }
        throw new IllegalStateException("not the helm_conversion_run_started variant: " + type());
    }

    /**
     * Whether this is the {@code helm_conversion_run_cancelled} variant.
     *
     * @return whether it is
     */
    public final boolean isHelmConversionRunCancelled() {
        return this instanceof HelmConversionRunCancelled;
    }

    /**
     * This value as the {@code helm_conversion_run_cancelled} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final HelmConversionRunCancelled asHelmConversionRunCancelled() {
        if (this instanceof HelmConversionRunCancelled) {
            return (HelmConversionRunCancelled) this;
        }
        throw new IllegalStateException("not the helm_conversion_run_cancelled variant: " + type());
    }

    /**
     * Whether this is the {@code helm_conversion_delivery_attempted} variant.
     *
     * @return whether it is
     */
    public final boolean isHelmConversionDeliveryAttempted() {
        return this instanceof HelmConversionDeliveryAttempted;
    }

    /**
     * This value as the {@code helm_conversion_delivery_attempted} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final HelmConversionDeliveryAttempted asHelmConversionDeliveryAttempted() {
        if (this instanceof HelmConversionDeliveryAttempted) {
            return (HelmConversionDeliveryAttempted) this;
        }
        throw new IllegalStateException(
                "not the helm_conversion_delivery_attempted variant: " + type());
    }

    /**
     * Whether this is the {@code helm_conversion_branch_pushed} variant.
     *
     * @return whether it is
     */
    public final boolean isHelmConversionBranchPushed() {
        return this instanceof HelmConversionBranchPushed;
    }

    /**
     * This value as the {@code helm_conversion_branch_pushed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final HelmConversionBranchPushed asHelmConversionBranchPushed() {
        if (this instanceof HelmConversionBranchPushed) {
            return (HelmConversionBranchPushed) this;
        }
        throw new IllegalStateException("not the helm_conversion_branch_pushed variant: " + type());
    }

    /**
     * Whether this is the {@code helm_conversion_pull_request_opened} variant.
     *
     * @return whether it is
     */
    public final boolean isHelmConversionPullRequestOpened() {
        return this instanceof HelmConversionPullRequestOpened;
    }

    /**
     * This value as the {@code helm_conversion_pull_request_opened} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final HelmConversionPullRequestOpened asHelmConversionPullRequestOpened() {
        if (this instanceof HelmConversionPullRequestOpened) {
            return (HelmConversionPullRequestOpened) this;
        }
        throw new IllegalStateException(
                "not the helm_conversion_pull_request_opened variant: " + type());
    }

    /**
     * Whether this is the {@code helm_conversion_delivery_failed} variant.
     *
     * @return whether it is
     */
    public final boolean isHelmConversionDeliveryFailed() {
        return this instanceof HelmConversionDeliveryFailed;
    }

    /**
     * This value as the {@code helm_conversion_delivery_failed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final HelmConversionDeliveryFailed asHelmConversionDeliveryFailed() {
        if (this instanceof HelmConversionDeliveryFailed) {
            return (HelmConversionDeliveryFailed) this;
        }
        throw new IllegalStateException(
                "not the helm_conversion_delivery_failed variant: " + type());
    }

    /**
     * Whether this is the {@code bucket_created} variant.
     *
     * @return whether it is
     */
    public final boolean isBucketCreated() {
        return this instanceof BucketCreated;
    }

    /**
     * This value as the {@code bucket_created} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final BucketCreated asBucketCreated() {
        if (this instanceof BucketCreated) {
            return (BucketCreated) this;
        }
        throw new IllegalStateException("not the bucket_created variant: " + type());
    }

    /**
     * Whether this is the {@code bucket_object_lock_updated} variant.
     *
     * @return whether it is
     */
    public final boolean isBucketObjectLockUpdated() {
        return this instanceof BucketObjectLockUpdated;
    }

    /**
     * This value as the {@code bucket_object_lock_updated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final BucketObjectLockUpdated asBucketObjectLockUpdated() {
        if (this instanceof BucketObjectLockUpdated) {
            return (BucketObjectLockUpdated) this;
        }
        throw new IllegalStateException("not the bucket_object_lock_updated variant: " + type());
    }

    /**
     * Whether this is the {@code bucket_lifecycle_updated} variant.
     *
     * @return whether it is
     */
    public final boolean isBucketLifecycleUpdated() {
        return this instanceof BucketLifecycleUpdated;
    }

    /**
     * This value as the {@code bucket_lifecycle_updated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final BucketLifecycleUpdated asBucketLifecycleUpdated() {
        if (this instanceof BucketLifecycleUpdated) {
            return (BucketLifecycleUpdated) this;
        }
        throw new IllegalStateException("not the bucket_lifecycle_updated variant: " + type());
    }

    /**
     * Whether this is the {@code sftp_exposure_changed} variant.
     *
     * @return whether it is
     */
    public final boolean isSftpExposureChanged() {
        return this instanceof SftpExposureChanged;
    }

    /**
     * This value as the {@code sftp_exposure_changed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SftpExposureChanged asSftpExposureChanged() {
        if (this instanceof SftpExposureChanged) {
            return (SftpExposureChanged) this;
        }
        throw new IllegalStateException("not the sftp_exposure_changed variant: " + type());
    }

    /**
     * Whether this is the {@code sftp_account_created} variant.
     *
     * @return whether it is
     */
    public final boolean isSftpAccountCreated() {
        return this instanceof SftpAccountCreated;
    }

    /**
     * This value as the {@code sftp_account_created} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SftpAccountCreated asSftpAccountCreated() {
        if (this instanceof SftpAccountCreated) {
            return (SftpAccountCreated) this;
        }
        throw new IllegalStateException("not the sftp_account_created variant: " + type());
    }

    /**
     * Whether this is the {@code sftp_account_deleted} variant.
     *
     * @return whether it is
     */
    public final boolean isSftpAccountDeleted() {
        return this instanceof SftpAccountDeleted;
    }

    /**
     * This value as the {@code sftp_account_deleted} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SftpAccountDeleted asSftpAccountDeleted() {
        if (this instanceof SftpAccountDeleted) {
            return (SftpAccountDeleted) this;
        }
        throw new IllegalStateException("not the sftp_account_deleted variant: " + type());
    }

    /**
     * Whether this is the {@code sftp_account_updated} variant.
     *
     * @return whether it is
     */
    public final boolean isSftpAccountUpdated() {
        return this instanceof SftpAccountUpdated;
    }

    /**
     * This value as the {@code sftp_account_updated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SftpAccountUpdated asSftpAccountUpdated() {
        if (this instanceof SftpAccountUpdated) {
            return (SftpAccountUpdated) this;
        }
        throw new IllegalStateException("not the sftp_account_updated variant: " + type());
    }

    /**
     * Whether this is the {@code sftp_key_added} variant.
     *
     * @return whether it is
     */
    public final boolean isSftpKeyAdded() {
        return this instanceof SftpKeyAdded;
    }

    /**
     * This value as the {@code sftp_key_added} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SftpKeyAdded asSftpKeyAdded() {
        if (this instanceof SftpKeyAdded) {
            return (SftpKeyAdded) this;
        }
        throw new IllegalStateException("not the sftp_key_added variant: " + type());
    }

    /**
     * Whether this is the {@code sftp_key_revoked} variant.
     *
     * @return whether it is
     */
    public final boolean isSftpKeyRevoked() {
        return this instanceof SftpKeyRevoked;
    }

    /**
     * This value as the {@code sftp_key_revoked} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SftpKeyRevoked asSftpKeyRevoked() {
        if (this instanceof SftpKeyRevoked) {
            return (SftpKeyRevoked) this;
        }
        throw new IllegalStateException("not the sftp_key_revoked variant: " + type());
    }

    /**
     * Whether this is the {@code managed_postgresql_identity_login_enrolled} variant.
     *
     * @return whether it is
     */
    public final boolean isManagedPostgresqlIdentityLoginEnrolled() {
        return this instanceof ManagedPostgresqlIdentityLoginEnrolled;
    }

    /**
     * This value as the {@code managed_postgresql_identity_login_enrolled} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ManagedPostgresqlIdentityLoginEnrolled asManagedPostgresqlIdentityLoginEnrolled() {
        if (this instanceof ManagedPostgresqlIdentityLoginEnrolled) {
            return (ManagedPostgresqlIdentityLoginEnrolled) this;
        }
        throw new IllegalStateException(
                "not the managed_postgresql_identity_login_enrolled variant: " + type());
    }

    /**
     * Whether this is the {@code managed_postgresql_identity_login_unenrolled} variant.
     *
     * @return whether it is
     */
    public final boolean isManagedPostgresqlIdentityLoginUnenrolled() {
        return this instanceof ManagedPostgresqlIdentityLoginUnenrolled;
    }

    /**
     * This value as the {@code managed_postgresql_identity_login_unenrolled} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ManagedPostgresqlIdentityLoginUnenrolled
            asManagedPostgresqlIdentityLoginUnenrolled() {
        if (this instanceof ManagedPostgresqlIdentityLoginUnenrolled) {
            return (ManagedPostgresqlIdentityLoginUnenrolled) this;
        }
        throw new IllegalStateException(
                "not the managed_postgresql_identity_login_unenrolled variant: " + type());
    }

    /**
     * Whether this is the {@code managed_postgresql_identity_role_password_cleared} variant.
     *
     * @return whether it is
     */
    public final boolean isManagedPostgresqlIdentityRolePasswordCleared() {
        return this instanceof ManagedPostgresqlIdentityRolePasswordCleared;
    }

    /**
     * This value as the {@code managed_postgresql_identity_role_password_cleared} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ManagedPostgresqlIdentityRolePasswordCleared
            asManagedPostgresqlIdentityRolePasswordCleared() {
        if (this instanceof ManagedPostgresqlIdentityRolePasswordCleared) {
            return (ManagedPostgresqlIdentityRolePasswordCleared) this;
        }
        throw new IllegalStateException(
                "not the managed_postgresql_identity_role_password_cleared variant: " + type());
    }

    /**
     * Whether this is the {@code managed_postgresql_temporary_password_issued} variant.
     *
     * @return whether it is
     */
    public final boolean isManagedPostgresqlTemporaryPasswordIssued() {
        return this instanceof ManagedPostgresqlTemporaryPasswordIssued;
    }

    /**
     * This value as the {@code managed_postgresql_temporary_password_issued} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ManagedPostgresqlTemporaryPasswordIssued
            asManagedPostgresqlTemporaryPasswordIssued() {
        if (this instanceof ManagedPostgresqlTemporaryPasswordIssued) {
            return (ManagedPostgresqlTemporaryPasswordIssued) this;
        }
        throw new IllegalStateException(
                "not the managed_postgresql_temporary_password_issued variant: " + type());
    }

    /**
     * Whether this is the {@code managed_postgresql_temporary_password_revoked} variant.
     *
     * @return whether it is
     */
    public final boolean isManagedPostgresqlTemporaryPasswordRevoked() {
        return this instanceof ManagedPostgresqlTemporaryPasswordRevoked;
    }

    /**
     * This value as the {@code managed_postgresql_temporary_password_revoked} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ManagedPostgresqlTemporaryPasswordRevoked
            asManagedPostgresqlTemporaryPasswordRevoked() {
        if (this instanceof ManagedPostgresqlTemporaryPasswordRevoked) {
            return (ManagedPostgresqlTemporaryPasswordRevoked) this;
        }
        throw new IllegalStateException(
                "not the managed_postgresql_temporary_password_revoked variant: " + type());
    }

    /**
     * Whether this is the {@code yggdrasil_process} variant.
     *
     * @return whether it is
     */
    public final boolean isYggdrasilProcess() {
        return this instanceof YggdrasilProcess;
    }

    /**
     * This value as the {@code yggdrasil_process} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final YggdrasilProcess asYggdrasilProcess() {
        if (this instanceof YggdrasilProcess) {
            return (YggdrasilProcess) this;
        }
        throw new IllegalStateException("not the yggdrasil_process variant: " + type());
    }

    /**
     * Whether this is the {@code virtual_desktop_session} variant.
     *
     * @return whether it is
     */
    public final boolean isVirtualDesktopSession() {
        return this instanceof VirtualDesktopSession;
    }

    /**
     * This value as the {@code virtual_desktop_session} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final VirtualDesktopSession asVirtualDesktopSession() {
        if (this instanceof VirtualDesktopSession) {
            return (VirtualDesktopSession) this;
        }
        throw new IllegalStateException("not the virtual_desktop_session variant: " + type());
    }

    /**
     * Whether this is the {@code virtual_desktop_transport} variant.
     *
     * @return whether it is
     */
    public final boolean isVirtualDesktopTransport() {
        return this instanceof VirtualDesktopTransport;
    }

    /**
     * This value as the {@code virtual_desktop_transport} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final VirtualDesktopTransport asVirtualDesktopTransport() {
        if (this instanceof VirtualDesktopTransport) {
            return (VirtualDesktopTransport) this;
        }
        throw new IllegalStateException("not the virtual_desktop_transport variant: " + type());
    }

    /**
     * Whether this is the {@code virtual_desktop_channel_rules} variant.
     *
     * @return whether it is
     */
    public final boolean isVirtualDesktopChannelRules() {
        return this instanceof VirtualDesktopChannelRules;
    }

    /**
     * This value as the {@code virtual_desktop_channel_rules} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final VirtualDesktopChannelRules asVirtualDesktopChannelRules() {
        if (this instanceof VirtualDesktopChannelRules) {
            return (VirtualDesktopChannelRules) this;
        }
        throw new IllegalStateException("not the virtual_desktop_channel_rules variant: " + type());
    }

    /**
     * Whether this is the {@code virtual_desktop_channel} variant.
     *
     * @return whether it is
     */
    public final boolean isVirtualDesktopChannel() {
        return this instanceof VirtualDesktopChannel;
    }

    /**
     * This value as the {@code virtual_desktop_channel} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final VirtualDesktopChannel asVirtualDesktopChannel() {
        if (this instanceof VirtualDesktopChannel) {
            return (VirtualDesktopChannel) this;
        }
        throw new IllegalStateException("not the virtual_desktop_channel variant: " + type());
    }

    /**
     * Whether this is the {@code access_request_created} variant.
     *
     * @return whether it is
     */
    public final boolean isAccessRequestCreated() {
        return this instanceof AccessRequestCreated;
    }

    /**
     * This value as the {@code access_request_created} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AccessRequestCreated asAccessRequestCreated() {
        if (this instanceof AccessRequestCreated) {
            return (AccessRequestCreated) this;
        }
        throw new IllegalStateException("not the access_request_created variant: " + type());
    }

    /**
     * Whether this is the {@code access_request_approved} variant.
     *
     * @return whether it is
     */
    public final boolean isAccessRequestApproved() {
        return this instanceof AccessRequestApproved;
    }

    /**
     * This value as the {@code access_request_approved} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AccessRequestApproved asAccessRequestApproved() {
        if (this instanceof AccessRequestApproved) {
            return (AccessRequestApproved) this;
        }
        throw new IllegalStateException("not the access_request_approved variant: " + type());
    }

    /**
     * Whether this is the {@code access_request_approval_invalidated} variant.
     *
     * @return whether it is
     */
    public final boolean isAccessRequestApprovalInvalidated() {
        return this instanceof AccessRequestApprovalInvalidated;
    }

    /**
     * This value as the {@code access_request_approval_invalidated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AccessRequestApprovalInvalidated asAccessRequestApprovalInvalidated() {
        if (this instanceof AccessRequestApprovalInvalidated) {
            return (AccessRequestApprovalInvalidated) this;
        }
        throw new IllegalStateException(
                "not the access_request_approval_invalidated variant: " + type());
    }

    /**
     * Whether this is the {@code access_request_narrowed} variant.
     *
     * @return whether it is
     */
    public final boolean isAccessRequestNarrowed() {
        return this instanceof AccessRequestNarrowed;
    }

    /**
     * This value as the {@code access_request_narrowed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AccessRequestNarrowed asAccessRequestNarrowed() {
        if (this instanceof AccessRequestNarrowed) {
            return (AccessRequestNarrowed) this;
        }
        throw new IllegalStateException("not the access_request_narrowed variant: " + type());
    }

    /**
     * Whether this is the {@code access_request_rejected} variant.
     *
     * @return whether it is
     */
    public final boolean isAccessRequestRejected() {
        return this instanceof AccessRequestRejected;
    }

    /**
     * This value as the {@code access_request_rejected} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AccessRequestRejected asAccessRequestRejected() {
        if (this instanceof AccessRequestRejected) {
            return (AccessRequestRejected) this;
        }
        throw new IllegalStateException("not the access_request_rejected variant: " + type());
    }

    /**
     * Whether this is the {@code access_request_cancelled} variant.
     *
     * @return whether it is
     */
    public final boolean isAccessRequestCancelled() {
        return this instanceof AccessRequestCancelled;
    }

    /**
     * This value as the {@code access_request_cancelled} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AccessRequestCancelled asAccessRequestCancelled() {
        if (this instanceof AccessRequestCancelled) {
            return (AccessRequestCancelled) this;
        }
        throw new IllegalStateException("not the access_request_cancelled variant: " + type());
    }

    /**
     * Whether this is the {@code access_request_replaced} variant.
     *
     * @return whether it is
     */
    public final boolean isAccessRequestReplaced() {
        return this instanceof AccessRequestReplaced;
    }

    /**
     * This value as the {@code access_request_replaced} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AccessRequestReplaced asAccessRequestReplaced() {
        if (this instanceof AccessRequestReplaced) {
            return (AccessRequestReplaced) this;
        }
        throw new IllegalStateException("not the access_request_replaced variant: " + type());
    }

    /**
     * Whether this is the {@code access_relinquished} variant.
     *
     * @return whether it is
     */
    public final boolean isAccessRelinquished() {
        return this instanceof AccessRelinquished;
    }

    /**
     * This value as the {@code access_relinquished} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AccessRelinquished asAccessRelinquished() {
        if (this instanceof AccessRelinquished) {
            return (AccessRelinquished) this;
        }
        throw new IllegalStateException("not the access_relinquished variant: " + type());
    }

    /**
     * Whether this is the {@code access_request_expired} variant.
     *
     * @return whether it is
     */
    public final boolean isAccessRequestExpired() {
        return this instanceof AccessRequestExpired;
    }

    /**
     * This value as the {@code access_request_expired} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AccessRequestExpired asAccessRequestExpired() {
        if (this instanceof AccessRequestExpired) {
            return (AccessRequestExpired) this;
        }
        throw new IllegalStateException("not the access_request_expired variant: " + type());
    }

    /**
     * Whether this is the {@code access_request_applied} variant.
     *
     * @return whether it is
     */
    public final boolean isAccessRequestApplied() {
        return this instanceof AccessRequestApplied;
    }

    /**
     * This value as the {@code access_request_applied} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AccessRequestApplied asAccessRequestApplied() {
        if (this instanceof AccessRequestApplied) {
            return (AccessRequestApplied) this;
        }
        throw new IllegalStateException("not the access_request_applied variant: " + type());
    }

    /**
     * Whether this is the {@code access_request_apply_failed} variant.
     *
     * @return whether it is
     */
    public final boolean isAccessRequestApplyFailed() {
        return this instanceof AccessRequestApplyFailed;
    }

    /**
     * This value as the {@code access_request_apply_failed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AccessRequestApplyFailed asAccessRequestApplyFailed() {
        if (this instanceof AccessRequestApplyFailed) {
            return (AccessRequestApplyFailed) this;
        }
        throw new IllegalStateException("not the access_request_apply_failed variant: " + type());
    }

    /**
     * Whether this is the {@code access_request_retried} variant.
     *
     * @return whether it is
     */
    public final boolean isAccessRequestRetried() {
        return this instanceof AccessRequestRetried;
    }

    /**
     * This value as the {@code access_request_retried} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AccessRequestRetried asAccessRequestRetried() {
        if (this instanceof AccessRequestRetried) {
            return (AccessRequestRetried) this;
        }
        throw new IllegalStateException("not the access_request_retried variant: " + type());
    }

    /**
     * Whether this is the {@code access_request_escalated} variant.
     *
     * @return whether it is
     */
    public final boolean isAccessRequestEscalated() {
        return this instanceof AccessRequestEscalated;
    }

    /**
     * This value as the {@code access_request_escalated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AccessRequestEscalated asAccessRequestEscalated() {
        if (this instanceof AccessRequestEscalated) {
            return (AccessRequestEscalated) this;
        }
        throw new IllegalStateException("not the access_request_escalated variant: " + type());
    }

    /**
     * Whether this is the {@code access_request_platform_approved} variant.
     *
     * @return whether it is
     */
    public final boolean isAccessRequestPlatformApproved() {
        return this instanceof AccessRequestPlatformApproved;
    }

    /**
     * This value as the {@code access_request_platform_approved} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AccessRequestPlatformApproved asAccessRequestPlatformApproved() {
        if (this instanceof AccessRequestPlatformApproved) {
            return (AccessRequestPlatformApproved) this;
        }
        throw new IllegalStateException(
                "not the access_request_platform_approved variant: " + type());
    }

    /**
     * Whether this is the {@code quota_temporary_raise_reverted} variant.
     *
     * @return whether it is
     */
    public final boolean isQuotaTemporaryRaiseReverted() {
        return this instanceof QuotaTemporaryRaiseReverted;
    }

    /**
     * This value as the {@code quota_temporary_raise_reverted} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final QuotaTemporaryRaiseReverted asQuotaTemporaryRaiseReverted() {
        if (this instanceof QuotaTemporaryRaiseReverted) {
            return (QuotaTemporaryRaiseReverted) this;
        }
        throw new IllegalStateException(
                "not the quota_temporary_raise_reverted variant: " + type());
    }

    /**
     * Whether this is the {@code approval_rule_changed} variant.
     *
     * @return whether it is
     */
    public final boolean isApprovalRuleChanged() {
        return this instanceof ApprovalRuleChanged;
    }

    /**
     * This value as the {@code approval_rule_changed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ApprovalRuleChanged asApprovalRuleChanged() {
        if (this instanceof ApprovalRuleChanged) {
            return (ApprovalRuleChanged) this;
        }
        throw new IllegalStateException("not the approval_rule_changed variant: " + type());
    }

    /**
     * Whether this is the {@code temporary_grant_expired} variant.
     *
     * @return whether it is
     */
    public final boolean isTemporaryGrantExpired() {
        return this instanceof TemporaryGrantExpired;
    }

    /**
     * This value as the {@code temporary_grant_expired} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final TemporaryGrantExpired asTemporaryGrantExpired() {
        if (this instanceof TemporaryGrantExpired) {
            return (TemporaryGrantExpired) this;
        }
        throw new IllegalStateException("not the temporary_grant_expired variant: " + type());
    }

    /**
     * Whether this is the {@code direct_access_change_bypassed_rule} variant.
     *
     * @return whether it is
     */
    public final boolean isDirectAccessChangeBypassedRule() {
        return this instanceof DirectAccessChangeBypassedRule;
    }

    /**
     * This value as the {@code direct_access_change_bypassed_rule} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final DirectAccessChangeBypassedRule asDirectAccessChangeBypassedRule() {
        if (this instanceof DirectAccessChangeBypassedRule) {
            return (DirectAccessChangeBypassedRule) this;
        }
        throw new IllegalStateException(
                "not the direct_access_change_bypassed_rule variant: " + type());
    }

    /**
     * Whether this is the {@code direct_access_changed} variant.
     *
     * @return whether it is
     */
    public final boolean isDirectAccessChanged() {
        return this instanceof DirectAccessChanged;
    }

    /**
     * This value as the {@code direct_access_changed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final DirectAccessChanged asDirectAccessChanged() {
        if (this instanceof DirectAccessChanged) {
            return (DirectAccessChanged) this;
        }
        throw new IllegalStateException("not the direct_access_changed variant: " + type());
    }

    /**
     * Whether this is the {@code direct_access_change_acknowledged} variant.
     *
     * @return whether it is
     */
    public final boolean isDirectAccessChangeAcknowledged() {
        return this instanceof DirectAccessChangeAcknowledged;
    }

    /**
     * This value as the {@code direct_access_change_acknowledged} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final DirectAccessChangeAcknowledged asDirectAccessChangeAcknowledged() {
        if (this instanceof DirectAccessChangeAcknowledged) {
            return (DirectAccessChangeAcknowledged) this;
        }
        throw new IllegalStateException(
                "not the direct_access_change_acknowledged variant: " + type());
    }

    /**
     * Whether this is the {@code service_account_sponsor_changed} variant.
     *
     * @return whether it is
     */
    public final boolean isServiceAccountSponsorChanged() {
        return this instanceof ServiceAccountSponsorChanged;
    }

    /**
     * This value as the {@code service_account_sponsor_changed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ServiceAccountSponsorChanged asServiceAccountSponsorChanged() {
        if (this instanceof ServiceAccountSponsorChanged) {
            return (ServiceAccountSponsorChanged) this;
        }
        throw new IllegalStateException(
                "not the service_account_sponsor_changed variant: " + type());
    }

    /**
     * Whether this is the {@code service_account_sponsor_lost} variant.
     *
     * @return whether it is
     */
    public final boolean isServiceAccountSponsorLost() {
        return this instanceof ServiceAccountSponsorLost;
    }

    /**
     * This value as the {@code service_account_sponsor_lost} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ServiceAccountSponsorLost asServiceAccountSponsorLost() {
        if (this instanceof ServiceAccountSponsorLost) {
            return (ServiceAccountSponsorLost) this;
        }
        throw new IllegalStateException("not the service_account_sponsor_lost variant: " + type());
    }

    /**
     * Whether this is the {@code sponsored_access_removed} variant.
     *
     * @return whether it is
     */
    public final boolean isSponsoredAccessRemoved() {
        return this instanceof SponsoredAccessRemoved;
    }

    /**
     * This value as the {@code sponsored_access_removed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SponsoredAccessRemoved asSponsoredAccessRemoved() {
        if (this instanceof SponsoredAccessRemoved) {
            return (SponsoredAccessRemoved) this;
        }
        throw new IllegalStateException("not the sponsored_access_removed variant: " + type());
    }

    /**
     * Whether this is the {@code environment_classified} variant.
     *
     * @return whether it is
     */
    public final boolean isEnvironmentClassified() {
        return this instanceof EnvironmentClassified;
    }

    /**
     * This value as the {@code environment_classified} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final EnvironmentClassified asEnvironmentClassified() {
        if (this instanceof EnvironmentClassified) {
            return (EnvironmentClassified) this;
        }
        throw new IllegalStateException("not the environment_classified variant: " + type());
    }

    /**
     * Whether this is the {@code log_investigation} variant.
     *
     * @return whether it is
     */
    public final boolean isLogInvestigation() {
        return this instanceof LogInvestigation;
    }

    /**
     * This value as the {@code log_investigation} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final LogInvestigation asLogInvestigation() {
        if (this instanceof LogInvestigation) {
            return (LogInvestigation) this;
        }
        throw new IllegalStateException("not the log_investigation variant: " + type());
    }

    /**
     * Whether this is the {@code code_session_action} variant.
     *
     * @return whether it is
     */
    public final boolean isCodeSessionAction() {
        return this instanceof CodeSessionAction;
    }

    /**
     * This value as the {@code code_session_action} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final CodeSessionAction asCodeSessionAction() {
        if (this instanceof CodeSessionAction) {
            return (CodeSessionAction) this;
        }
        throw new IllegalStateException("not the code_session_action variant: " + type());
    }

    /**
     * Whether this is the {@code argocd_connection_changed} variant.
     *
     * @return whether it is
     */
    public final boolean isArgocdConnectionChanged() {
        return this instanceof ArgocdConnectionChanged;
    }

    /**
     * This value as the {@code argocd_connection_changed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ArgocdConnectionChanged asArgocdConnectionChanged() {
        if (this instanceof ArgocdConnectionChanged) {
            return (ArgocdConnectionChanged) this;
        }
        throw new IllegalStateException("not the argocd_connection_changed variant: " + type());
    }

    /**
     * Whether this is the {@code argocd_sync_requested} variant.
     *
     * @return whether it is
     */
    public final boolean isArgocdSyncRequested() {
        return this instanceof ArgocdSyncRequested;
    }

    /**
     * This value as the {@code argocd_sync_requested} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ArgocdSyncRequested asArgocdSyncRequested() {
        if (this instanceof ArgocdSyncRequested) {
            return (ArgocdSyncRequested) this;
        }
        throw new IllegalStateException("not the argocd_sync_requested variant: " + type());
    }

    /**
     * Whether this is the {@code argocd_auto_sync_paused} variant.
     *
     * @return whether it is
     */
    public final boolean isArgocdAutoSyncPaused() {
        return this instanceof ArgocdAutoSyncPaused;
    }

    /**
     * This value as the {@code argocd_auto_sync_paused} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ArgocdAutoSyncPaused asArgocdAutoSyncPaused() {
        if (this instanceof ArgocdAutoSyncPaused) {
            return (ArgocdAutoSyncPaused) this;
        }
        throw new IllegalStateException("not the argocd_auto_sync_paused variant: " + type());
    }

    /**
     * Whether this is the {@code argocd_auto_sync_resumed} variant.
     *
     * @return whether it is
     */
    public final boolean isArgocdAutoSyncResumed() {
        return this instanceof ArgocdAutoSyncResumed;
    }

    /**
     * This value as the {@code argocd_auto_sync_resumed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ArgocdAutoSyncResumed asArgocdAutoSyncResumed() {
        if (this instanceof ArgocdAutoSyncResumed) {
            return (ArgocdAutoSyncResumed) this;
        }
        throw new IllegalStateException("not the argocd_auto_sync_resumed variant: " + type());
    }

    /**
     * Whether this is the {@code argocd_revision_changed} variant.
     *
     * @return whether it is
     */
    public final boolean isArgocdRevisionChanged() {
        return this instanceof ArgocdRevisionChanged;
    }

    /**
     * This value as the {@code argocd_revision_changed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ArgocdRevisionChanged asArgocdRevisionChanged() {
        if (this instanceof ArgocdRevisionChanged) {
            return (ArgocdRevisionChanged) this;
        }
        throw new IllegalStateException("not the argocd_revision_changed variant: " + type());
    }

    /**
     * Whether this is the {@code argocd_application_deleted} variant.
     *
     * @return whether it is
     */
    public final boolean isArgocdApplicationDeleted() {
        return this instanceof ArgocdApplicationDeleted;
    }

    /**
     * This value as the {@code argocd_application_deleted} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ArgocdApplicationDeleted asArgocdApplicationDeleted() {
        if (this instanceof ArgocdApplicationDeleted) {
            return (ArgocdApplicationDeleted) this;
        }
        throw new IllegalStateException("not the argocd_application_deleted variant: " + type());
    }

    /**
     * Whether this is the {@code mcp_tool_call} variant.
     *
     * @return whether it is
     */
    public final boolean isMcpToolCall() {
        return this instanceof McpToolCall;
    }

    /**
     * This value as the {@code mcp_tool_call} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final McpToolCall asMcpToolCall() {
        if (this instanceof McpToolCall) {
            return (McpToolCall) this;
        }
        throw new IllegalStateException("not the mcp_tool_call variant: " + type());
    }

    /**
     * Whether this is the {@code mcp_gateway_call} variant.
     *
     * @return whether it is
     */
    public final boolean isMcpGatewayCall() {
        return this instanceof McpGatewayCall;
    }

    /**
     * This value as the {@code mcp_gateway_call} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final McpGatewayCall asMcpGatewayCall() {
        if (this instanceof McpGatewayCall) {
            return (McpGatewayCall) this;
        }
        throw new IllegalStateException("not the mcp_gateway_call variant: " + type());
    }

    /**
     * Whether this is the {@code federation_peer_call} variant.
     *
     * @return whether it is
     */
    public final boolean isFederationPeerCall() {
        return this instanceof FederationPeerCall;
    }

    /**
     * This value as the {@code federation_peer_call} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final FederationPeerCall asFederationPeerCall() {
        if (this instanceof FederationPeerCall) {
            return (FederationPeerCall) this;
        }
        throw new IllegalStateException("not the federation_peer_call variant: " + type());
    }

    /**
     * Whether this is the {@code security_rule_changed} variant.
     *
     * @return whether it is
     */
    public final boolean isSecurityRuleChanged() {
        return this instanceof SecurityRuleChanged;
    }

    /**
     * This value as the {@code security_rule_changed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SecurityRuleChanged asSecurityRuleChanged() {
        if (this instanceof SecurityRuleChanged) {
            return (SecurityRuleChanged) this;
        }
        throw new IllegalStateException("not the security_rule_changed variant: " + type());
    }

    /**
     * Whether this is the {@code cve_rule_changed} variant.
     *
     * @return whether it is
     */
    public final boolean isCveRuleChanged() {
        return this instanceof CveRuleChanged;
    }

    /**
     * This value as the {@code cve_rule_changed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final CveRuleChanged asCveRuleChanged() {
        if (this instanceof CveRuleChanged) {
            return (CveRuleChanged) this;
        }
        throw new IllegalStateException("not the cve_rule_changed variant: " + type());
    }

    /**
     * Whether this is the {@code workload_vulnerabilities_exported} variant.
     *
     * @return whether it is
     */
    public final boolean isWorkloadVulnerabilitiesExported() {
        return this instanceof WorkloadVulnerabilitiesExported;
    }

    /**
     * This value as the {@code workload_vulnerabilities_exported} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final WorkloadVulnerabilitiesExported asWorkloadVulnerabilitiesExported() {
        if (this instanceof WorkloadVulnerabilitiesExported) {
            return (WorkloadVulnerabilitiesExported) this;
        }
        throw new IllegalStateException(
                "not the workload_vulnerabilities_exported variant: " + type());
    }

    /**
     * Whether this is the {@code mcp_server_changed} variant.
     *
     * @return whether it is
     */
    public final boolean isMcpServerChanged() {
        return this instanceof McpServerChanged;
    }

    /**
     * This value as the {@code mcp_server_changed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final McpServerChanged asMcpServerChanged() {
        if (this instanceof McpServerChanged) {
            return (McpServerChanged) this;
        }
        throw new IllegalStateException("not the mcp_server_changed variant: " + type());
    }

    /**
     * Whether this is the {@code tags_rewrite} variant.
     *
     * @return whether it is
     */
    public final boolean isTagsRewrite() {
        return this instanceof TagsRewrite;
    }

    /**
     * This value as the {@code tags_rewrite} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final TagsRewrite asTagsRewrite() {
        if (this instanceof TagsRewrite) {
            return (TagsRewrite) this;
        }
        throw new IllegalStateException("not the tags_rewrite variant: " + type());
    }

    /**
     * Whether this is the {@code egress_list_changed} variant.
     *
     * @return whether it is
     */
    public final boolean isEgressListChanged() {
        return this instanceof EgressListChanged;
    }

    /**
     * This value as the {@code egress_list_changed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final EgressListChanged asEgressListChanged() {
        if (this instanceof EgressListChanged) {
            return (EgressListChanged) this;
        }
        throw new IllegalStateException("not the egress_list_changed variant: " + type());
    }

    /**
     * Whether this is the {@code egress_item_reviewed} variant.
     *
     * @return whether it is
     */
    public final boolean isEgressItemReviewed() {
        return this instanceof EgressItemReviewed;
    }

    /**
     * This value as the {@code egress_item_reviewed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final EgressItemReviewed asEgressItemReviewed() {
        if (this instanceof EgressItemReviewed) {
            return (EgressItemReviewed) this;
        }
        throw new IllegalStateException("not the egress_item_reviewed variant: " + type());
    }

    /**
     * Whether this is the {@code egress_organization_list_changed} variant.
     *
     * @return whether it is
     */
    public final boolean isEgressOrganizationListChanged() {
        return this instanceof EgressOrganizationListChanged;
    }

    /**
     * This value as the {@code egress_organization_list_changed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final EgressOrganizationListChanged asEgressOrganizationListChanged() {
        if (this instanceof EgressOrganizationListChanged) {
            return (EgressOrganizationListChanged) this;
        }
        throw new IllegalStateException(
                "not the egress_organization_list_changed variant: " + type());
    }

    /**
     * Whether this is the {@code egress_environment_list_changed} variant.
     *
     * @return whether it is
     */
    public final boolean isEgressEnvironmentListChanged() {
        return this instanceof EgressEnvironmentListChanged;
    }

    /**
     * This value as the {@code egress_environment_list_changed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final EgressEnvironmentListChanged asEgressEnvironmentListChanged() {
        if (this instanceof EgressEnvironmentListChanged) {
            return (EgressEnvironmentListChanged) this;
        }
        throw new IllegalStateException(
                "not the egress_environment_list_changed variant: " + type());
    }

    /**
     * Whether this is the {@code egress_offer_accepted} variant.
     *
     * @return whether it is
     */
    public final boolean isEgressOfferAccepted() {
        return this instanceof EgressOfferAccepted;
    }

    /**
     * This value as the {@code egress_offer_accepted} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final EgressOfferAccepted asEgressOfferAccepted() {
        if (this instanceof EgressOfferAccepted) {
            return (EgressOfferAccepted) this;
        }
        throw new IllegalStateException("not the egress_offer_accepted variant: " + type());
    }

    /**
     * Whether this is the {@code egress_entry_expiring} variant.
     *
     * @return whether it is
     */
    public final boolean isEgressEntryExpiring() {
        return this instanceof EgressEntryExpiring;
    }

    /**
     * This value as the {@code egress_entry_expiring} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final EgressEntryExpiring asEgressEntryExpiring() {
        if (this instanceof EgressEntryExpiring) {
            return (EgressEntryExpiring) this;
        }
        throw new IllegalStateException("not the egress_entry_expiring variant: " + type());
    }

    /**
     * Whether this is the {@code egress_entry_expired} variant.
     *
     * @return whether it is
     */
    public final boolean isEgressEntryExpired() {
        return this instanceof EgressEntryExpired;
    }

    /**
     * This value as the {@code egress_entry_expired} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final EgressEntryExpired asEgressEntryExpired() {
        if (this instanceof EgressEntryExpired) {
            return (EgressEntryExpired) this;
        }
        throw new IllegalStateException("not the egress_entry_expired variant: " + type());
    }

    /**
     * Whether this is a variant this version of the SDK does not know.
     *
     * @return whether it is
     */
    public final boolean isUnrecognized() {
        return this instanceof Unrecognized;
    }

    /**
     * This value as a variant this version of the SDK does not know.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Unrecognized asUnrecognized() {
        if (this instanceof Unrecognized) {
            return (Unrecognized) this;
        }
        throw new IllegalStateException("not a known variant: " + type());
    }

    /**
     * Calls the method of {@code visitor} for this variant.
     *
     * @param <R> the result type
     * @param visitor the visitor
     * @return the result of the visitor
     */
    public abstract <R> R accept(Visitor<R> visitor);

    /**
     * A function of each variant, called by {@link #accept}.
     *
     * @param <R> the result type
     */
    public interface Visitor<R> {
        /**
         * Visits the {@code data_dock_opa_evaluation} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitDataDockOpaEvaluation(AuditLogEventDataDockOpaEvaluationVariant value);

        /**
         * Visits the {@code security_decision} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSecurityDecision(AuditLogEventSecurityDecisionVariant value);

        /**
         * Visits the {@code console_authz_decision} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitConsoleAuthzDecision(AuditLogEventConsoleAuthzDecisionVariant value);

        /**
         * Visits the {@code s3_gateway_decision} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitS3GatewayDecision(AuditLogEventS3GatewayDecisionVariant value);

        /**
         * Visits the {@code s3_gateway_session_issued} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitS3GatewaySessionIssued(AuditLogEventS3GatewaySessionIssuedVariant value);

        /**
         * Visits the {@code s3_gateway_gate_denied} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitS3GatewayGateDenied(AuditLogEventS3GatewayGateDeniedVariant value);

        /**
         * Visits the {@code s3_gateway_access_summary} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitS3GatewayAccessSummary(AuditLogEventS3GatewayAccessSummaryVariant value);

        /**
         * Visits the {@code s3_gateway_delegated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitS3GatewayDelegated(AuditLogEventS3GatewayDelegatedVariant value);

        /**
         * Visits the {@code sftp_session} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSftpSession(AuditLogEventSftpSessionVariant value);

        /**
         * Visits the {@code authz_organization_policy_revoked} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAuthzOrganizationPolicyRevoked(
                AuditLogEventAuthzOrganizationPolicyRevokedVariant value);

        /**
         * Visits the {@code authz_break_glass_used} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAuthzBreakGlassUsed(AuditLogEventAuthzBreakGlassUsedVariant value);

        /**
         * Visits the {@code platform_admin_action} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPlatformAdminAction(AuditLogEventPlatformAdminActionVariant value);

        /**
         * Visits the {@code runtime_security_alert} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRuntimeSecurityAlert(AuditLogEventRuntimeSecurityAlertVariant value);

        /**
         * Visits the {@code trino_query_completed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitTrinoQueryCompleted(AuditLogEventTrinoQueryCompletedVariant value);

        /**
         * Visits the {@code workstation_agent_request} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitWorkstationAgentRequest(AuditLogEventWorkstationAgentRequestVariant value);

        /**
         * Visits the {@code workstation_terminal_command} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitWorkstationTerminalCommand(AuditLogEventWorkstationTerminalCommandVariant value);

        /**
         * Visits the {@code workstation_preview_session} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitWorkstationPreviewSession(AuditLogEventWorkstationPreviewSessionVariant value);

        /**
         * Visits the {@code workstation_file_access} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitWorkstationFileAccess(AuditLogEventWorkstationFileAccessVariant value);

        /**
         * Visits the {@code managed_postgresql_import_created} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitManagedPostgresqlImportCreated(
                AuditLogEventManagedPostgresqlImportCreatedVariant value);

        /**
         * Visits the {@code virtual_machine_console_session} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitVirtualMachineConsoleSession(AuditLogEventVirtualMachineConsoleSessionVariant value);

        /**
         * Visits the {@code container_app_image_synced} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitContainerAppImageSynced(AuditLogEventContainerAppImageSyncedVariant value);

        /**
         * Visits the {@code object_storage_owner_key_revealed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitObjectStorageOwnerKeyRevealed(
                AuditLogEventObjectStorageOwnerKeyRevealedVariant value);

        /**
         * Visits the {@code object_storage_usage_collected} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitObjectStorageUsageCollected(AuditLogEventObjectStorageUsageCollectedVariant value);

        /**
         * Visits the {@code object_storage_replicated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitObjectStorageReplicated(AuditLogEventObjectStorageReplicatedVariant value);

        /**
         * Visits the {@code scm_credential_changed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitScmCredentialChanged(AuditLogEventScmCredentialChangedVariant value);

        /**
         * Visits the {@code ai_agent_matrix_relogin_requested} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAiAgentMatrixReloginRequested(
                AuditLogEventAiAgentMatrixReloginRequestedVariant value);

        /**
         * Visits the {@code matrix_bot_relogin_requested} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitMatrixBotReloginRequested(AuditLogEventMatrixBotReloginRequestedVariant value);

        /**
         * Visits the {@code volume_backup_workspace_accessed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitVolumeBackupWorkspaceAccessed(
                AuditLogEventVolumeBackupWorkspaceAccessedVariant value);

        /**
         * Visits the {@code volume_backup_action} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitVolumeBackupAction(AuditLogEventVolumeBackupActionVariant value);

        /**
         * Visits the {@code service_link_created} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitServiceLinkCreated(AuditLogEventServiceLinkCreatedVariant value);

        /**
         * Visits the {@code service_link_deleted} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitServiceLinkDeleted(AuditLogEventServiceLinkDeletedVariant value);

        /**
         * Visits the {@code network_edge_cut} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitNetworkEdgeCut(AuditLogEventNetworkEdgeCutVariant value);

        /**
         * Visits the {@code network_edge_restored} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitNetworkEdgeRestored(AuditLogEventNetworkEdgeRestoredVariant value);

        /**
         * Visits the {@code volume_lifecycle} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitVolumeLifecycle(AuditLogEventVolumeLifecycleVariant value);

        /**
         * Visits the {@code virtual_machine_change} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitVirtualMachineChange(AuditLogEventVirtualMachineChangeVariant value);

        /**
         * Visits the {@code archive_transfer} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitArchiveTransfer(AuditLogEventArchiveTransferVariant value);

        /**
         * Visits the {@code bucket_objects_copy} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitBucketObjectsCopy(AuditLogEventBucketObjectsCopyVariant value);

        /**
         * Visits the {@code bucket_objects_move} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitBucketObjectsMove(AuditLogEventBucketObjectsMoveVariant value);

        /**
         * Visits the {@code port_forward} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPortForward(AuditLogEventPortForwardVariant value);

        /**
         * Visits the {@code platform_uplink_event} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPlatformUplinkEvent(AuditLogEventPlatformUplinkEventVariant value);

        /**
         * Visits the {@code service_account_credentials_issued} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitServiceAccountCredentialsIssued(
                AuditLogEventServiceAccountCredentialsIssuedVariant value);

        /**
         * Visits the {@code kafka_data_plane} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitKafkaDataPlane(AuditLogEventKafkaDataPlaneVariant value);

        /**
         * Visits the {@code red_team_repository_registered} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRedTeamRepositoryRegistered(AuditLogEventRedTeamRepositoryRegisteredVariant value);

        /**
         * Visits the {@code red_team_run_requested} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRedTeamRunRequested(AuditLogEventRedTeamRunRequestedVariant value);

        /**
         * Visits the {@code red_team_run_cancelled} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRedTeamRunCancelled(AuditLogEventRedTeamRunCancelledVariant value);

        /**
         * Visits the {@code red_team_finding_triaged} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRedTeamFindingTriaged(AuditLogEventRedTeamFindingTriagedVariant value);

        /**
         * Visits the {@code red_team_findings_exported} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRedTeamFindingsExported(AuditLogEventRedTeamFindingsExportedVariant value);

        /**
         * Visits the {@code red_team_finding_handed_off} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRedTeamFindingHandedOff(AuditLogEventRedTeamFindingHandedOffVariant value);

        /**
         * Visits the {@code red_team_settings_changed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRedTeamSettingsChanged(AuditLogEventRedTeamSettingsChangedVariant value);

        /**
         * Visits the {@code red_team_schedule_disabled} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRedTeamScheduleDisabled(AuditLogEventRedTeamScheduleDisabledVariant value);

        /**
         * Visits the {@code manifests_applied} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitManifestsApplied(AuditLogEventManifestsAppliedVariant value);

        /**
         * Visits the {@code helm_conversion_repository_registered} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitHelmConversionRepositoryRegistered(
                AuditLogEventHelmConversionRepositoryRegisteredVariant value);

        /**
         * Visits the {@code helm_conversion_repository_deleted} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitHelmConversionRepositoryDeleted(
                AuditLogEventHelmConversionRepositoryDeletedVariant value);

        /**
         * Visits the {@code helm_conversion_pull_requests_consent} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitHelmConversionPullRequestsConsent(
                AuditLogEventHelmConversionPullRequestsConsentVariant value);

        /**
         * Visits the {@code helm_conversion_settings_updated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitHelmConversionSettingsUpdated(
                AuditLogEventHelmConversionSettingsUpdatedVariant value);

        /**
         * Visits the {@code helm_conversion_run_started} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitHelmConversionRunStarted(AuditLogEventHelmConversionRunStartedVariant value);

        /**
         * Visits the {@code helm_conversion_run_cancelled} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitHelmConversionRunCancelled(AuditLogEventHelmConversionRunCancelledVariant value);

        /**
         * Visits the {@code helm_conversion_delivery_attempted} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitHelmConversionDeliveryAttempted(
                AuditLogEventHelmConversionDeliveryAttemptedVariant value);

        /**
         * Visits the {@code helm_conversion_branch_pushed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitHelmConversionBranchPushed(AuditLogEventHelmConversionBranchPushedVariant value);

        /**
         * Visits the {@code helm_conversion_pull_request_opened} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitHelmConversionPullRequestOpened(
                AuditLogEventHelmConversionPullRequestOpenedVariant value);

        /**
         * Visits the {@code helm_conversion_delivery_failed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitHelmConversionDeliveryFailed(AuditLogEventHelmConversionDeliveryFailedVariant value);

        /**
         * Visits the {@code bucket_created} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitBucketCreated(AuditLogEventBucketCreatedVariant value);

        /**
         * Visits the {@code bucket_object_lock_updated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitBucketObjectLockUpdated(AuditLogEventBucketObjectLockUpdatedVariant value);

        /**
         * Visits the {@code bucket_lifecycle_updated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitBucketLifecycleUpdated(AuditLogEventBucketLifecycleUpdatedVariant value);

        /**
         * Visits the {@code sftp_exposure_changed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSftpExposureChanged(AuditLogEventSftpExposureChangedVariant value);

        /**
         * Visits the {@code sftp_account_created} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSftpAccountCreated(AuditLogEventSftpAccountCreatedVariant value);

        /**
         * Visits the {@code sftp_account_deleted} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSftpAccountDeleted(AuditLogEventSftpAccountDeletedVariant value);

        /**
         * Visits the {@code sftp_account_updated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSftpAccountUpdated(AuditLogEventSftpAccountUpdatedVariant value);

        /**
         * Visits the {@code sftp_key_added} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSftpKeyAdded(AuditLogEventSftpKeyAddedVariant value);

        /**
         * Visits the {@code sftp_key_revoked} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSftpKeyRevoked(AuditLogEventSftpKeyRevokedVariant value);

        /**
         * Visits the {@code managed_postgresql_identity_login_enrolled} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitManagedPostgresqlIdentityLoginEnrolled(
                AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant value);

        /**
         * Visits the {@code managed_postgresql_identity_login_unenrolled} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitManagedPostgresqlIdentityLoginUnenrolled(
                AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant value);

        /**
         * Visits the {@code managed_postgresql_identity_role_password_cleared} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitManagedPostgresqlIdentityRolePasswordCleared(
                AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant value);

        /**
         * Visits the {@code managed_postgresql_temporary_password_issued} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitManagedPostgresqlTemporaryPasswordIssued(
                AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant value);

        /**
         * Visits the {@code managed_postgresql_temporary_password_revoked} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitManagedPostgresqlTemporaryPasswordRevoked(
                AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant value);

        /**
         * Visits the {@code yggdrasil_process} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitYggdrasilProcess(AuditLogEventYggdrasilProcessVariant value);

        /**
         * Visits the {@code virtual_desktop_session} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitVirtualDesktopSession(AuditLogEventVirtualDesktopSessionVariant value);

        /**
         * Visits the {@code virtual_desktop_transport} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitVirtualDesktopTransport(AuditLogEventVirtualDesktopTransportVariant value);

        /**
         * Visits the {@code virtual_desktop_channel_rules} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitVirtualDesktopChannelRules(AuditLogEventVirtualDesktopChannelRulesVariant value);

        /**
         * Visits the {@code virtual_desktop_channel} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitVirtualDesktopChannel(AuditLogEventVirtualDesktopChannelVariant value);

        /**
         * Visits the {@code access_request_created} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAccessRequestCreated(AuditLogEventAccessRequestCreatedVariant value);

        /**
         * Visits the {@code access_request_approved} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAccessRequestApproved(AuditLogEventAccessRequestApprovedVariant value);

        /**
         * Visits the {@code access_request_approval_invalidated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAccessRequestApprovalInvalidated(
                AuditLogEventAccessRequestApprovalInvalidatedVariant value);

        /**
         * Visits the {@code access_request_narrowed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAccessRequestNarrowed(AuditLogEventAccessRequestNarrowedVariant value);

        /**
         * Visits the {@code access_request_rejected} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAccessRequestRejected(AuditLogEventAccessRequestRejectedVariant value);

        /**
         * Visits the {@code access_request_cancelled} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAccessRequestCancelled(AuditLogEventAccessRequestCancelledVariant value);

        /**
         * Visits the {@code access_request_replaced} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAccessRequestReplaced(AuditLogEventAccessRequestReplacedVariant value);

        /**
         * Visits the {@code access_relinquished} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAccessRelinquished(AuditLogEventAccessRelinquishedVariant value);

        /**
         * Visits the {@code access_request_expired} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAccessRequestExpired(AuditLogEventAccessRequestExpiredVariant value);

        /**
         * Visits the {@code access_request_applied} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAccessRequestApplied(AuditLogEventAccessRequestAppliedVariant value);

        /**
         * Visits the {@code access_request_apply_failed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAccessRequestApplyFailed(AuditLogEventAccessRequestApplyFailedVariant value);

        /**
         * Visits the {@code access_request_retried} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAccessRequestRetried(AuditLogEventAccessRequestRetriedVariant value);

        /**
         * Visits the {@code access_request_escalated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAccessRequestEscalated(AuditLogEventAccessRequestEscalatedVariant value);

        /**
         * Visits the {@code access_request_platform_approved} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAccessRequestPlatformApproved(
                AuditLogEventAccessRequestPlatformApprovedVariant value);

        /**
         * Visits the {@code quota_temporary_raise_reverted} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitQuotaTemporaryRaiseReverted(AuditLogEventQuotaTemporaryRaiseRevertedVariant value);

        /**
         * Visits the {@code approval_rule_changed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitApprovalRuleChanged(AuditLogEventApprovalRuleChangedVariant value);

        /**
         * Visits the {@code temporary_grant_expired} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitTemporaryGrantExpired(AuditLogEventTemporaryGrantExpiredVariant value);

        /**
         * Visits the {@code direct_access_change_bypassed_rule} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitDirectAccessChangeBypassedRule(
                AuditLogEventDirectAccessChangeBypassedRuleVariant value);

        /**
         * Visits the {@code direct_access_changed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitDirectAccessChanged(AuditLogEventDirectAccessChangedVariant value);

        /**
         * Visits the {@code direct_access_change_acknowledged} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitDirectAccessChangeAcknowledged(
                AuditLogEventDirectAccessChangeAcknowledgedVariant value);

        /**
         * Visits the {@code service_account_sponsor_changed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitServiceAccountSponsorChanged(AuditLogEventServiceAccountSponsorChangedVariant value);

        /**
         * Visits the {@code service_account_sponsor_lost} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitServiceAccountSponsorLost(AuditLogEventServiceAccountSponsorLostVariant value);

        /**
         * Visits the {@code sponsored_access_removed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSponsoredAccessRemoved(AuditLogEventSponsoredAccessRemovedVariant value);

        /**
         * Visits the {@code environment_classified} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitEnvironmentClassified(AuditLogEventEnvironmentClassifiedVariant value);

        /**
         * Visits the {@code log_investigation} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitLogInvestigation(AuditLogEventLogInvestigationVariant value);

        /**
         * Visits the {@code code_session_action} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCodeSessionAction(AuditLogEventCodeSessionActionVariant value);

        /**
         * Visits the {@code argocd_connection_changed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitArgocdConnectionChanged(AuditLogEventArgocdConnectionChangedVariant value);

        /**
         * Visits the {@code argocd_sync_requested} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitArgocdSyncRequested(AuditLogEventArgocdSyncRequestedVariant value);

        /**
         * Visits the {@code argocd_auto_sync_paused} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitArgocdAutoSyncPaused(AuditLogEventArgocdAutoSyncPausedVariant value);

        /**
         * Visits the {@code argocd_auto_sync_resumed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitArgocdAutoSyncResumed(AuditLogEventArgocdAutoSyncResumedVariant value);

        /**
         * Visits the {@code argocd_revision_changed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitArgocdRevisionChanged(AuditLogEventArgocdRevisionChangedVariant value);

        /**
         * Visits the {@code argocd_application_deleted} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitArgocdApplicationDeleted(AuditLogEventArgocdApplicationDeletedVariant value);

        /**
         * Visits the {@code mcp_tool_call} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitMcpToolCall(AuditLogEventMcpToolCallVariant value);

        /**
         * Visits the {@code mcp_gateway_call} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitMcpGatewayCall(AuditLogEventMcpGatewayCallVariant value);

        /**
         * Visits the {@code federation_peer_call} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitFederationPeerCall(AuditLogEventFederationPeerCallVariant value);

        /**
         * Visits the {@code security_rule_changed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSecurityRuleChanged(AuditLogEventSecurityRuleChangedVariant value);

        /**
         * Visits the {@code cve_rule_changed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCveRuleChanged(AuditLogEventCveRuleChangedVariant value);

        /**
         * Visits the {@code workload_vulnerabilities_exported} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitWorkloadVulnerabilitiesExported(
                AuditLogEventWorkloadVulnerabilitiesExportedVariant value);

        /**
         * Visits the {@code mcp_server_changed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitMcpServerChanged(AuditLogEventMcpServerChangedVariant value);

        /**
         * Visits the {@code tags_rewrite} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitTagsRewrite(AuditLogEventTagsRewriteVariant value);

        /**
         * Visits the {@code egress_list_changed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitEgressListChanged(AuditLogEventEgressListChangedVariant value);

        /**
         * Visits the {@code egress_item_reviewed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitEgressItemReviewed(AuditLogEventEgressItemReviewedVariant value);

        /**
         * Visits the {@code egress_organization_list_changed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitEgressOrganizationListChanged(
                AuditLogEventEgressOrganizationListChangedVariant value);

        /**
         * Visits the {@code egress_environment_list_changed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitEgressEnvironmentListChanged(AuditLogEventEgressEnvironmentListChangedVariant value);

        /**
         * Visits the {@code egress_offer_accepted} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitEgressOfferAccepted(AuditLogEventEgressOfferAcceptedVariant value);

        /**
         * Visits the {@code egress_entry_expiring} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitEgressEntryExpiring(AuditLogEventEgressEntryExpiringVariant value);

        /**
         * Visits the {@code egress_entry_expired} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitEgressEntryExpired(AuditLogEventEgressEntryExpiredVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown AuditLogEvent variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code AuditLogEvent}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AuditLogEvent fromJson(String json) {
        return Utils.parse(json, AuditLogEvent.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code data_dock_opa_evaluation} variant. */
    @JsonTypeName("data_dock_opa_evaluation")
    public static final class DataDockOpaEvaluation extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventDataDockOpaEvaluationVariant data;

        private DataDockOpaEvaluation() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public DataDockOpaEvaluation(AuditLogEventDataDockOpaEvaluationVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static DataDockOpaEvaluation of(AuditLogEventDataDockOpaEvaluationVariant data) {
            return new DataDockOpaEvaluation(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "data_dock_opa_evaluation";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventDataDockOpaEvaluationVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            DataDockOpaEvaluation that = (DataDockOpaEvaluation) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "DataDockOpaEvaluation{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitDataDockOpaEvaluation(data);
        }
    }

    /** The {@code security_decision} variant. */
    @JsonTypeName("security_decision")
    public static final class SecurityDecision extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventSecurityDecisionVariant data;

        private SecurityDecision() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SecurityDecision(AuditLogEventSecurityDecisionVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SecurityDecision of(AuditLogEventSecurityDecisionVariant data) {
            return new SecurityDecision(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "security_decision";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventSecurityDecisionVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SecurityDecision that = (SecurityDecision) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SecurityDecision{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSecurityDecision(data);
        }
    }

    /** The {@code console_authz_decision} variant. */
    @JsonTypeName("console_authz_decision")
    public static final class ConsoleAuthzDecision extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventConsoleAuthzDecisionVariant data;

        private ConsoleAuthzDecision() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ConsoleAuthzDecision(AuditLogEventConsoleAuthzDecisionVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ConsoleAuthzDecision of(AuditLogEventConsoleAuthzDecisionVariant data) {
            return new ConsoleAuthzDecision(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "console_authz_decision";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventConsoleAuthzDecisionVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ConsoleAuthzDecision that = (ConsoleAuthzDecision) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ConsoleAuthzDecision{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitConsoleAuthzDecision(data);
        }
    }

    /** The {@code s3_gateway_decision} variant. */
    @JsonTypeName("s3_gateway_decision")
    public static final class S3GatewayDecision extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventS3GatewayDecisionVariant data;

        private S3GatewayDecision() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public S3GatewayDecision(AuditLogEventS3GatewayDecisionVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static S3GatewayDecision of(AuditLogEventS3GatewayDecisionVariant data) {
            return new S3GatewayDecision(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "s3_gateway_decision";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventS3GatewayDecisionVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            S3GatewayDecision that = (S3GatewayDecision) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "S3GatewayDecision{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitS3GatewayDecision(data);
        }
    }

    /** The {@code s3_gateway_session_issued} variant. */
    @JsonTypeName("s3_gateway_session_issued")
    public static final class S3GatewaySessionIssued extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventS3GatewaySessionIssuedVariant data;

        private S3GatewaySessionIssued() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public S3GatewaySessionIssued(AuditLogEventS3GatewaySessionIssuedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static S3GatewaySessionIssued of(AuditLogEventS3GatewaySessionIssuedVariant data) {
            return new S3GatewaySessionIssued(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "s3_gateway_session_issued";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventS3GatewaySessionIssuedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            S3GatewaySessionIssued that = (S3GatewaySessionIssued) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "S3GatewaySessionIssued{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitS3GatewaySessionIssued(data);
        }
    }

    /** The {@code s3_gateway_gate_denied} variant. */
    @JsonTypeName("s3_gateway_gate_denied")
    public static final class S3GatewayGateDenied extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventS3GatewayGateDeniedVariant data;

        private S3GatewayGateDenied() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public S3GatewayGateDenied(AuditLogEventS3GatewayGateDeniedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static S3GatewayGateDenied of(AuditLogEventS3GatewayGateDeniedVariant data) {
            return new S3GatewayGateDenied(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "s3_gateway_gate_denied";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventS3GatewayGateDeniedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            S3GatewayGateDenied that = (S3GatewayGateDenied) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "S3GatewayGateDenied{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitS3GatewayGateDenied(data);
        }
    }

    /** The {@code s3_gateway_access_summary} variant. */
    @JsonTypeName("s3_gateway_access_summary")
    public static final class S3GatewayAccessSummary extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventS3GatewayAccessSummaryVariant data;

        private S3GatewayAccessSummary() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public S3GatewayAccessSummary(AuditLogEventS3GatewayAccessSummaryVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static S3GatewayAccessSummary of(AuditLogEventS3GatewayAccessSummaryVariant data) {
            return new S3GatewayAccessSummary(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "s3_gateway_access_summary";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventS3GatewayAccessSummaryVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            S3GatewayAccessSummary that = (S3GatewayAccessSummary) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "S3GatewayAccessSummary{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitS3GatewayAccessSummary(data);
        }
    }

    /** The {@code s3_gateway_delegated} variant. */
    @JsonTypeName("s3_gateway_delegated")
    public static final class S3GatewayDelegated extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventS3GatewayDelegatedVariant data;

        private S3GatewayDelegated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public S3GatewayDelegated(AuditLogEventS3GatewayDelegatedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static S3GatewayDelegated of(AuditLogEventS3GatewayDelegatedVariant data) {
            return new S3GatewayDelegated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "s3_gateway_delegated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventS3GatewayDelegatedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            S3GatewayDelegated that = (S3GatewayDelegated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "S3GatewayDelegated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitS3GatewayDelegated(data);
        }
    }

    /** The {@code sftp_session} variant. */
    @JsonTypeName("sftp_session")
    public static final class SftpSession extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventSftpSessionVariant data;

        private SftpSession() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SftpSession(AuditLogEventSftpSessionVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SftpSession of(AuditLogEventSftpSessionVariant data) {
            return new SftpSession(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "sftp_session";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventSftpSessionVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SftpSession that = (SftpSession) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SftpSession{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSftpSession(data);
        }
    }

    /** The {@code authz_organization_policy_revoked} variant. */
    @JsonTypeName("authz_organization_policy_revoked")
    public static final class AuthzOrganizationPolicyRevoked extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventAuthzOrganizationPolicyRevokedVariant data;

        private AuthzOrganizationPolicyRevoked() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AuthzOrganizationPolicyRevoked(
                AuditLogEventAuthzOrganizationPolicyRevokedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AuthzOrganizationPolicyRevoked of(
                AuditLogEventAuthzOrganizationPolicyRevokedVariant data) {
            return new AuthzOrganizationPolicyRevoked(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "authz_organization_policy_revoked";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventAuthzOrganizationPolicyRevokedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AuthzOrganizationPolicyRevoked that = (AuthzOrganizationPolicyRevoked) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AuthzOrganizationPolicyRevoked{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAuthzOrganizationPolicyRevoked(data);
        }
    }

    /** The {@code authz_break_glass_used} variant. */
    @JsonTypeName("authz_break_glass_used")
    public static final class AuthzBreakGlassUsed extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventAuthzBreakGlassUsedVariant data;

        private AuthzBreakGlassUsed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AuthzBreakGlassUsed(AuditLogEventAuthzBreakGlassUsedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AuthzBreakGlassUsed of(AuditLogEventAuthzBreakGlassUsedVariant data) {
            return new AuthzBreakGlassUsed(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "authz_break_glass_used";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventAuthzBreakGlassUsedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AuthzBreakGlassUsed that = (AuthzBreakGlassUsed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AuthzBreakGlassUsed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAuthzBreakGlassUsed(data);
        }
    }

    /** The {@code platform_admin_action} variant. */
    @JsonTypeName("platform_admin_action")
    public static final class PlatformAdminAction extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventPlatformAdminActionVariant data;

        private PlatformAdminAction() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public PlatformAdminAction(AuditLogEventPlatformAdminActionVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static PlatformAdminAction of(AuditLogEventPlatformAdminActionVariant data) {
            return new PlatformAdminAction(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "platform_admin_action";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventPlatformAdminActionVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            PlatformAdminAction that = (PlatformAdminAction) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "PlatformAdminAction{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPlatformAdminAction(data);
        }
    }

    /** The {@code runtime_security_alert} variant. */
    @JsonTypeName("runtime_security_alert")
    public static final class RuntimeSecurityAlert extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventRuntimeSecurityAlertVariant data;

        private RuntimeSecurityAlert() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public RuntimeSecurityAlert(AuditLogEventRuntimeSecurityAlertVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static RuntimeSecurityAlert of(AuditLogEventRuntimeSecurityAlertVariant data) {
            return new RuntimeSecurityAlert(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "runtime_security_alert";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventRuntimeSecurityAlertVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            RuntimeSecurityAlert that = (RuntimeSecurityAlert) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "RuntimeSecurityAlert{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRuntimeSecurityAlert(data);
        }
    }

    /** The {@code trino_query_completed} variant. */
    @JsonTypeName("trino_query_completed")
    public static final class TrinoQueryCompleted extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventTrinoQueryCompletedVariant data;

        private TrinoQueryCompleted() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public TrinoQueryCompleted(AuditLogEventTrinoQueryCompletedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static TrinoQueryCompleted of(AuditLogEventTrinoQueryCompletedVariant data) {
            return new TrinoQueryCompleted(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "trino_query_completed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventTrinoQueryCompletedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            TrinoQueryCompleted that = (TrinoQueryCompleted) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "TrinoQueryCompleted{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitTrinoQueryCompleted(data);
        }
    }

    /** The {@code workstation_agent_request} variant. */
    @JsonTypeName("workstation_agent_request")
    public static final class WorkstationAgentRequest extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventWorkstationAgentRequestVariant data;

        private WorkstationAgentRequest() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public WorkstationAgentRequest(AuditLogEventWorkstationAgentRequestVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static WorkstationAgentRequest of(AuditLogEventWorkstationAgentRequestVariant data) {
            return new WorkstationAgentRequest(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "workstation_agent_request";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventWorkstationAgentRequestVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            WorkstationAgentRequest that = (WorkstationAgentRequest) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "WorkstationAgentRequest{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitWorkstationAgentRequest(data);
        }
    }

    /** The {@code workstation_terminal_command} variant. */
    @JsonTypeName("workstation_terminal_command")
    public static final class WorkstationTerminalCommand extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventWorkstationTerminalCommandVariant data;

        private WorkstationTerminalCommand() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public WorkstationTerminalCommand(AuditLogEventWorkstationTerminalCommandVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static WorkstationTerminalCommand of(
                AuditLogEventWorkstationTerminalCommandVariant data) {
            return new WorkstationTerminalCommand(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "workstation_terminal_command";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventWorkstationTerminalCommandVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            WorkstationTerminalCommand that = (WorkstationTerminalCommand) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "WorkstationTerminalCommand{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitWorkstationTerminalCommand(data);
        }
    }

    /** The {@code workstation_preview_session} variant. */
    @JsonTypeName("workstation_preview_session")
    public static final class WorkstationPreviewSession extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventWorkstationPreviewSessionVariant data;

        private WorkstationPreviewSession() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public WorkstationPreviewSession(AuditLogEventWorkstationPreviewSessionVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static WorkstationPreviewSession of(
                AuditLogEventWorkstationPreviewSessionVariant data) {
            return new WorkstationPreviewSession(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "workstation_preview_session";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventWorkstationPreviewSessionVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            WorkstationPreviewSession that = (WorkstationPreviewSession) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "WorkstationPreviewSession{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitWorkstationPreviewSession(data);
        }
    }

    /** The {@code workstation_file_access} variant. */
    @JsonTypeName("workstation_file_access")
    public static final class WorkstationFileAccess extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventWorkstationFileAccessVariant data;

        private WorkstationFileAccess() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public WorkstationFileAccess(AuditLogEventWorkstationFileAccessVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static WorkstationFileAccess of(AuditLogEventWorkstationFileAccessVariant data) {
            return new WorkstationFileAccess(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "workstation_file_access";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventWorkstationFileAccessVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            WorkstationFileAccess that = (WorkstationFileAccess) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "WorkstationFileAccess{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitWorkstationFileAccess(data);
        }
    }

    /** The {@code managed_postgresql_import_created} variant. */
    @JsonTypeName("managed_postgresql_import_created")
    public static final class ManagedPostgresqlImportCreated extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventManagedPostgresqlImportCreatedVariant data;

        private ManagedPostgresqlImportCreated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ManagedPostgresqlImportCreated(
                AuditLogEventManagedPostgresqlImportCreatedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ManagedPostgresqlImportCreated of(
                AuditLogEventManagedPostgresqlImportCreatedVariant data) {
            return new ManagedPostgresqlImportCreated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "managed_postgresql_import_created";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventManagedPostgresqlImportCreatedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ManagedPostgresqlImportCreated that = (ManagedPostgresqlImportCreated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ManagedPostgresqlImportCreated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitManagedPostgresqlImportCreated(data);
        }
    }

    /** The {@code virtual_machine_console_session} variant. */
    @JsonTypeName("virtual_machine_console_session")
    public static final class VirtualMachineConsoleSession extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventVirtualMachineConsoleSessionVariant data;

        private VirtualMachineConsoleSession() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public VirtualMachineConsoleSession(AuditLogEventVirtualMachineConsoleSessionVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static VirtualMachineConsoleSession of(
                AuditLogEventVirtualMachineConsoleSessionVariant data) {
            return new VirtualMachineConsoleSession(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "virtual_machine_console_session";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventVirtualMachineConsoleSessionVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            VirtualMachineConsoleSession that = (VirtualMachineConsoleSession) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "VirtualMachineConsoleSession{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitVirtualMachineConsoleSession(data);
        }
    }

    /** The {@code container_app_image_synced} variant. */
    @JsonTypeName("container_app_image_synced")
    public static final class ContainerAppImageSynced extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventContainerAppImageSyncedVariant data;

        private ContainerAppImageSynced() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ContainerAppImageSynced(AuditLogEventContainerAppImageSyncedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ContainerAppImageSynced of(AuditLogEventContainerAppImageSyncedVariant data) {
            return new ContainerAppImageSynced(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "container_app_image_synced";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventContainerAppImageSyncedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ContainerAppImageSynced that = (ContainerAppImageSynced) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ContainerAppImageSynced{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitContainerAppImageSynced(data);
        }
    }

    /** The {@code object_storage_owner_key_revealed} variant. */
    @JsonTypeName("object_storage_owner_key_revealed")
    public static final class ObjectStorageOwnerKeyRevealed extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventObjectStorageOwnerKeyRevealedVariant data;

        private ObjectStorageOwnerKeyRevealed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ObjectStorageOwnerKeyRevealed(
                AuditLogEventObjectStorageOwnerKeyRevealedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ObjectStorageOwnerKeyRevealed of(
                AuditLogEventObjectStorageOwnerKeyRevealedVariant data) {
            return new ObjectStorageOwnerKeyRevealed(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "object_storage_owner_key_revealed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventObjectStorageOwnerKeyRevealedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ObjectStorageOwnerKeyRevealed that = (ObjectStorageOwnerKeyRevealed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ObjectStorageOwnerKeyRevealed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitObjectStorageOwnerKeyRevealed(data);
        }
    }

    /** The {@code object_storage_usage_collected} variant. */
    @JsonTypeName("object_storage_usage_collected")
    public static final class ObjectStorageUsageCollected extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventObjectStorageUsageCollectedVariant data;

        private ObjectStorageUsageCollected() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ObjectStorageUsageCollected(AuditLogEventObjectStorageUsageCollectedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ObjectStorageUsageCollected of(
                AuditLogEventObjectStorageUsageCollectedVariant data) {
            return new ObjectStorageUsageCollected(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "object_storage_usage_collected";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventObjectStorageUsageCollectedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ObjectStorageUsageCollected that = (ObjectStorageUsageCollected) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ObjectStorageUsageCollected{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitObjectStorageUsageCollected(data);
        }
    }

    /** The {@code object_storage_replicated} variant. */
    @JsonTypeName("object_storage_replicated")
    public static final class ObjectStorageReplicated extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventObjectStorageReplicatedVariant data;

        private ObjectStorageReplicated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ObjectStorageReplicated(AuditLogEventObjectStorageReplicatedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ObjectStorageReplicated of(AuditLogEventObjectStorageReplicatedVariant data) {
            return new ObjectStorageReplicated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "object_storage_replicated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventObjectStorageReplicatedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ObjectStorageReplicated that = (ObjectStorageReplicated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ObjectStorageReplicated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitObjectStorageReplicated(data);
        }
    }

    /** The {@code scm_credential_changed} variant. */
    @JsonTypeName("scm_credential_changed")
    public static final class ScmCredentialChanged extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventScmCredentialChangedVariant data;

        private ScmCredentialChanged() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ScmCredentialChanged(AuditLogEventScmCredentialChangedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ScmCredentialChanged of(AuditLogEventScmCredentialChangedVariant data) {
            return new ScmCredentialChanged(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "scm_credential_changed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventScmCredentialChangedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ScmCredentialChanged that = (ScmCredentialChanged) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ScmCredentialChanged{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitScmCredentialChanged(data);
        }
    }

    /** The {@code ai_agent_matrix_relogin_requested} variant. */
    @JsonTypeName("ai_agent_matrix_relogin_requested")
    public static final class AiAgentMatrixReloginRequested extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventAiAgentMatrixReloginRequestedVariant data;

        private AiAgentMatrixReloginRequested() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AiAgentMatrixReloginRequested(
                AuditLogEventAiAgentMatrixReloginRequestedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AiAgentMatrixReloginRequested of(
                AuditLogEventAiAgentMatrixReloginRequestedVariant data) {
            return new AiAgentMatrixReloginRequested(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "ai_agent_matrix_relogin_requested";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventAiAgentMatrixReloginRequestedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AiAgentMatrixReloginRequested that = (AiAgentMatrixReloginRequested) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AiAgentMatrixReloginRequested{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAiAgentMatrixReloginRequested(data);
        }
    }

    /** The {@code matrix_bot_relogin_requested} variant. */
    @JsonTypeName("matrix_bot_relogin_requested")
    public static final class MatrixBotReloginRequested extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventMatrixBotReloginRequestedVariant data;

        private MatrixBotReloginRequested() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public MatrixBotReloginRequested(AuditLogEventMatrixBotReloginRequestedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static MatrixBotReloginRequested of(
                AuditLogEventMatrixBotReloginRequestedVariant data) {
            return new MatrixBotReloginRequested(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "matrix_bot_relogin_requested";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventMatrixBotReloginRequestedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            MatrixBotReloginRequested that = (MatrixBotReloginRequested) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "MatrixBotReloginRequested{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitMatrixBotReloginRequested(data);
        }
    }

    /** The {@code volume_backup_workspace_accessed} variant. */
    @JsonTypeName("volume_backup_workspace_accessed")
    public static final class VolumeBackupWorkspaceAccessed extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventVolumeBackupWorkspaceAccessedVariant data;

        private VolumeBackupWorkspaceAccessed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public VolumeBackupWorkspaceAccessed(
                AuditLogEventVolumeBackupWorkspaceAccessedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static VolumeBackupWorkspaceAccessed of(
                AuditLogEventVolumeBackupWorkspaceAccessedVariant data) {
            return new VolumeBackupWorkspaceAccessed(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "volume_backup_workspace_accessed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventVolumeBackupWorkspaceAccessedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            VolumeBackupWorkspaceAccessed that = (VolumeBackupWorkspaceAccessed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "VolumeBackupWorkspaceAccessed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitVolumeBackupWorkspaceAccessed(data);
        }
    }

    /** The {@code volume_backup_action} variant. */
    @JsonTypeName("volume_backup_action")
    public static final class VolumeBackupAction extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventVolumeBackupActionVariant data;

        private VolumeBackupAction() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public VolumeBackupAction(AuditLogEventVolumeBackupActionVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static VolumeBackupAction of(AuditLogEventVolumeBackupActionVariant data) {
            return new VolumeBackupAction(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "volume_backup_action";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventVolumeBackupActionVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            VolumeBackupAction that = (VolumeBackupAction) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "VolumeBackupAction{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitVolumeBackupAction(data);
        }
    }

    /** The {@code service_link_created} variant. */
    @JsonTypeName("service_link_created")
    public static final class ServiceLinkCreated extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventServiceLinkCreatedVariant data;

        private ServiceLinkCreated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ServiceLinkCreated(AuditLogEventServiceLinkCreatedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ServiceLinkCreated of(AuditLogEventServiceLinkCreatedVariant data) {
            return new ServiceLinkCreated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "service_link_created";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventServiceLinkCreatedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ServiceLinkCreated that = (ServiceLinkCreated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ServiceLinkCreated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitServiceLinkCreated(data);
        }
    }

    /** The {@code service_link_deleted} variant. */
    @JsonTypeName("service_link_deleted")
    public static final class ServiceLinkDeleted extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventServiceLinkDeletedVariant data;

        private ServiceLinkDeleted() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ServiceLinkDeleted(AuditLogEventServiceLinkDeletedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ServiceLinkDeleted of(AuditLogEventServiceLinkDeletedVariant data) {
            return new ServiceLinkDeleted(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "service_link_deleted";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventServiceLinkDeletedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ServiceLinkDeleted that = (ServiceLinkDeleted) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ServiceLinkDeleted{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitServiceLinkDeleted(data);
        }
    }

    /** The {@code network_edge_cut} variant. */
    @JsonTypeName("network_edge_cut")
    public static final class NetworkEdgeCut extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventNetworkEdgeCutVariant data;

        private NetworkEdgeCut() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public NetworkEdgeCut(AuditLogEventNetworkEdgeCutVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static NetworkEdgeCut of(AuditLogEventNetworkEdgeCutVariant data) {
            return new NetworkEdgeCut(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "network_edge_cut";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventNetworkEdgeCutVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            NetworkEdgeCut that = (NetworkEdgeCut) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "NetworkEdgeCut{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitNetworkEdgeCut(data);
        }
    }

    /** The {@code network_edge_restored} variant. */
    @JsonTypeName("network_edge_restored")
    public static final class NetworkEdgeRestored extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventNetworkEdgeRestoredVariant data;

        private NetworkEdgeRestored() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public NetworkEdgeRestored(AuditLogEventNetworkEdgeRestoredVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static NetworkEdgeRestored of(AuditLogEventNetworkEdgeRestoredVariant data) {
            return new NetworkEdgeRestored(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "network_edge_restored";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventNetworkEdgeRestoredVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            NetworkEdgeRestored that = (NetworkEdgeRestored) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "NetworkEdgeRestored{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitNetworkEdgeRestored(data);
        }
    }

    /** The {@code volume_lifecycle} variant. */
    @JsonTypeName("volume_lifecycle")
    public static final class VolumeLifecycle extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventVolumeLifecycleVariant data;

        private VolumeLifecycle() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public VolumeLifecycle(AuditLogEventVolumeLifecycleVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static VolumeLifecycle of(AuditLogEventVolumeLifecycleVariant data) {
            return new VolumeLifecycle(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "volume_lifecycle";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventVolumeLifecycleVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            VolumeLifecycle that = (VolumeLifecycle) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "VolumeLifecycle{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitVolumeLifecycle(data);
        }
    }

    /** The {@code virtual_machine_change} variant. */
    @JsonTypeName("virtual_machine_change")
    public static final class VirtualMachineChange extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventVirtualMachineChangeVariant data;

        private VirtualMachineChange() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public VirtualMachineChange(AuditLogEventVirtualMachineChangeVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static VirtualMachineChange of(AuditLogEventVirtualMachineChangeVariant data) {
            return new VirtualMachineChange(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "virtual_machine_change";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventVirtualMachineChangeVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            VirtualMachineChange that = (VirtualMachineChange) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "VirtualMachineChange{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitVirtualMachineChange(data);
        }
    }

    /** The {@code archive_transfer} variant. */
    @JsonTypeName("archive_transfer")
    public static final class ArchiveTransfer extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventArchiveTransferVariant data;

        private ArchiveTransfer() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ArchiveTransfer(AuditLogEventArchiveTransferVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ArchiveTransfer of(AuditLogEventArchiveTransferVariant data) {
            return new ArchiveTransfer(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "archive_transfer";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventArchiveTransferVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ArchiveTransfer that = (ArchiveTransfer) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ArchiveTransfer{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitArchiveTransfer(data);
        }
    }

    /** The {@code bucket_objects_copy} variant. */
    @JsonTypeName("bucket_objects_copy")
    public static final class BucketObjectsCopy extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventBucketObjectsCopyVariant data;

        private BucketObjectsCopy() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public BucketObjectsCopy(AuditLogEventBucketObjectsCopyVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static BucketObjectsCopy of(AuditLogEventBucketObjectsCopyVariant data) {
            return new BucketObjectsCopy(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "bucket_objects_copy";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventBucketObjectsCopyVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            BucketObjectsCopy that = (BucketObjectsCopy) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "BucketObjectsCopy{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitBucketObjectsCopy(data);
        }
    }

    /** The {@code bucket_objects_move} variant. */
    @JsonTypeName("bucket_objects_move")
    public static final class BucketObjectsMove extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventBucketObjectsMoveVariant data;

        private BucketObjectsMove() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public BucketObjectsMove(AuditLogEventBucketObjectsMoveVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static BucketObjectsMove of(AuditLogEventBucketObjectsMoveVariant data) {
            return new BucketObjectsMove(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "bucket_objects_move";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventBucketObjectsMoveVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            BucketObjectsMove that = (BucketObjectsMove) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "BucketObjectsMove{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitBucketObjectsMove(data);
        }
    }

    /** The {@code port_forward} variant. */
    @JsonTypeName("port_forward")
    public static final class PortForward extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventPortForwardVariant data;

        private PortForward() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public PortForward(AuditLogEventPortForwardVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static PortForward of(AuditLogEventPortForwardVariant data) {
            return new PortForward(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "port_forward";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventPortForwardVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            PortForward that = (PortForward) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "PortForward{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPortForward(data);
        }
    }

    /** The {@code platform_uplink_event} variant. */
    @JsonTypeName("platform_uplink_event")
    public static final class PlatformUplinkEvent extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventPlatformUplinkEventVariant data;

        private PlatformUplinkEvent() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public PlatformUplinkEvent(AuditLogEventPlatformUplinkEventVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static PlatformUplinkEvent of(AuditLogEventPlatformUplinkEventVariant data) {
            return new PlatformUplinkEvent(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "platform_uplink_event";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventPlatformUplinkEventVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            PlatformUplinkEvent that = (PlatformUplinkEvent) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "PlatformUplinkEvent{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPlatformUplinkEvent(data);
        }
    }

    /** The {@code service_account_credentials_issued} variant. */
    @JsonTypeName("service_account_credentials_issued")
    public static final class ServiceAccountCredentialsIssued extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventServiceAccountCredentialsIssuedVariant data;

        private ServiceAccountCredentialsIssued() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ServiceAccountCredentialsIssued(
                AuditLogEventServiceAccountCredentialsIssuedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ServiceAccountCredentialsIssued of(
                AuditLogEventServiceAccountCredentialsIssuedVariant data) {
            return new ServiceAccountCredentialsIssued(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "service_account_credentials_issued";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventServiceAccountCredentialsIssuedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ServiceAccountCredentialsIssued that = (ServiceAccountCredentialsIssued) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ServiceAccountCredentialsIssued{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitServiceAccountCredentialsIssued(data);
        }
    }

    /** The {@code kafka_data_plane} variant. */
    @JsonTypeName("kafka_data_plane")
    public static final class KafkaDataPlane extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventKafkaDataPlaneVariant data;

        private KafkaDataPlane() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public KafkaDataPlane(AuditLogEventKafkaDataPlaneVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static KafkaDataPlane of(AuditLogEventKafkaDataPlaneVariant data) {
            return new KafkaDataPlane(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "kafka_data_plane";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventKafkaDataPlaneVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            KafkaDataPlane that = (KafkaDataPlane) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "KafkaDataPlane{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitKafkaDataPlane(data);
        }
    }

    /** The {@code red_team_repository_registered} variant. */
    @JsonTypeName("red_team_repository_registered")
    public static final class RedTeamRepositoryRegistered extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventRedTeamRepositoryRegisteredVariant data;

        private RedTeamRepositoryRegistered() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public RedTeamRepositoryRegistered(AuditLogEventRedTeamRepositoryRegisteredVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static RedTeamRepositoryRegistered of(
                AuditLogEventRedTeamRepositoryRegisteredVariant data) {
            return new RedTeamRepositoryRegistered(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "red_team_repository_registered";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventRedTeamRepositoryRegisteredVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            RedTeamRepositoryRegistered that = (RedTeamRepositoryRegistered) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "RedTeamRepositoryRegistered{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRedTeamRepositoryRegistered(data);
        }
    }

    /** The {@code red_team_run_requested} variant. */
    @JsonTypeName("red_team_run_requested")
    public static final class RedTeamRunRequested extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventRedTeamRunRequestedVariant data;

        private RedTeamRunRequested() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public RedTeamRunRequested(AuditLogEventRedTeamRunRequestedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static RedTeamRunRequested of(AuditLogEventRedTeamRunRequestedVariant data) {
            return new RedTeamRunRequested(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "red_team_run_requested";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventRedTeamRunRequestedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            RedTeamRunRequested that = (RedTeamRunRequested) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "RedTeamRunRequested{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRedTeamRunRequested(data);
        }
    }

    /** The {@code red_team_run_cancelled} variant. */
    @JsonTypeName("red_team_run_cancelled")
    public static final class RedTeamRunCancelled extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventRedTeamRunCancelledVariant data;

        private RedTeamRunCancelled() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public RedTeamRunCancelled(AuditLogEventRedTeamRunCancelledVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static RedTeamRunCancelled of(AuditLogEventRedTeamRunCancelledVariant data) {
            return new RedTeamRunCancelled(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "red_team_run_cancelled";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventRedTeamRunCancelledVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            RedTeamRunCancelled that = (RedTeamRunCancelled) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "RedTeamRunCancelled{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRedTeamRunCancelled(data);
        }
    }

    /** The {@code red_team_finding_triaged} variant. */
    @JsonTypeName("red_team_finding_triaged")
    public static final class RedTeamFindingTriaged extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventRedTeamFindingTriagedVariant data;

        private RedTeamFindingTriaged() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public RedTeamFindingTriaged(AuditLogEventRedTeamFindingTriagedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static RedTeamFindingTriaged of(AuditLogEventRedTeamFindingTriagedVariant data) {
            return new RedTeamFindingTriaged(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "red_team_finding_triaged";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventRedTeamFindingTriagedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            RedTeamFindingTriaged that = (RedTeamFindingTriaged) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "RedTeamFindingTriaged{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRedTeamFindingTriaged(data);
        }
    }

    /** The {@code red_team_findings_exported} variant. */
    @JsonTypeName("red_team_findings_exported")
    public static final class RedTeamFindingsExported extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventRedTeamFindingsExportedVariant data;

        private RedTeamFindingsExported() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public RedTeamFindingsExported(AuditLogEventRedTeamFindingsExportedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static RedTeamFindingsExported of(AuditLogEventRedTeamFindingsExportedVariant data) {
            return new RedTeamFindingsExported(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "red_team_findings_exported";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventRedTeamFindingsExportedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            RedTeamFindingsExported that = (RedTeamFindingsExported) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "RedTeamFindingsExported{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRedTeamFindingsExported(data);
        }
    }

    /** The {@code red_team_finding_handed_off} variant. */
    @JsonTypeName("red_team_finding_handed_off")
    public static final class RedTeamFindingHandedOff extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventRedTeamFindingHandedOffVariant data;

        private RedTeamFindingHandedOff() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public RedTeamFindingHandedOff(AuditLogEventRedTeamFindingHandedOffVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static RedTeamFindingHandedOff of(AuditLogEventRedTeamFindingHandedOffVariant data) {
            return new RedTeamFindingHandedOff(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "red_team_finding_handed_off";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventRedTeamFindingHandedOffVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            RedTeamFindingHandedOff that = (RedTeamFindingHandedOff) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "RedTeamFindingHandedOff{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRedTeamFindingHandedOff(data);
        }
    }

    /** The {@code red_team_settings_changed} variant. */
    @JsonTypeName("red_team_settings_changed")
    public static final class RedTeamSettingsChanged extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventRedTeamSettingsChangedVariant data;

        private RedTeamSettingsChanged() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public RedTeamSettingsChanged(AuditLogEventRedTeamSettingsChangedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static RedTeamSettingsChanged of(AuditLogEventRedTeamSettingsChangedVariant data) {
            return new RedTeamSettingsChanged(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "red_team_settings_changed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventRedTeamSettingsChangedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            RedTeamSettingsChanged that = (RedTeamSettingsChanged) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "RedTeamSettingsChanged{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRedTeamSettingsChanged(data);
        }
    }

    /** The {@code red_team_schedule_disabled} variant. */
    @JsonTypeName("red_team_schedule_disabled")
    public static final class RedTeamScheduleDisabled extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventRedTeamScheduleDisabledVariant data;

        private RedTeamScheduleDisabled() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public RedTeamScheduleDisabled(AuditLogEventRedTeamScheduleDisabledVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static RedTeamScheduleDisabled of(AuditLogEventRedTeamScheduleDisabledVariant data) {
            return new RedTeamScheduleDisabled(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "red_team_schedule_disabled";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventRedTeamScheduleDisabledVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            RedTeamScheduleDisabled that = (RedTeamScheduleDisabled) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "RedTeamScheduleDisabled{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRedTeamScheduleDisabled(data);
        }
    }

    /** The {@code manifests_applied} variant. */
    @JsonTypeName("manifests_applied")
    public static final class ManifestsApplied extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventManifestsAppliedVariant data;

        private ManifestsApplied() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ManifestsApplied(AuditLogEventManifestsAppliedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ManifestsApplied of(AuditLogEventManifestsAppliedVariant data) {
            return new ManifestsApplied(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "manifests_applied";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventManifestsAppliedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ManifestsApplied that = (ManifestsApplied) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ManifestsApplied{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitManifestsApplied(data);
        }
    }

    /** The {@code helm_conversion_repository_registered} variant. */
    @JsonTypeName("helm_conversion_repository_registered")
    public static final class HelmConversionRepositoryRegistered extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventHelmConversionRepositoryRegisteredVariant data;

        private HelmConversionRepositoryRegistered() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public HelmConversionRepositoryRegistered(
                AuditLogEventHelmConversionRepositoryRegisteredVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static HelmConversionRepositoryRegistered of(
                AuditLogEventHelmConversionRepositoryRegisteredVariant data) {
            return new HelmConversionRepositoryRegistered(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "helm_conversion_repository_registered";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventHelmConversionRepositoryRegisteredVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            HelmConversionRepositoryRegistered that = (HelmConversionRepositoryRegistered) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "HelmConversionRepositoryRegistered{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitHelmConversionRepositoryRegistered(data);
        }
    }

    /** The {@code helm_conversion_repository_deleted} variant. */
    @JsonTypeName("helm_conversion_repository_deleted")
    public static final class HelmConversionRepositoryDeleted extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventHelmConversionRepositoryDeletedVariant data;

        private HelmConversionRepositoryDeleted() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public HelmConversionRepositoryDeleted(
                AuditLogEventHelmConversionRepositoryDeletedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static HelmConversionRepositoryDeleted of(
                AuditLogEventHelmConversionRepositoryDeletedVariant data) {
            return new HelmConversionRepositoryDeleted(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "helm_conversion_repository_deleted";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventHelmConversionRepositoryDeletedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            HelmConversionRepositoryDeleted that = (HelmConversionRepositoryDeleted) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "HelmConversionRepositoryDeleted{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitHelmConversionRepositoryDeleted(data);
        }
    }

    /** The {@code helm_conversion_pull_requests_consent} variant. */
    @JsonTypeName("helm_conversion_pull_requests_consent")
    public static final class HelmConversionPullRequestsConsent extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventHelmConversionPullRequestsConsentVariant data;

        private HelmConversionPullRequestsConsent() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public HelmConversionPullRequestsConsent(
                AuditLogEventHelmConversionPullRequestsConsentVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static HelmConversionPullRequestsConsent of(
                AuditLogEventHelmConversionPullRequestsConsentVariant data) {
            return new HelmConversionPullRequestsConsent(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "helm_conversion_pull_requests_consent";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventHelmConversionPullRequestsConsentVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            HelmConversionPullRequestsConsent that = (HelmConversionPullRequestsConsent) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "HelmConversionPullRequestsConsent{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitHelmConversionPullRequestsConsent(data);
        }
    }

    /** The {@code helm_conversion_settings_updated} variant. */
    @JsonTypeName("helm_conversion_settings_updated")
    public static final class HelmConversionSettingsUpdated extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventHelmConversionSettingsUpdatedVariant data;

        private HelmConversionSettingsUpdated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public HelmConversionSettingsUpdated(
                AuditLogEventHelmConversionSettingsUpdatedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static HelmConversionSettingsUpdated of(
                AuditLogEventHelmConversionSettingsUpdatedVariant data) {
            return new HelmConversionSettingsUpdated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "helm_conversion_settings_updated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventHelmConversionSettingsUpdatedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            HelmConversionSettingsUpdated that = (HelmConversionSettingsUpdated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "HelmConversionSettingsUpdated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitHelmConversionSettingsUpdated(data);
        }
    }

    /** The {@code helm_conversion_run_started} variant. */
    @JsonTypeName("helm_conversion_run_started")
    public static final class HelmConversionRunStarted extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventHelmConversionRunStartedVariant data;

        private HelmConversionRunStarted() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public HelmConversionRunStarted(AuditLogEventHelmConversionRunStartedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static HelmConversionRunStarted of(
                AuditLogEventHelmConversionRunStartedVariant data) {
            return new HelmConversionRunStarted(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "helm_conversion_run_started";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventHelmConversionRunStartedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            HelmConversionRunStarted that = (HelmConversionRunStarted) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "HelmConversionRunStarted{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitHelmConversionRunStarted(data);
        }
    }

    /** The {@code helm_conversion_run_cancelled} variant. */
    @JsonTypeName("helm_conversion_run_cancelled")
    public static final class HelmConversionRunCancelled extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventHelmConversionRunCancelledVariant data;

        private HelmConversionRunCancelled() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public HelmConversionRunCancelled(AuditLogEventHelmConversionRunCancelledVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static HelmConversionRunCancelled of(
                AuditLogEventHelmConversionRunCancelledVariant data) {
            return new HelmConversionRunCancelled(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "helm_conversion_run_cancelled";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventHelmConversionRunCancelledVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            HelmConversionRunCancelled that = (HelmConversionRunCancelled) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "HelmConversionRunCancelled{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitHelmConversionRunCancelled(data);
        }
    }

    /** The {@code helm_conversion_delivery_attempted} variant. */
    @JsonTypeName("helm_conversion_delivery_attempted")
    public static final class HelmConversionDeliveryAttempted extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventHelmConversionDeliveryAttemptedVariant data;

        private HelmConversionDeliveryAttempted() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public HelmConversionDeliveryAttempted(
                AuditLogEventHelmConversionDeliveryAttemptedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static HelmConversionDeliveryAttempted of(
                AuditLogEventHelmConversionDeliveryAttemptedVariant data) {
            return new HelmConversionDeliveryAttempted(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "helm_conversion_delivery_attempted";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventHelmConversionDeliveryAttemptedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            HelmConversionDeliveryAttempted that = (HelmConversionDeliveryAttempted) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "HelmConversionDeliveryAttempted{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitHelmConversionDeliveryAttempted(data);
        }
    }

    /** The {@code helm_conversion_branch_pushed} variant. */
    @JsonTypeName("helm_conversion_branch_pushed")
    public static final class HelmConversionBranchPushed extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventHelmConversionBranchPushedVariant data;

        private HelmConversionBranchPushed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public HelmConversionBranchPushed(AuditLogEventHelmConversionBranchPushedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static HelmConversionBranchPushed of(
                AuditLogEventHelmConversionBranchPushedVariant data) {
            return new HelmConversionBranchPushed(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "helm_conversion_branch_pushed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventHelmConversionBranchPushedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            HelmConversionBranchPushed that = (HelmConversionBranchPushed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "HelmConversionBranchPushed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitHelmConversionBranchPushed(data);
        }
    }

    /** The {@code helm_conversion_pull_request_opened} variant. */
    @JsonTypeName("helm_conversion_pull_request_opened")
    public static final class HelmConversionPullRequestOpened extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventHelmConversionPullRequestOpenedVariant data;

        private HelmConversionPullRequestOpened() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public HelmConversionPullRequestOpened(
                AuditLogEventHelmConversionPullRequestOpenedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static HelmConversionPullRequestOpened of(
                AuditLogEventHelmConversionPullRequestOpenedVariant data) {
            return new HelmConversionPullRequestOpened(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "helm_conversion_pull_request_opened";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventHelmConversionPullRequestOpenedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            HelmConversionPullRequestOpened that = (HelmConversionPullRequestOpened) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "HelmConversionPullRequestOpened{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitHelmConversionPullRequestOpened(data);
        }
    }

    /** The {@code helm_conversion_delivery_failed} variant. */
    @JsonTypeName("helm_conversion_delivery_failed")
    public static final class HelmConversionDeliveryFailed extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventHelmConversionDeliveryFailedVariant data;

        private HelmConversionDeliveryFailed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public HelmConversionDeliveryFailed(AuditLogEventHelmConversionDeliveryFailedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static HelmConversionDeliveryFailed of(
                AuditLogEventHelmConversionDeliveryFailedVariant data) {
            return new HelmConversionDeliveryFailed(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "helm_conversion_delivery_failed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventHelmConversionDeliveryFailedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            HelmConversionDeliveryFailed that = (HelmConversionDeliveryFailed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "HelmConversionDeliveryFailed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitHelmConversionDeliveryFailed(data);
        }
    }

    /** The {@code bucket_created} variant. */
    @JsonTypeName("bucket_created")
    public static final class BucketCreated extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventBucketCreatedVariant data;

        private BucketCreated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public BucketCreated(AuditLogEventBucketCreatedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static BucketCreated of(AuditLogEventBucketCreatedVariant data) {
            return new BucketCreated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "bucket_created";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventBucketCreatedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            BucketCreated that = (BucketCreated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "BucketCreated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitBucketCreated(data);
        }
    }

    /** The {@code bucket_object_lock_updated} variant. */
    @JsonTypeName("bucket_object_lock_updated")
    public static final class BucketObjectLockUpdated extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventBucketObjectLockUpdatedVariant data;

        private BucketObjectLockUpdated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public BucketObjectLockUpdated(AuditLogEventBucketObjectLockUpdatedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static BucketObjectLockUpdated of(AuditLogEventBucketObjectLockUpdatedVariant data) {
            return new BucketObjectLockUpdated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "bucket_object_lock_updated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventBucketObjectLockUpdatedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            BucketObjectLockUpdated that = (BucketObjectLockUpdated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "BucketObjectLockUpdated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitBucketObjectLockUpdated(data);
        }
    }

    /** The {@code bucket_lifecycle_updated} variant. */
    @JsonTypeName("bucket_lifecycle_updated")
    public static final class BucketLifecycleUpdated extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventBucketLifecycleUpdatedVariant data;

        private BucketLifecycleUpdated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public BucketLifecycleUpdated(AuditLogEventBucketLifecycleUpdatedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static BucketLifecycleUpdated of(AuditLogEventBucketLifecycleUpdatedVariant data) {
            return new BucketLifecycleUpdated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "bucket_lifecycle_updated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventBucketLifecycleUpdatedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            BucketLifecycleUpdated that = (BucketLifecycleUpdated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "BucketLifecycleUpdated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitBucketLifecycleUpdated(data);
        }
    }

    /** The {@code sftp_exposure_changed} variant. */
    @JsonTypeName("sftp_exposure_changed")
    public static final class SftpExposureChanged extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventSftpExposureChangedVariant data;

        private SftpExposureChanged() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SftpExposureChanged(AuditLogEventSftpExposureChangedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SftpExposureChanged of(AuditLogEventSftpExposureChangedVariant data) {
            return new SftpExposureChanged(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "sftp_exposure_changed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventSftpExposureChangedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SftpExposureChanged that = (SftpExposureChanged) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SftpExposureChanged{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSftpExposureChanged(data);
        }
    }

    /** The {@code sftp_account_created} variant. */
    @JsonTypeName("sftp_account_created")
    public static final class SftpAccountCreated extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventSftpAccountCreatedVariant data;

        private SftpAccountCreated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SftpAccountCreated(AuditLogEventSftpAccountCreatedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SftpAccountCreated of(AuditLogEventSftpAccountCreatedVariant data) {
            return new SftpAccountCreated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "sftp_account_created";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventSftpAccountCreatedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SftpAccountCreated that = (SftpAccountCreated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SftpAccountCreated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSftpAccountCreated(data);
        }
    }

    /** The {@code sftp_account_deleted} variant. */
    @JsonTypeName("sftp_account_deleted")
    public static final class SftpAccountDeleted extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventSftpAccountDeletedVariant data;

        private SftpAccountDeleted() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SftpAccountDeleted(AuditLogEventSftpAccountDeletedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SftpAccountDeleted of(AuditLogEventSftpAccountDeletedVariant data) {
            return new SftpAccountDeleted(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "sftp_account_deleted";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventSftpAccountDeletedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SftpAccountDeleted that = (SftpAccountDeleted) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SftpAccountDeleted{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSftpAccountDeleted(data);
        }
    }

    /** The {@code sftp_account_updated} variant. */
    @JsonTypeName("sftp_account_updated")
    public static final class SftpAccountUpdated extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventSftpAccountUpdatedVariant data;

        private SftpAccountUpdated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SftpAccountUpdated(AuditLogEventSftpAccountUpdatedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SftpAccountUpdated of(AuditLogEventSftpAccountUpdatedVariant data) {
            return new SftpAccountUpdated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "sftp_account_updated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventSftpAccountUpdatedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SftpAccountUpdated that = (SftpAccountUpdated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SftpAccountUpdated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSftpAccountUpdated(data);
        }
    }

    /** The {@code sftp_key_added} variant. */
    @JsonTypeName("sftp_key_added")
    public static final class SftpKeyAdded extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventSftpKeyAddedVariant data;

        private SftpKeyAdded() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SftpKeyAdded(AuditLogEventSftpKeyAddedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SftpKeyAdded of(AuditLogEventSftpKeyAddedVariant data) {
            return new SftpKeyAdded(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "sftp_key_added";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventSftpKeyAddedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SftpKeyAdded that = (SftpKeyAdded) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SftpKeyAdded{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSftpKeyAdded(data);
        }
    }

    /** The {@code sftp_key_revoked} variant. */
    @JsonTypeName("sftp_key_revoked")
    public static final class SftpKeyRevoked extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventSftpKeyRevokedVariant data;

        private SftpKeyRevoked() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SftpKeyRevoked(AuditLogEventSftpKeyRevokedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SftpKeyRevoked of(AuditLogEventSftpKeyRevokedVariant data) {
            return new SftpKeyRevoked(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "sftp_key_revoked";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventSftpKeyRevokedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SftpKeyRevoked that = (SftpKeyRevoked) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SftpKeyRevoked{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSftpKeyRevoked(data);
        }
    }

    /** The {@code managed_postgresql_identity_login_enrolled} variant. */
    @JsonTypeName("managed_postgresql_identity_login_enrolled")
    public static final class ManagedPostgresqlIdentityLoginEnrolled extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant data;

        private ManagedPostgresqlIdentityLoginEnrolled() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ManagedPostgresqlIdentityLoginEnrolled(
                AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ManagedPostgresqlIdentityLoginEnrolled of(
                AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant data) {
            return new ManagedPostgresqlIdentityLoginEnrolled(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "managed_postgresql_identity_login_enrolled";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ManagedPostgresqlIdentityLoginEnrolled that =
                    (ManagedPostgresqlIdentityLoginEnrolled) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ManagedPostgresqlIdentityLoginEnrolled{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitManagedPostgresqlIdentityLoginEnrolled(data);
        }
    }

    /** The {@code managed_postgresql_identity_login_unenrolled} variant. */
    @JsonTypeName("managed_postgresql_identity_login_unenrolled")
    public static final class ManagedPostgresqlIdentityLoginUnenrolled extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant data;

        private ManagedPostgresqlIdentityLoginUnenrolled() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ManagedPostgresqlIdentityLoginUnenrolled(
                AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ManagedPostgresqlIdentityLoginUnenrolled of(
                AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant data) {
            return new ManagedPostgresqlIdentityLoginUnenrolled(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "managed_postgresql_identity_login_unenrolled";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ManagedPostgresqlIdentityLoginUnenrolled that =
                    (ManagedPostgresqlIdentityLoginUnenrolled) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ManagedPostgresqlIdentityLoginUnenrolled{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitManagedPostgresqlIdentityLoginUnenrolled(data);
        }
    }

    /** The {@code managed_postgresql_identity_role_password_cleared} variant. */
    @JsonTypeName("managed_postgresql_identity_role_password_cleared")
    public static final class ManagedPostgresqlIdentityRolePasswordCleared extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant data;

        private ManagedPostgresqlIdentityRolePasswordCleared() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ManagedPostgresqlIdentityRolePasswordCleared(
                AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ManagedPostgresqlIdentityRolePasswordCleared of(
                AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant data) {
            return new ManagedPostgresqlIdentityRolePasswordCleared(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "managed_postgresql_identity_role_password_cleared";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ManagedPostgresqlIdentityRolePasswordCleared that =
                    (ManagedPostgresqlIdentityRolePasswordCleared) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ManagedPostgresqlIdentityRolePasswordCleared{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitManagedPostgresqlIdentityRolePasswordCleared(data);
        }
    }

    /** The {@code managed_postgresql_temporary_password_issued} variant. */
    @JsonTypeName("managed_postgresql_temporary_password_issued")
    public static final class ManagedPostgresqlTemporaryPasswordIssued extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant data;

        private ManagedPostgresqlTemporaryPasswordIssued() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ManagedPostgresqlTemporaryPasswordIssued(
                AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ManagedPostgresqlTemporaryPasswordIssued of(
                AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant data) {
            return new ManagedPostgresqlTemporaryPasswordIssued(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "managed_postgresql_temporary_password_issued";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ManagedPostgresqlTemporaryPasswordIssued that =
                    (ManagedPostgresqlTemporaryPasswordIssued) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ManagedPostgresqlTemporaryPasswordIssued{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitManagedPostgresqlTemporaryPasswordIssued(data);
        }
    }

    /** The {@code managed_postgresql_temporary_password_revoked} variant. */
    @JsonTypeName("managed_postgresql_temporary_password_revoked")
    public static final class ManagedPostgresqlTemporaryPasswordRevoked extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant data;

        private ManagedPostgresqlTemporaryPasswordRevoked() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ManagedPostgresqlTemporaryPasswordRevoked(
                AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ManagedPostgresqlTemporaryPasswordRevoked of(
                AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant data) {
            return new ManagedPostgresqlTemporaryPasswordRevoked(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "managed_postgresql_temporary_password_revoked";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ManagedPostgresqlTemporaryPasswordRevoked that =
                    (ManagedPostgresqlTemporaryPasswordRevoked) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ManagedPostgresqlTemporaryPasswordRevoked{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitManagedPostgresqlTemporaryPasswordRevoked(data);
        }
    }

    /** The {@code yggdrasil_process} variant. */
    @JsonTypeName("yggdrasil_process")
    public static final class YggdrasilProcess extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventYggdrasilProcessVariant data;

        private YggdrasilProcess() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public YggdrasilProcess(AuditLogEventYggdrasilProcessVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static YggdrasilProcess of(AuditLogEventYggdrasilProcessVariant data) {
            return new YggdrasilProcess(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "yggdrasil_process";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventYggdrasilProcessVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            YggdrasilProcess that = (YggdrasilProcess) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "YggdrasilProcess{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitYggdrasilProcess(data);
        }
    }

    /** The {@code virtual_desktop_session} variant. */
    @JsonTypeName("virtual_desktop_session")
    public static final class VirtualDesktopSession extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventVirtualDesktopSessionVariant data;

        private VirtualDesktopSession() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public VirtualDesktopSession(AuditLogEventVirtualDesktopSessionVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static VirtualDesktopSession of(AuditLogEventVirtualDesktopSessionVariant data) {
            return new VirtualDesktopSession(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "virtual_desktop_session";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventVirtualDesktopSessionVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            VirtualDesktopSession that = (VirtualDesktopSession) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "VirtualDesktopSession{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitVirtualDesktopSession(data);
        }
    }

    /** The {@code virtual_desktop_transport} variant. */
    @JsonTypeName("virtual_desktop_transport")
    public static final class VirtualDesktopTransport extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventVirtualDesktopTransportVariant data;

        private VirtualDesktopTransport() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public VirtualDesktopTransport(AuditLogEventVirtualDesktopTransportVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static VirtualDesktopTransport of(AuditLogEventVirtualDesktopTransportVariant data) {
            return new VirtualDesktopTransport(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "virtual_desktop_transport";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventVirtualDesktopTransportVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            VirtualDesktopTransport that = (VirtualDesktopTransport) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "VirtualDesktopTransport{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitVirtualDesktopTransport(data);
        }
    }

    /** The {@code virtual_desktop_channel_rules} variant. */
    @JsonTypeName("virtual_desktop_channel_rules")
    public static final class VirtualDesktopChannelRules extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventVirtualDesktopChannelRulesVariant data;

        private VirtualDesktopChannelRules() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public VirtualDesktopChannelRules(AuditLogEventVirtualDesktopChannelRulesVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static VirtualDesktopChannelRules of(
                AuditLogEventVirtualDesktopChannelRulesVariant data) {
            return new VirtualDesktopChannelRules(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "virtual_desktop_channel_rules";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventVirtualDesktopChannelRulesVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            VirtualDesktopChannelRules that = (VirtualDesktopChannelRules) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "VirtualDesktopChannelRules{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitVirtualDesktopChannelRules(data);
        }
    }

    /** The {@code virtual_desktop_channel} variant. */
    @JsonTypeName("virtual_desktop_channel")
    public static final class VirtualDesktopChannel extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventVirtualDesktopChannelVariant data;

        private VirtualDesktopChannel() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public VirtualDesktopChannel(AuditLogEventVirtualDesktopChannelVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static VirtualDesktopChannel of(AuditLogEventVirtualDesktopChannelVariant data) {
            return new VirtualDesktopChannel(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "virtual_desktop_channel";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventVirtualDesktopChannelVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            VirtualDesktopChannel that = (VirtualDesktopChannel) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "VirtualDesktopChannel{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitVirtualDesktopChannel(data);
        }
    }

    /** The {@code access_request_created} variant. */
    @JsonTypeName("access_request_created")
    public static final class AccessRequestCreated extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventAccessRequestCreatedVariant data;

        private AccessRequestCreated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AccessRequestCreated(AuditLogEventAccessRequestCreatedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AccessRequestCreated of(AuditLogEventAccessRequestCreatedVariant data) {
            return new AccessRequestCreated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "access_request_created";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventAccessRequestCreatedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AccessRequestCreated that = (AccessRequestCreated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AccessRequestCreated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAccessRequestCreated(data);
        }
    }

    /** The {@code access_request_approved} variant. */
    @JsonTypeName("access_request_approved")
    public static final class AccessRequestApproved extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventAccessRequestApprovedVariant data;

        private AccessRequestApproved() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AccessRequestApproved(AuditLogEventAccessRequestApprovedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AccessRequestApproved of(AuditLogEventAccessRequestApprovedVariant data) {
            return new AccessRequestApproved(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "access_request_approved";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventAccessRequestApprovedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AccessRequestApproved that = (AccessRequestApproved) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AccessRequestApproved{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAccessRequestApproved(data);
        }
    }

    /** The {@code access_request_approval_invalidated} variant. */
    @JsonTypeName("access_request_approval_invalidated")
    public static final class AccessRequestApprovalInvalidated extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventAccessRequestApprovalInvalidatedVariant data;

        private AccessRequestApprovalInvalidated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AccessRequestApprovalInvalidated(
                AuditLogEventAccessRequestApprovalInvalidatedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AccessRequestApprovalInvalidated of(
                AuditLogEventAccessRequestApprovalInvalidatedVariant data) {
            return new AccessRequestApprovalInvalidated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "access_request_approval_invalidated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventAccessRequestApprovalInvalidatedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AccessRequestApprovalInvalidated that = (AccessRequestApprovalInvalidated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AccessRequestApprovalInvalidated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAccessRequestApprovalInvalidated(data);
        }
    }

    /** The {@code access_request_narrowed} variant. */
    @JsonTypeName("access_request_narrowed")
    public static final class AccessRequestNarrowed extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventAccessRequestNarrowedVariant data;

        private AccessRequestNarrowed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AccessRequestNarrowed(AuditLogEventAccessRequestNarrowedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AccessRequestNarrowed of(AuditLogEventAccessRequestNarrowedVariant data) {
            return new AccessRequestNarrowed(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "access_request_narrowed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventAccessRequestNarrowedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AccessRequestNarrowed that = (AccessRequestNarrowed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AccessRequestNarrowed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAccessRequestNarrowed(data);
        }
    }

    /** The {@code access_request_rejected} variant. */
    @JsonTypeName("access_request_rejected")
    public static final class AccessRequestRejected extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventAccessRequestRejectedVariant data;

        private AccessRequestRejected() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AccessRequestRejected(AuditLogEventAccessRequestRejectedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AccessRequestRejected of(AuditLogEventAccessRequestRejectedVariant data) {
            return new AccessRequestRejected(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "access_request_rejected";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventAccessRequestRejectedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AccessRequestRejected that = (AccessRequestRejected) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AccessRequestRejected{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAccessRequestRejected(data);
        }
    }

    /** The {@code access_request_cancelled} variant. */
    @JsonTypeName("access_request_cancelled")
    public static final class AccessRequestCancelled extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventAccessRequestCancelledVariant data;

        private AccessRequestCancelled() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AccessRequestCancelled(AuditLogEventAccessRequestCancelledVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AccessRequestCancelled of(AuditLogEventAccessRequestCancelledVariant data) {
            return new AccessRequestCancelled(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "access_request_cancelled";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventAccessRequestCancelledVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AccessRequestCancelled that = (AccessRequestCancelled) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AccessRequestCancelled{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAccessRequestCancelled(data);
        }
    }

    /** The {@code access_request_replaced} variant. */
    @JsonTypeName("access_request_replaced")
    public static final class AccessRequestReplaced extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventAccessRequestReplacedVariant data;

        private AccessRequestReplaced() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AccessRequestReplaced(AuditLogEventAccessRequestReplacedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AccessRequestReplaced of(AuditLogEventAccessRequestReplacedVariant data) {
            return new AccessRequestReplaced(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "access_request_replaced";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventAccessRequestReplacedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AccessRequestReplaced that = (AccessRequestReplaced) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AccessRequestReplaced{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAccessRequestReplaced(data);
        }
    }

    /** The {@code access_relinquished} variant. */
    @JsonTypeName("access_relinquished")
    public static final class AccessRelinquished extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventAccessRelinquishedVariant data;

        private AccessRelinquished() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AccessRelinquished(AuditLogEventAccessRelinquishedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AccessRelinquished of(AuditLogEventAccessRelinquishedVariant data) {
            return new AccessRelinquished(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "access_relinquished";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventAccessRelinquishedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AccessRelinquished that = (AccessRelinquished) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AccessRelinquished{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAccessRelinquished(data);
        }
    }

    /** The {@code access_request_expired} variant. */
    @JsonTypeName("access_request_expired")
    public static final class AccessRequestExpired extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventAccessRequestExpiredVariant data;

        private AccessRequestExpired() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AccessRequestExpired(AuditLogEventAccessRequestExpiredVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AccessRequestExpired of(AuditLogEventAccessRequestExpiredVariant data) {
            return new AccessRequestExpired(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "access_request_expired";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventAccessRequestExpiredVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AccessRequestExpired that = (AccessRequestExpired) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AccessRequestExpired{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAccessRequestExpired(data);
        }
    }

    /** The {@code access_request_applied} variant. */
    @JsonTypeName("access_request_applied")
    public static final class AccessRequestApplied extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventAccessRequestAppliedVariant data;

        private AccessRequestApplied() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AccessRequestApplied(AuditLogEventAccessRequestAppliedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AccessRequestApplied of(AuditLogEventAccessRequestAppliedVariant data) {
            return new AccessRequestApplied(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "access_request_applied";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventAccessRequestAppliedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AccessRequestApplied that = (AccessRequestApplied) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AccessRequestApplied{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAccessRequestApplied(data);
        }
    }

    /** The {@code access_request_apply_failed} variant. */
    @JsonTypeName("access_request_apply_failed")
    public static final class AccessRequestApplyFailed extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventAccessRequestApplyFailedVariant data;

        private AccessRequestApplyFailed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AccessRequestApplyFailed(AuditLogEventAccessRequestApplyFailedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AccessRequestApplyFailed of(
                AuditLogEventAccessRequestApplyFailedVariant data) {
            return new AccessRequestApplyFailed(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "access_request_apply_failed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventAccessRequestApplyFailedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AccessRequestApplyFailed that = (AccessRequestApplyFailed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AccessRequestApplyFailed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAccessRequestApplyFailed(data);
        }
    }

    /** The {@code access_request_retried} variant. */
    @JsonTypeName("access_request_retried")
    public static final class AccessRequestRetried extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventAccessRequestRetriedVariant data;

        private AccessRequestRetried() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AccessRequestRetried(AuditLogEventAccessRequestRetriedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AccessRequestRetried of(AuditLogEventAccessRequestRetriedVariant data) {
            return new AccessRequestRetried(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "access_request_retried";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventAccessRequestRetriedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AccessRequestRetried that = (AccessRequestRetried) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AccessRequestRetried{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAccessRequestRetried(data);
        }
    }

    /** The {@code access_request_escalated} variant. */
    @JsonTypeName("access_request_escalated")
    public static final class AccessRequestEscalated extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventAccessRequestEscalatedVariant data;

        private AccessRequestEscalated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AccessRequestEscalated(AuditLogEventAccessRequestEscalatedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AccessRequestEscalated of(AuditLogEventAccessRequestEscalatedVariant data) {
            return new AccessRequestEscalated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "access_request_escalated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventAccessRequestEscalatedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AccessRequestEscalated that = (AccessRequestEscalated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AccessRequestEscalated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAccessRequestEscalated(data);
        }
    }

    /** The {@code access_request_platform_approved} variant. */
    @JsonTypeName("access_request_platform_approved")
    public static final class AccessRequestPlatformApproved extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventAccessRequestPlatformApprovedVariant data;

        private AccessRequestPlatformApproved() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AccessRequestPlatformApproved(
                AuditLogEventAccessRequestPlatformApprovedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AccessRequestPlatformApproved of(
                AuditLogEventAccessRequestPlatformApprovedVariant data) {
            return new AccessRequestPlatformApproved(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "access_request_platform_approved";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventAccessRequestPlatformApprovedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AccessRequestPlatformApproved that = (AccessRequestPlatformApproved) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AccessRequestPlatformApproved{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAccessRequestPlatformApproved(data);
        }
    }

    /** The {@code quota_temporary_raise_reverted} variant. */
    @JsonTypeName("quota_temporary_raise_reverted")
    public static final class QuotaTemporaryRaiseReverted extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventQuotaTemporaryRaiseRevertedVariant data;

        private QuotaTemporaryRaiseReverted() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public QuotaTemporaryRaiseReverted(AuditLogEventQuotaTemporaryRaiseRevertedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static QuotaTemporaryRaiseReverted of(
                AuditLogEventQuotaTemporaryRaiseRevertedVariant data) {
            return new QuotaTemporaryRaiseReverted(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "quota_temporary_raise_reverted";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventQuotaTemporaryRaiseRevertedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            QuotaTemporaryRaiseReverted that = (QuotaTemporaryRaiseReverted) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "QuotaTemporaryRaiseReverted{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitQuotaTemporaryRaiseReverted(data);
        }
    }

    /** The {@code approval_rule_changed} variant. */
    @JsonTypeName("approval_rule_changed")
    public static final class ApprovalRuleChanged extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventApprovalRuleChangedVariant data;

        private ApprovalRuleChanged() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ApprovalRuleChanged(AuditLogEventApprovalRuleChangedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ApprovalRuleChanged of(AuditLogEventApprovalRuleChangedVariant data) {
            return new ApprovalRuleChanged(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "approval_rule_changed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventApprovalRuleChangedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ApprovalRuleChanged that = (ApprovalRuleChanged) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ApprovalRuleChanged{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitApprovalRuleChanged(data);
        }
    }

    /** The {@code temporary_grant_expired} variant. */
    @JsonTypeName("temporary_grant_expired")
    public static final class TemporaryGrantExpired extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventTemporaryGrantExpiredVariant data;

        private TemporaryGrantExpired() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public TemporaryGrantExpired(AuditLogEventTemporaryGrantExpiredVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static TemporaryGrantExpired of(AuditLogEventTemporaryGrantExpiredVariant data) {
            return new TemporaryGrantExpired(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "temporary_grant_expired";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventTemporaryGrantExpiredVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            TemporaryGrantExpired that = (TemporaryGrantExpired) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "TemporaryGrantExpired{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitTemporaryGrantExpired(data);
        }
    }

    /** The {@code direct_access_change_bypassed_rule} variant. */
    @JsonTypeName("direct_access_change_bypassed_rule")
    public static final class DirectAccessChangeBypassedRule extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventDirectAccessChangeBypassedRuleVariant data;

        private DirectAccessChangeBypassedRule() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public DirectAccessChangeBypassedRule(
                AuditLogEventDirectAccessChangeBypassedRuleVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static DirectAccessChangeBypassedRule of(
                AuditLogEventDirectAccessChangeBypassedRuleVariant data) {
            return new DirectAccessChangeBypassedRule(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "direct_access_change_bypassed_rule";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventDirectAccessChangeBypassedRuleVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            DirectAccessChangeBypassedRule that = (DirectAccessChangeBypassedRule) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "DirectAccessChangeBypassedRule{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitDirectAccessChangeBypassedRule(data);
        }
    }

    /** The {@code direct_access_changed} variant. */
    @JsonTypeName("direct_access_changed")
    public static final class DirectAccessChanged extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventDirectAccessChangedVariant data;

        private DirectAccessChanged() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public DirectAccessChanged(AuditLogEventDirectAccessChangedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static DirectAccessChanged of(AuditLogEventDirectAccessChangedVariant data) {
            return new DirectAccessChanged(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "direct_access_changed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventDirectAccessChangedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            DirectAccessChanged that = (DirectAccessChanged) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "DirectAccessChanged{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitDirectAccessChanged(data);
        }
    }

    /** The {@code direct_access_change_acknowledged} variant. */
    @JsonTypeName("direct_access_change_acknowledged")
    public static final class DirectAccessChangeAcknowledged extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventDirectAccessChangeAcknowledgedVariant data;

        private DirectAccessChangeAcknowledged() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public DirectAccessChangeAcknowledged(
                AuditLogEventDirectAccessChangeAcknowledgedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static DirectAccessChangeAcknowledged of(
                AuditLogEventDirectAccessChangeAcknowledgedVariant data) {
            return new DirectAccessChangeAcknowledged(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "direct_access_change_acknowledged";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventDirectAccessChangeAcknowledgedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            DirectAccessChangeAcknowledged that = (DirectAccessChangeAcknowledged) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "DirectAccessChangeAcknowledged{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitDirectAccessChangeAcknowledged(data);
        }
    }

    /** The {@code service_account_sponsor_changed} variant. */
    @JsonTypeName("service_account_sponsor_changed")
    public static final class ServiceAccountSponsorChanged extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventServiceAccountSponsorChangedVariant data;

        private ServiceAccountSponsorChanged() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ServiceAccountSponsorChanged(AuditLogEventServiceAccountSponsorChangedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ServiceAccountSponsorChanged of(
                AuditLogEventServiceAccountSponsorChangedVariant data) {
            return new ServiceAccountSponsorChanged(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "service_account_sponsor_changed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventServiceAccountSponsorChangedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ServiceAccountSponsorChanged that = (ServiceAccountSponsorChanged) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ServiceAccountSponsorChanged{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitServiceAccountSponsorChanged(data);
        }
    }

    /** The {@code service_account_sponsor_lost} variant. */
    @JsonTypeName("service_account_sponsor_lost")
    public static final class ServiceAccountSponsorLost extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventServiceAccountSponsorLostVariant data;

        private ServiceAccountSponsorLost() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ServiceAccountSponsorLost(AuditLogEventServiceAccountSponsorLostVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ServiceAccountSponsorLost of(
                AuditLogEventServiceAccountSponsorLostVariant data) {
            return new ServiceAccountSponsorLost(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "service_account_sponsor_lost";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventServiceAccountSponsorLostVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ServiceAccountSponsorLost that = (ServiceAccountSponsorLost) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ServiceAccountSponsorLost{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitServiceAccountSponsorLost(data);
        }
    }

    /** The {@code sponsored_access_removed} variant. */
    @JsonTypeName("sponsored_access_removed")
    public static final class SponsoredAccessRemoved extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventSponsoredAccessRemovedVariant data;

        private SponsoredAccessRemoved() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SponsoredAccessRemoved(AuditLogEventSponsoredAccessRemovedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SponsoredAccessRemoved of(AuditLogEventSponsoredAccessRemovedVariant data) {
            return new SponsoredAccessRemoved(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "sponsored_access_removed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventSponsoredAccessRemovedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SponsoredAccessRemoved that = (SponsoredAccessRemoved) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SponsoredAccessRemoved{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSponsoredAccessRemoved(data);
        }
    }

    /** The {@code environment_classified} variant. */
    @JsonTypeName("environment_classified")
    public static final class EnvironmentClassified extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventEnvironmentClassifiedVariant data;

        private EnvironmentClassified() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public EnvironmentClassified(AuditLogEventEnvironmentClassifiedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static EnvironmentClassified of(AuditLogEventEnvironmentClassifiedVariant data) {
            return new EnvironmentClassified(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "environment_classified";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventEnvironmentClassifiedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            EnvironmentClassified that = (EnvironmentClassified) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "EnvironmentClassified{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitEnvironmentClassified(data);
        }
    }

    /** The {@code log_investigation} variant. */
    @JsonTypeName("log_investigation")
    public static final class LogInvestigation extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventLogInvestigationVariant data;

        private LogInvestigation() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public LogInvestigation(AuditLogEventLogInvestigationVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static LogInvestigation of(AuditLogEventLogInvestigationVariant data) {
            return new LogInvestigation(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "log_investigation";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventLogInvestigationVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            LogInvestigation that = (LogInvestigation) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "LogInvestigation{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitLogInvestigation(data);
        }
    }

    /** The {@code code_session_action} variant. */
    @JsonTypeName("code_session_action")
    public static final class CodeSessionAction extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventCodeSessionActionVariant data;

        private CodeSessionAction() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CodeSessionAction(AuditLogEventCodeSessionActionVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CodeSessionAction of(AuditLogEventCodeSessionActionVariant data) {
            return new CodeSessionAction(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "code_session_action";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventCodeSessionActionVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            CodeSessionAction that = (CodeSessionAction) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "CodeSessionAction{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCodeSessionAction(data);
        }
    }

    /** The {@code argocd_connection_changed} variant. */
    @JsonTypeName("argocd_connection_changed")
    public static final class ArgocdConnectionChanged extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventArgocdConnectionChangedVariant data;

        private ArgocdConnectionChanged() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ArgocdConnectionChanged(AuditLogEventArgocdConnectionChangedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ArgocdConnectionChanged of(AuditLogEventArgocdConnectionChangedVariant data) {
            return new ArgocdConnectionChanged(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "argocd_connection_changed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventArgocdConnectionChangedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ArgocdConnectionChanged that = (ArgocdConnectionChanged) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ArgocdConnectionChanged{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitArgocdConnectionChanged(data);
        }
    }

    /** The {@code argocd_sync_requested} variant. */
    @JsonTypeName("argocd_sync_requested")
    public static final class ArgocdSyncRequested extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventArgocdSyncRequestedVariant data;

        private ArgocdSyncRequested() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ArgocdSyncRequested(AuditLogEventArgocdSyncRequestedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ArgocdSyncRequested of(AuditLogEventArgocdSyncRequestedVariant data) {
            return new ArgocdSyncRequested(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "argocd_sync_requested";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventArgocdSyncRequestedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ArgocdSyncRequested that = (ArgocdSyncRequested) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ArgocdSyncRequested{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitArgocdSyncRequested(data);
        }
    }

    /** The {@code argocd_auto_sync_paused} variant. */
    @JsonTypeName("argocd_auto_sync_paused")
    public static final class ArgocdAutoSyncPaused extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventArgocdAutoSyncPausedVariant data;

        private ArgocdAutoSyncPaused() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ArgocdAutoSyncPaused(AuditLogEventArgocdAutoSyncPausedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ArgocdAutoSyncPaused of(AuditLogEventArgocdAutoSyncPausedVariant data) {
            return new ArgocdAutoSyncPaused(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "argocd_auto_sync_paused";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventArgocdAutoSyncPausedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ArgocdAutoSyncPaused that = (ArgocdAutoSyncPaused) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ArgocdAutoSyncPaused{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitArgocdAutoSyncPaused(data);
        }
    }

    /** The {@code argocd_auto_sync_resumed} variant. */
    @JsonTypeName("argocd_auto_sync_resumed")
    public static final class ArgocdAutoSyncResumed extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventArgocdAutoSyncResumedVariant data;

        private ArgocdAutoSyncResumed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ArgocdAutoSyncResumed(AuditLogEventArgocdAutoSyncResumedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ArgocdAutoSyncResumed of(AuditLogEventArgocdAutoSyncResumedVariant data) {
            return new ArgocdAutoSyncResumed(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "argocd_auto_sync_resumed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventArgocdAutoSyncResumedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ArgocdAutoSyncResumed that = (ArgocdAutoSyncResumed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ArgocdAutoSyncResumed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitArgocdAutoSyncResumed(data);
        }
    }

    /** The {@code argocd_revision_changed} variant. */
    @JsonTypeName("argocd_revision_changed")
    public static final class ArgocdRevisionChanged extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventArgocdRevisionChangedVariant data;

        private ArgocdRevisionChanged() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ArgocdRevisionChanged(AuditLogEventArgocdRevisionChangedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ArgocdRevisionChanged of(AuditLogEventArgocdRevisionChangedVariant data) {
            return new ArgocdRevisionChanged(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "argocd_revision_changed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventArgocdRevisionChangedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ArgocdRevisionChanged that = (ArgocdRevisionChanged) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ArgocdRevisionChanged{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitArgocdRevisionChanged(data);
        }
    }

    /** The {@code argocd_application_deleted} variant. */
    @JsonTypeName("argocd_application_deleted")
    public static final class ArgocdApplicationDeleted extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventArgocdApplicationDeletedVariant data;

        private ArgocdApplicationDeleted() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ArgocdApplicationDeleted(AuditLogEventArgocdApplicationDeletedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ArgocdApplicationDeleted of(
                AuditLogEventArgocdApplicationDeletedVariant data) {
            return new ArgocdApplicationDeleted(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "argocd_application_deleted";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventArgocdApplicationDeletedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ArgocdApplicationDeleted that = (ArgocdApplicationDeleted) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ArgocdApplicationDeleted{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitArgocdApplicationDeleted(data);
        }
    }

    /** The {@code mcp_tool_call} variant. */
    @JsonTypeName("mcp_tool_call")
    public static final class McpToolCall extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventMcpToolCallVariant data;

        private McpToolCall() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public McpToolCall(AuditLogEventMcpToolCallVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static McpToolCall of(AuditLogEventMcpToolCallVariant data) {
            return new McpToolCall(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "mcp_tool_call";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventMcpToolCallVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            McpToolCall that = (McpToolCall) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "McpToolCall{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitMcpToolCall(data);
        }
    }

    /** The {@code mcp_gateway_call} variant. */
    @JsonTypeName("mcp_gateway_call")
    public static final class McpGatewayCall extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventMcpGatewayCallVariant data;

        private McpGatewayCall() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public McpGatewayCall(AuditLogEventMcpGatewayCallVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static McpGatewayCall of(AuditLogEventMcpGatewayCallVariant data) {
            return new McpGatewayCall(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "mcp_gateway_call";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventMcpGatewayCallVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            McpGatewayCall that = (McpGatewayCall) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "McpGatewayCall{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitMcpGatewayCall(data);
        }
    }

    /** The {@code federation_peer_call} variant. */
    @JsonTypeName("federation_peer_call")
    public static final class FederationPeerCall extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventFederationPeerCallVariant data;

        private FederationPeerCall() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public FederationPeerCall(AuditLogEventFederationPeerCallVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static FederationPeerCall of(AuditLogEventFederationPeerCallVariant data) {
            return new FederationPeerCall(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "federation_peer_call";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventFederationPeerCallVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            FederationPeerCall that = (FederationPeerCall) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "FederationPeerCall{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitFederationPeerCall(data);
        }
    }

    /** The {@code security_rule_changed} variant. */
    @JsonTypeName("security_rule_changed")
    public static final class SecurityRuleChanged extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventSecurityRuleChangedVariant data;

        private SecurityRuleChanged() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SecurityRuleChanged(AuditLogEventSecurityRuleChangedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SecurityRuleChanged of(AuditLogEventSecurityRuleChangedVariant data) {
            return new SecurityRuleChanged(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "security_rule_changed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventSecurityRuleChangedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SecurityRuleChanged that = (SecurityRuleChanged) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SecurityRuleChanged{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSecurityRuleChanged(data);
        }
    }

    /** The {@code cve_rule_changed} variant. */
    @JsonTypeName("cve_rule_changed")
    public static final class CveRuleChanged extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventCveRuleChangedVariant data;

        private CveRuleChanged() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CveRuleChanged(AuditLogEventCveRuleChangedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CveRuleChanged of(AuditLogEventCveRuleChangedVariant data) {
            return new CveRuleChanged(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "cve_rule_changed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventCveRuleChangedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            CveRuleChanged that = (CveRuleChanged) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "CveRuleChanged{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCveRuleChanged(data);
        }
    }

    /** The {@code workload_vulnerabilities_exported} variant. */
    @JsonTypeName("workload_vulnerabilities_exported")
    public static final class WorkloadVulnerabilitiesExported extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventWorkloadVulnerabilitiesExportedVariant data;

        private WorkloadVulnerabilitiesExported() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public WorkloadVulnerabilitiesExported(
                AuditLogEventWorkloadVulnerabilitiesExportedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static WorkloadVulnerabilitiesExported of(
                AuditLogEventWorkloadVulnerabilitiesExportedVariant data) {
            return new WorkloadVulnerabilitiesExported(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "workload_vulnerabilities_exported";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventWorkloadVulnerabilitiesExportedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            WorkloadVulnerabilitiesExported that = (WorkloadVulnerabilitiesExported) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "WorkloadVulnerabilitiesExported{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitWorkloadVulnerabilitiesExported(data);
        }
    }

    /** The {@code mcp_server_changed} variant. */
    @JsonTypeName("mcp_server_changed")
    public static final class McpServerChanged extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventMcpServerChangedVariant data;

        private McpServerChanged() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public McpServerChanged(AuditLogEventMcpServerChangedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static McpServerChanged of(AuditLogEventMcpServerChangedVariant data) {
            return new McpServerChanged(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "mcp_server_changed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventMcpServerChangedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            McpServerChanged that = (McpServerChanged) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "McpServerChanged{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitMcpServerChanged(data);
        }
    }

    /** The {@code tags_rewrite} variant. */
    @JsonTypeName("tags_rewrite")
    public static final class TagsRewrite extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventTagsRewriteVariant data;

        private TagsRewrite() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public TagsRewrite(AuditLogEventTagsRewriteVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static TagsRewrite of(AuditLogEventTagsRewriteVariant data) {
            return new TagsRewrite(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "tags_rewrite";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventTagsRewriteVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            TagsRewrite that = (TagsRewrite) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "TagsRewrite{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitTagsRewrite(data);
        }
    }

    /** The {@code egress_list_changed} variant. */
    @JsonTypeName("egress_list_changed")
    public static final class EgressListChanged extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventEgressListChangedVariant data;

        private EgressListChanged() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public EgressListChanged(AuditLogEventEgressListChangedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static EgressListChanged of(AuditLogEventEgressListChangedVariant data) {
            return new EgressListChanged(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "egress_list_changed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventEgressListChangedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            EgressListChanged that = (EgressListChanged) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "EgressListChanged{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitEgressListChanged(data);
        }
    }

    /** The {@code egress_item_reviewed} variant. */
    @JsonTypeName("egress_item_reviewed")
    public static final class EgressItemReviewed extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventEgressItemReviewedVariant data;

        private EgressItemReviewed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public EgressItemReviewed(AuditLogEventEgressItemReviewedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static EgressItemReviewed of(AuditLogEventEgressItemReviewedVariant data) {
            return new EgressItemReviewed(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "egress_item_reviewed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventEgressItemReviewedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            EgressItemReviewed that = (EgressItemReviewed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "EgressItemReviewed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitEgressItemReviewed(data);
        }
    }

    /** The {@code egress_organization_list_changed} variant. */
    @JsonTypeName("egress_organization_list_changed")
    public static final class EgressOrganizationListChanged extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventEgressOrganizationListChangedVariant data;

        private EgressOrganizationListChanged() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public EgressOrganizationListChanged(
                AuditLogEventEgressOrganizationListChangedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static EgressOrganizationListChanged of(
                AuditLogEventEgressOrganizationListChangedVariant data) {
            return new EgressOrganizationListChanged(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "egress_organization_list_changed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventEgressOrganizationListChangedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            EgressOrganizationListChanged that = (EgressOrganizationListChanged) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "EgressOrganizationListChanged{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitEgressOrganizationListChanged(data);
        }
    }

    /** The {@code egress_environment_list_changed} variant. */
    @JsonTypeName("egress_environment_list_changed")
    public static final class EgressEnvironmentListChanged extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventEgressEnvironmentListChangedVariant data;

        private EgressEnvironmentListChanged() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public EgressEnvironmentListChanged(AuditLogEventEgressEnvironmentListChangedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static EgressEnvironmentListChanged of(
                AuditLogEventEgressEnvironmentListChangedVariant data) {
            return new EgressEnvironmentListChanged(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "egress_environment_list_changed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventEgressEnvironmentListChangedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            EgressEnvironmentListChanged that = (EgressEnvironmentListChanged) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "EgressEnvironmentListChanged{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitEgressEnvironmentListChanged(data);
        }
    }

    /** The {@code egress_offer_accepted} variant. */
    @JsonTypeName("egress_offer_accepted")
    public static final class EgressOfferAccepted extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventEgressOfferAcceptedVariant data;

        private EgressOfferAccepted() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public EgressOfferAccepted(AuditLogEventEgressOfferAcceptedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static EgressOfferAccepted of(AuditLogEventEgressOfferAcceptedVariant data) {
            return new EgressOfferAccepted(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "egress_offer_accepted";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventEgressOfferAcceptedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            EgressOfferAccepted that = (EgressOfferAccepted) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "EgressOfferAccepted{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitEgressOfferAccepted(data);
        }
    }

    /** The {@code egress_entry_expiring} variant. */
    @JsonTypeName("egress_entry_expiring")
    public static final class EgressEntryExpiring extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventEgressEntryExpiringVariant data;

        private EgressEntryExpiring() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public EgressEntryExpiring(AuditLogEventEgressEntryExpiringVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static EgressEntryExpiring of(AuditLogEventEgressEntryExpiringVariant data) {
            return new EgressEntryExpiring(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "egress_entry_expiring";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventEgressEntryExpiringVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            EgressEntryExpiring that = (EgressEntryExpiring) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "EgressEntryExpiring{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitEgressEntryExpiring(data);
        }
    }

    /** The {@code egress_entry_expired} variant. */
    @JsonTypeName("egress_entry_expired")
    public static final class EgressEntryExpired extends AuditLogEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AuditLogEventEgressEntryExpiredVariant data;

        private EgressEntryExpired() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public EgressEntryExpired(AuditLogEventEgressEntryExpiredVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static EgressEntryExpired of(AuditLogEventEgressEntryExpiredVariant data) {
            return new EgressEntryExpired(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "egress_entry_expired";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AuditLogEventEgressEntryExpiredVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            EgressEntryExpired that = (EgressEntryExpired) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "EgressEntryExpired{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitEgressEntryExpired(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends AuditLogEvent {
        @JsonProperty("type")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("type")
        public String type() {
            return discriminator;
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUnknown(this);
        }

        /**
         * Every other property of the variant.
         *
         * @return the properties by name, unmodifiable
         */
        @JsonAnyGetter
        public Map<String, JsonNode> properties() {
            return Collections.unmodifiableMap(properties);
        }

        @JsonAnySetter
        private void putProperty(String name, JsonNode value) {
            properties.put(name, value);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Unrecognized that = (Unrecognized) o;
            return Objects.equals(discriminator, that.discriminator)
                    && Objects.equals(properties, that.properties);
        }

        @Override
        public int hashCode() {
            return Objects.hash(discriminator, properties);
        }

        @Override
        public String toString() {
            return "Unrecognized{"
                    + "discriminator="
                    + discriminator
                    + ", properties="
                    + properties
                    + "}";
        }
    }
}
