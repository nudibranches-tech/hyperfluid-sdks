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
            name = "ai_agent_matrix_relogin_requested")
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
