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
    @JsonSubTypes.Type(value = AuditLogEvent.PortForward.class, name = "port_forward"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.PlatformUplinkEvent.class,
            name = "platform_uplink_event"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.ServiceAccountCredentialsIssued.class,
            name = "service_account_credentials_issued"),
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
    @JsonSubTypes.Type(value = AuditLogEvent.BucketCreated.class, name = "bucket_created"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.BucketObjectLockUpdated.class,
            name = "bucket_object_lock_updated"),
    @JsonSubTypes.Type(
            value = AuditLogEvent.BucketLifecycleUpdated.class,
            name = "bucket_lifecycle_updated")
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
