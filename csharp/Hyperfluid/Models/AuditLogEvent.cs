// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(AuditLogEventConverter))]
public abstract partial record AuditLogEvent
{
    private AuditLogEvent() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>data_dock_opa_evaluation</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record DataDockOpaEvaluation(AuditLogEventDataDockOpaEvaluationVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "data_dock_opa_evaluation";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="DataDockOpaEvaluation"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventDataDockOpaEvaluationVariant value) =>
        new DataDockOpaEvaluation(value);

    /// <summary>The <c>security_decision</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record SecurityDecision(AuditLogEventSecurityDecisionVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "security_decision";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="SecurityDecision"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventSecurityDecisionVariant value) =>
        new SecurityDecision(value);

    /// <summary>The <c>console_authz_decision</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ConsoleAuthzDecision(AuditLogEventConsoleAuthzDecisionVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "console_authz_decision";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ConsoleAuthzDecision"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventConsoleAuthzDecisionVariant value) =>
        new ConsoleAuthzDecision(value);

    /// <summary>The <c>s3_gateway_decision</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record S3GatewayDecision(AuditLogEventS3GatewayDecisionVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "s3_gateway_decision";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="S3GatewayDecision"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventS3GatewayDecisionVariant value) =>
        new S3GatewayDecision(value);

    /// <summary>The <c>s3_gateway_session_issued</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record S3GatewaySessionIssued(AuditLogEventS3GatewaySessionIssuedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "s3_gateway_session_issued";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="S3GatewaySessionIssued"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventS3GatewaySessionIssuedVariant value) =>
        new S3GatewaySessionIssued(value);

    /// <summary>The <c>s3_gateway_gate_denied</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record S3GatewayGateDenied(AuditLogEventS3GatewayGateDeniedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "s3_gateway_gate_denied";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="S3GatewayGateDenied"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventS3GatewayGateDeniedVariant value) =>
        new S3GatewayGateDenied(value);

    /// <summary>The <c>s3_gateway_access_summary</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record S3GatewayAccessSummary(AuditLogEventS3GatewayAccessSummaryVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "s3_gateway_access_summary";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="S3GatewayAccessSummary"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventS3GatewayAccessSummaryVariant value) =>
        new S3GatewayAccessSummary(value);

    /// <summary>The <c>s3_gateway_delegated</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record S3GatewayDelegated(AuditLogEventS3GatewayDelegatedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "s3_gateway_delegated";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="S3GatewayDelegated"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventS3GatewayDelegatedVariant value) =>
        new S3GatewayDelegated(value);

    /// <summary>The <c>sftp_session</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record SftpSession(AuditLogEventSftpSessionVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "sftp_session";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="SftpSession"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventSftpSessionVariant value) => new SftpSession(value);

    /// <summary>The <c>authz_organization_policy_revoked</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AuthzOrganizationPolicyRevoked(AuditLogEventAuthzOrganizationPolicyRevokedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "authz_organization_policy_revoked";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AuthzOrganizationPolicyRevoked"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventAuthzOrganizationPolicyRevokedVariant value) =>
        new AuthzOrganizationPolicyRevoked(value);

    /// <summary>The <c>authz_break_glass_used</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AuthzBreakGlassUsed(AuditLogEventAuthzBreakGlassUsedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "authz_break_glass_used";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AuthzBreakGlassUsed"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventAuthzBreakGlassUsedVariant value) =>
        new AuthzBreakGlassUsed(value);

    /// <summary>The <c>platform_admin_action</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record PlatformAdminAction(AuditLogEventPlatformAdminActionVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "platform_admin_action";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="PlatformAdminAction"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventPlatformAdminActionVariant value) =>
        new PlatformAdminAction(value);

    /// <summary>The <c>runtime_security_alert</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record RuntimeSecurityAlert(AuditLogEventRuntimeSecurityAlertVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "runtime_security_alert";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="RuntimeSecurityAlert"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventRuntimeSecurityAlertVariant value) =>
        new RuntimeSecurityAlert(value);

    /// <summary>The <c>trino_query_completed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record TrinoQueryCompleted(AuditLogEventTrinoQueryCompletedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "trino_query_completed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="TrinoQueryCompleted"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventTrinoQueryCompletedVariant value) =>
        new TrinoQueryCompleted(value);

    /// <summary>The <c>workstation_agent_request</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record WorkstationAgentRequest(AuditLogEventWorkstationAgentRequestVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "workstation_agent_request";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="WorkstationAgentRequest"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventWorkstationAgentRequestVariant value) =>
        new WorkstationAgentRequest(value);

    /// <summary>The <c>workstation_terminal_command</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record WorkstationTerminalCommand(AuditLogEventWorkstationTerminalCommandVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "workstation_terminal_command";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="WorkstationTerminalCommand"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventWorkstationTerminalCommandVariant value) =>
        new WorkstationTerminalCommand(value);

    /// <summary>The <c>workstation_preview_session</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record WorkstationPreviewSession(AuditLogEventWorkstationPreviewSessionVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "workstation_preview_session";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="WorkstationPreviewSession"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventWorkstationPreviewSessionVariant value) =>
        new WorkstationPreviewSession(value);

    /// <summary>The <c>workstation_file_access</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record WorkstationFileAccess(AuditLogEventWorkstationFileAccessVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "workstation_file_access";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="WorkstationFileAccess"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventWorkstationFileAccessVariant value) =>
        new WorkstationFileAccess(value);

    /// <summary>The <c>managed_postgresql_import_created</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ManagedPostgresqlImportCreated(AuditLogEventManagedPostgresqlImportCreatedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "managed_postgresql_import_created";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ManagedPostgresqlImportCreated"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventManagedPostgresqlImportCreatedVariant value) =>
        new ManagedPostgresqlImportCreated(value);

    /// <summary>The <c>virtual_machine_console_session</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record VirtualMachineConsoleSession(AuditLogEventVirtualMachineConsoleSessionVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "virtual_machine_console_session";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="VirtualMachineConsoleSession"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventVirtualMachineConsoleSessionVariant value) =>
        new VirtualMachineConsoleSession(value);

    /// <summary>The <c>container_app_image_synced</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ContainerAppImageSynced(AuditLogEventContainerAppImageSyncedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "container_app_image_synced";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ContainerAppImageSynced"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventContainerAppImageSyncedVariant value) =>
        new ContainerAppImageSynced(value);

    /// <summary>The <c>object_storage_owner_key_revealed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ObjectStorageOwnerKeyRevealed(AuditLogEventObjectStorageOwnerKeyRevealedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "object_storage_owner_key_revealed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ObjectStorageOwnerKeyRevealed"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventObjectStorageOwnerKeyRevealedVariant value) =>
        new ObjectStorageOwnerKeyRevealed(value);

    /// <summary>The <c>object_storage_usage_collected</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ObjectStorageUsageCollected(AuditLogEventObjectStorageUsageCollectedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "object_storage_usage_collected";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ObjectStorageUsageCollected"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventObjectStorageUsageCollectedVariant value) =>
        new ObjectStorageUsageCollected(value);

    /// <summary>The <c>object_storage_replicated</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ObjectStorageReplicated(AuditLogEventObjectStorageReplicatedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "object_storage_replicated";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ObjectStorageReplicated"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventObjectStorageReplicatedVariant value) =>
        new ObjectStorageReplicated(value);

    /// <summary>The <c>scm_credential_changed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ScmCredentialChanged(AuditLogEventScmCredentialChangedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "scm_credential_changed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ScmCredentialChanged"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventScmCredentialChangedVariant value) =>
        new ScmCredentialChanged(value);

    /// <summary>The <c>ai_agent_matrix_relogin_requested</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AiAgentMatrixReloginRequested(AuditLogEventAiAgentMatrixReloginRequestedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "ai_agent_matrix_relogin_requested";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AiAgentMatrixReloginRequested"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventAiAgentMatrixReloginRequestedVariant value) =>
        new AiAgentMatrixReloginRequested(value);

    /// <summary>The <c>matrix_bot_relogin_requested</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record MatrixBotReloginRequested(AuditLogEventMatrixBotReloginRequestedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "matrix_bot_relogin_requested";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="MatrixBotReloginRequested"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventMatrixBotReloginRequestedVariant value) =>
        new MatrixBotReloginRequested(value);

    /// <summary>The <c>volume_backup_workspace_accessed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record VolumeBackupWorkspaceAccessed(AuditLogEventVolumeBackupWorkspaceAccessedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "volume_backup_workspace_accessed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="VolumeBackupWorkspaceAccessed"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventVolumeBackupWorkspaceAccessedVariant value) =>
        new VolumeBackupWorkspaceAccessed(value);

    /// <summary>The <c>volume_backup_action</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record VolumeBackupAction(AuditLogEventVolumeBackupActionVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "volume_backup_action";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="VolumeBackupAction"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventVolumeBackupActionVariant value) =>
        new VolumeBackupAction(value);

    /// <summary>The <c>service_link_created</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ServiceLinkCreated(AuditLogEventServiceLinkCreatedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "service_link_created";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ServiceLinkCreated"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventServiceLinkCreatedVariant value) =>
        new ServiceLinkCreated(value);

    /// <summary>The <c>service_link_deleted</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ServiceLinkDeleted(AuditLogEventServiceLinkDeletedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "service_link_deleted";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ServiceLinkDeleted"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventServiceLinkDeletedVariant value) =>
        new ServiceLinkDeleted(value);

    /// <summary>The <c>network_edge_cut</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record NetworkEdgeCut(AuditLogEventNetworkEdgeCutVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "network_edge_cut";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="NetworkEdgeCut"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventNetworkEdgeCutVariant value) =>
        new NetworkEdgeCut(value);

    /// <summary>The <c>network_edge_restored</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record NetworkEdgeRestored(AuditLogEventNetworkEdgeRestoredVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "network_edge_restored";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="NetworkEdgeRestored"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventNetworkEdgeRestoredVariant value) =>
        new NetworkEdgeRestored(value);

    /// <summary>The <c>volume_lifecycle</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record VolumeLifecycle(AuditLogEventVolumeLifecycleVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "volume_lifecycle";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="VolumeLifecycle"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventVolumeLifecycleVariant value) =>
        new VolumeLifecycle(value);

    /// <summary>The <c>virtual_machine_change</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record VirtualMachineChange(AuditLogEventVirtualMachineChangeVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "virtual_machine_change";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="VirtualMachineChange"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventVirtualMachineChangeVariant value) =>
        new VirtualMachineChange(value);

    /// <summary>The <c>archive_transfer</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ArchiveTransfer(AuditLogEventArchiveTransferVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "archive_transfer";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ArchiveTransfer"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventArchiveTransferVariant value) =>
        new ArchiveTransfer(value);

    /// <summary>The <c>bucket_objects_copy</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record BucketObjectsCopy(AuditLogEventBucketObjectsCopyVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "bucket_objects_copy";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="BucketObjectsCopy"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventBucketObjectsCopyVariant value) =>
        new BucketObjectsCopy(value);

    /// <summary>The <c>bucket_objects_move</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record BucketObjectsMove(AuditLogEventBucketObjectsMoveVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "bucket_objects_move";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="BucketObjectsMove"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventBucketObjectsMoveVariant value) =>
        new BucketObjectsMove(value);

    /// <summary>The <c>port_forward</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record PortForward(AuditLogEventPortForwardVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "port_forward";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="PortForward"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventPortForwardVariant value) => new PortForward(value);

    /// <summary>The <c>platform_uplink_event</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record PlatformUplinkEvent(AuditLogEventPlatformUplinkEventVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "platform_uplink_event";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="PlatformUplinkEvent"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventPlatformUplinkEventVariant value) =>
        new PlatformUplinkEvent(value);

    /// <summary>The <c>service_account_credentials_issued</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ServiceAccountCredentialsIssued(AuditLogEventServiceAccountCredentialsIssuedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "service_account_credentials_issued";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ServiceAccountCredentialsIssued"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventServiceAccountCredentialsIssuedVariant value) =>
        new ServiceAccountCredentialsIssued(value);

    /// <summary>The <c>kafka_data_plane</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record KafkaDataPlane(AuditLogEventKafkaDataPlaneVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "kafka_data_plane";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="KafkaDataPlane"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventKafkaDataPlaneVariant value) =>
        new KafkaDataPlane(value);

    /// <summary>The <c>red_team_repository_registered</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record RedTeamRepositoryRegistered(AuditLogEventRedTeamRepositoryRegisteredVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "red_team_repository_registered";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="RedTeamRepositoryRegistered"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventRedTeamRepositoryRegisteredVariant value) =>
        new RedTeamRepositoryRegistered(value);

    /// <summary>The <c>red_team_run_requested</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record RedTeamRunRequested(AuditLogEventRedTeamRunRequestedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "red_team_run_requested";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="RedTeamRunRequested"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventRedTeamRunRequestedVariant value) =>
        new RedTeamRunRequested(value);

    /// <summary>The <c>red_team_run_cancelled</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record RedTeamRunCancelled(AuditLogEventRedTeamRunCancelledVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "red_team_run_cancelled";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="RedTeamRunCancelled"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventRedTeamRunCancelledVariant value) =>
        new RedTeamRunCancelled(value);

    /// <summary>The <c>red_team_finding_triaged</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record RedTeamFindingTriaged(AuditLogEventRedTeamFindingTriagedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "red_team_finding_triaged";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="RedTeamFindingTriaged"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventRedTeamFindingTriagedVariant value) =>
        new RedTeamFindingTriaged(value);

    /// <summary>The <c>red_team_findings_exported</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record RedTeamFindingsExported(AuditLogEventRedTeamFindingsExportedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "red_team_findings_exported";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="RedTeamFindingsExported"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventRedTeamFindingsExportedVariant value) =>
        new RedTeamFindingsExported(value);

    /// <summary>The <c>red_team_finding_handed_off</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record RedTeamFindingHandedOff(AuditLogEventRedTeamFindingHandedOffVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "red_team_finding_handed_off";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="RedTeamFindingHandedOff"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventRedTeamFindingHandedOffVariant value) =>
        new RedTeamFindingHandedOff(value);

    /// <summary>The <c>red_team_settings_changed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record RedTeamSettingsChanged(AuditLogEventRedTeamSettingsChangedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "red_team_settings_changed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="RedTeamSettingsChanged"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventRedTeamSettingsChangedVariant value) =>
        new RedTeamSettingsChanged(value);

    /// <summary>The <c>red_team_schedule_disabled</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record RedTeamScheduleDisabled(AuditLogEventRedTeamScheduleDisabledVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "red_team_schedule_disabled";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="RedTeamScheduleDisabled"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventRedTeamScheduleDisabledVariant value) =>
        new RedTeamScheduleDisabled(value);

    /// <summary>The <c>manifests_applied</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ManifestsApplied(AuditLogEventManifestsAppliedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "manifests_applied";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ManifestsApplied"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventManifestsAppliedVariant value) =>
        new ManifestsApplied(value);

    /// <summary>The <c>helm_conversion_repository_registered</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record HelmConversionRepositoryRegistered(
        AuditLogEventHelmConversionRepositoryRegisteredVariant Value
    ) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "helm_conversion_repository_registered";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="HelmConversionRepositoryRegistered"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventHelmConversionRepositoryRegisteredVariant value) =>
        new HelmConversionRepositoryRegistered(value);

    /// <summary>The <c>helm_conversion_repository_deleted</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record HelmConversionRepositoryDeleted(AuditLogEventHelmConversionRepositoryDeletedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "helm_conversion_repository_deleted";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="HelmConversionRepositoryDeleted"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventHelmConversionRepositoryDeletedVariant value) =>
        new HelmConversionRepositoryDeleted(value);

    /// <summary>The <c>helm_conversion_pull_requests_consent</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record HelmConversionPullRequestsConsent(AuditLogEventHelmConversionPullRequestsConsentVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "helm_conversion_pull_requests_consent";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="HelmConversionPullRequestsConsent"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventHelmConversionPullRequestsConsentVariant value) =>
        new HelmConversionPullRequestsConsent(value);

    /// <summary>The <c>helm_conversion_settings_updated</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record HelmConversionSettingsUpdated(AuditLogEventHelmConversionSettingsUpdatedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "helm_conversion_settings_updated";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="HelmConversionSettingsUpdated"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventHelmConversionSettingsUpdatedVariant value) =>
        new HelmConversionSettingsUpdated(value);

    /// <summary>The <c>helm_conversion_run_started</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record HelmConversionRunStarted(AuditLogEventHelmConversionRunStartedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "helm_conversion_run_started";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="HelmConversionRunStarted"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventHelmConversionRunStartedVariant value) =>
        new HelmConversionRunStarted(value);

    /// <summary>The <c>helm_conversion_run_cancelled</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record HelmConversionRunCancelled(AuditLogEventHelmConversionRunCancelledVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "helm_conversion_run_cancelled";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="HelmConversionRunCancelled"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventHelmConversionRunCancelledVariant value) =>
        new HelmConversionRunCancelled(value);

    /// <summary>The <c>helm_conversion_delivery_attempted</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record HelmConversionDeliveryAttempted(AuditLogEventHelmConversionDeliveryAttemptedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "helm_conversion_delivery_attempted";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="HelmConversionDeliveryAttempted"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventHelmConversionDeliveryAttemptedVariant value) =>
        new HelmConversionDeliveryAttempted(value);

    /// <summary>The <c>helm_conversion_branch_pushed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record HelmConversionBranchPushed(AuditLogEventHelmConversionBranchPushedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "helm_conversion_branch_pushed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="HelmConversionBranchPushed"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventHelmConversionBranchPushedVariant value) =>
        new HelmConversionBranchPushed(value);

    /// <summary>The <c>helm_conversion_pull_request_opened</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record HelmConversionPullRequestOpened(AuditLogEventHelmConversionPullRequestOpenedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "helm_conversion_pull_request_opened";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="HelmConversionPullRequestOpened"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventHelmConversionPullRequestOpenedVariant value) =>
        new HelmConversionPullRequestOpened(value);

    /// <summary>The <c>helm_conversion_delivery_failed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record HelmConversionDeliveryFailed(AuditLogEventHelmConversionDeliveryFailedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "helm_conversion_delivery_failed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="HelmConversionDeliveryFailed"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventHelmConversionDeliveryFailedVariant value) =>
        new HelmConversionDeliveryFailed(value);

    /// <summary>The <c>bucket_created</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record BucketCreated(AuditLogEventBucketCreatedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "bucket_created";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="BucketCreated"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventBucketCreatedVariant value) => new BucketCreated(value);

    /// <summary>The <c>bucket_object_lock_updated</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record BucketObjectLockUpdated(AuditLogEventBucketObjectLockUpdatedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "bucket_object_lock_updated";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="BucketObjectLockUpdated"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventBucketObjectLockUpdatedVariant value) =>
        new BucketObjectLockUpdated(value);

    /// <summary>The <c>bucket_lifecycle_updated</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record BucketLifecycleUpdated(AuditLogEventBucketLifecycleUpdatedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "bucket_lifecycle_updated";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="BucketLifecycleUpdated"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventBucketLifecycleUpdatedVariant value) =>
        new BucketLifecycleUpdated(value);

    /// <summary>The <c>sftp_exposure_changed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record SftpExposureChanged(AuditLogEventSftpExposureChangedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "sftp_exposure_changed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="SftpExposureChanged"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventSftpExposureChangedVariant value) =>
        new SftpExposureChanged(value);

    /// <summary>The <c>sftp_account_created</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record SftpAccountCreated(AuditLogEventSftpAccountCreatedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "sftp_account_created";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="SftpAccountCreated"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventSftpAccountCreatedVariant value) =>
        new SftpAccountCreated(value);

    /// <summary>The <c>sftp_account_deleted</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record SftpAccountDeleted(AuditLogEventSftpAccountDeletedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "sftp_account_deleted";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="SftpAccountDeleted"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventSftpAccountDeletedVariant value) =>
        new SftpAccountDeleted(value);

    /// <summary>The <c>sftp_account_updated</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record SftpAccountUpdated(AuditLogEventSftpAccountUpdatedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "sftp_account_updated";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="SftpAccountUpdated"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventSftpAccountUpdatedVariant value) =>
        new SftpAccountUpdated(value);

    /// <summary>The <c>sftp_key_added</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record SftpKeyAdded(AuditLogEventSftpKeyAddedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "sftp_key_added";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="SftpKeyAdded"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventSftpKeyAddedVariant value) => new SftpKeyAdded(value);

    /// <summary>The <c>sftp_key_revoked</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record SftpKeyRevoked(AuditLogEventSftpKeyRevokedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "sftp_key_revoked";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="SftpKeyRevoked"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventSftpKeyRevokedVariant value) =>
        new SftpKeyRevoked(value);

    /// <summary>The <c>managed_postgresql_identity_login_enrolled</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ManagedPostgresqlIdentityLoginEnrolled(
        AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant Value
    ) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "managed_postgresql_identity_login_enrolled";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ManagedPostgresqlIdentityLoginEnrolled"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant value) =>
        new ManagedPostgresqlIdentityLoginEnrolled(value);

    /// <summary>The <c>managed_postgresql_identity_login_unenrolled</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ManagedPostgresqlIdentityLoginUnenrolled(
        AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant Value
    ) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "managed_postgresql_identity_login_unenrolled";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ManagedPostgresqlIdentityLoginUnenrolled"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant value) =>
        new ManagedPostgresqlIdentityLoginUnenrolled(value);

    /// <summary>The <c>managed_postgresql_identity_role_password_cleared</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ManagedPostgresqlIdentityRolePasswordCleared(
        AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant Value
    ) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "managed_postgresql_identity_role_password_cleared";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ManagedPostgresqlIdentityRolePasswordCleared"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(
        AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant value
    ) => new ManagedPostgresqlIdentityRolePasswordCleared(value);

    /// <summary>The <c>managed_postgresql_temporary_password_issued</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ManagedPostgresqlTemporaryPasswordIssued(
        AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant Value
    ) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "managed_postgresql_temporary_password_issued";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ManagedPostgresqlTemporaryPasswordIssued"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant value) =>
        new ManagedPostgresqlTemporaryPasswordIssued(value);

    /// <summary>The <c>managed_postgresql_temporary_password_revoked</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ManagedPostgresqlTemporaryPasswordRevoked(
        AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant Value
    ) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "managed_postgresql_temporary_password_revoked";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ManagedPostgresqlTemporaryPasswordRevoked"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(
        AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant value
    ) => new ManagedPostgresqlTemporaryPasswordRevoked(value);

    /// <summary>The <c>yggdrasil_process</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record YggdrasilProcess(AuditLogEventYggdrasilProcessVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "yggdrasil_process";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="YggdrasilProcess"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventYggdrasilProcessVariant value) =>
        new YggdrasilProcess(value);

    /// <summary>The <c>virtual_desktop_session</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record VirtualDesktopSession(AuditLogEventVirtualDesktopSessionVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "virtual_desktop_session";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="VirtualDesktopSession"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventVirtualDesktopSessionVariant value) =>
        new VirtualDesktopSession(value);

    /// <summary>The <c>virtual_desktop_transport</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record VirtualDesktopTransport(AuditLogEventVirtualDesktopTransportVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "virtual_desktop_transport";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="VirtualDesktopTransport"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventVirtualDesktopTransportVariant value) =>
        new VirtualDesktopTransport(value);

    /// <summary>The <c>virtual_desktop_channel_rules</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record VirtualDesktopChannelRules(AuditLogEventVirtualDesktopChannelRulesVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "virtual_desktop_channel_rules";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="VirtualDesktopChannelRules"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventVirtualDesktopChannelRulesVariant value) =>
        new VirtualDesktopChannelRules(value);

    /// <summary>The <c>virtual_desktop_channel</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record VirtualDesktopChannel(AuditLogEventVirtualDesktopChannelVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "virtual_desktop_channel";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="VirtualDesktopChannel"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventVirtualDesktopChannelVariant value) =>
        new VirtualDesktopChannel(value);

    /// <summary>The <c>access_request_created</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AccessRequestCreated(AuditLogEventAccessRequestCreatedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "access_request_created";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AccessRequestCreated"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventAccessRequestCreatedVariant value) =>
        new AccessRequestCreated(value);

    /// <summary>The <c>access_request_approved</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AccessRequestApproved(AuditLogEventAccessRequestApprovedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "access_request_approved";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AccessRequestApproved"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventAccessRequestApprovedVariant value) =>
        new AccessRequestApproved(value);

    /// <summary>The <c>access_request_approval_invalidated</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AccessRequestApprovalInvalidated(AuditLogEventAccessRequestApprovalInvalidatedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "access_request_approval_invalidated";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AccessRequestApprovalInvalidated"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventAccessRequestApprovalInvalidatedVariant value) =>
        new AccessRequestApprovalInvalidated(value);

    /// <summary>The <c>access_request_narrowed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AccessRequestNarrowed(AuditLogEventAccessRequestNarrowedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "access_request_narrowed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AccessRequestNarrowed"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventAccessRequestNarrowedVariant value) =>
        new AccessRequestNarrowed(value);

    /// <summary>The <c>access_request_rejected</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AccessRequestRejected(AuditLogEventAccessRequestRejectedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "access_request_rejected";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AccessRequestRejected"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventAccessRequestRejectedVariant value) =>
        new AccessRequestRejected(value);

    /// <summary>The <c>access_request_cancelled</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AccessRequestCancelled(AuditLogEventAccessRequestCancelledVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "access_request_cancelled";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AccessRequestCancelled"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventAccessRequestCancelledVariant value) =>
        new AccessRequestCancelled(value);

    /// <summary>The <c>access_request_replaced</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AccessRequestReplaced(AuditLogEventAccessRequestReplacedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "access_request_replaced";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AccessRequestReplaced"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventAccessRequestReplacedVariant value) =>
        new AccessRequestReplaced(value);

    /// <summary>The <c>access_relinquished</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AccessRelinquished(AuditLogEventAccessRelinquishedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "access_relinquished";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AccessRelinquished"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventAccessRelinquishedVariant value) =>
        new AccessRelinquished(value);

    /// <summary>The <c>access_request_expired</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AccessRequestExpired(AuditLogEventAccessRequestExpiredVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "access_request_expired";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AccessRequestExpired"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventAccessRequestExpiredVariant value) =>
        new AccessRequestExpired(value);

    /// <summary>The <c>access_request_applied</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AccessRequestApplied(AuditLogEventAccessRequestAppliedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "access_request_applied";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AccessRequestApplied"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventAccessRequestAppliedVariant value) =>
        new AccessRequestApplied(value);

    /// <summary>The <c>access_request_apply_failed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AccessRequestApplyFailed(AuditLogEventAccessRequestApplyFailedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "access_request_apply_failed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AccessRequestApplyFailed"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventAccessRequestApplyFailedVariant value) =>
        new AccessRequestApplyFailed(value);

    /// <summary>The <c>access_request_retried</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AccessRequestRetried(AuditLogEventAccessRequestRetriedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "access_request_retried";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AccessRequestRetried"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventAccessRequestRetriedVariant value) =>
        new AccessRequestRetried(value);

    /// <summary>The <c>access_request_escalated</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AccessRequestEscalated(AuditLogEventAccessRequestEscalatedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "access_request_escalated";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AccessRequestEscalated"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventAccessRequestEscalatedVariant value) =>
        new AccessRequestEscalated(value);

    /// <summary>The <c>access_request_platform_approved</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AccessRequestPlatformApproved(AuditLogEventAccessRequestPlatformApprovedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "access_request_platform_approved";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AccessRequestPlatformApproved"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventAccessRequestPlatformApprovedVariant value) =>
        new AccessRequestPlatformApproved(value);

    /// <summary>The <c>quota_temporary_raise_reverted</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record QuotaTemporaryRaiseReverted(AuditLogEventQuotaTemporaryRaiseRevertedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "quota_temporary_raise_reverted";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="QuotaTemporaryRaiseReverted"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventQuotaTemporaryRaiseRevertedVariant value) =>
        new QuotaTemporaryRaiseReverted(value);

    /// <summary>The <c>approval_rule_changed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ApprovalRuleChanged(AuditLogEventApprovalRuleChangedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "approval_rule_changed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ApprovalRuleChanged"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventApprovalRuleChangedVariant value) =>
        new ApprovalRuleChanged(value);

    /// <summary>The <c>temporary_grant_expired</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record TemporaryGrantExpired(AuditLogEventTemporaryGrantExpiredVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "temporary_grant_expired";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="TemporaryGrantExpired"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventTemporaryGrantExpiredVariant value) =>
        new TemporaryGrantExpired(value);

    /// <summary>The <c>direct_access_change_bypassed_rule</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record DirectAccessChangeBypassedRule(AuditLogEventDirectAccessChangeBypassedRuleVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "direct_access_change_bypassed_rule";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="DirectAccessChangeBypassedRule"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventDirectAccessChangeBypassedRuleVariant value) =>
        new DirectAccessChangeBypassedRule(value);

    /// <summary>The <c>direct_access_changed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record DirectAccessChanged(AuditLogEventDirectAccessChangedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "direct_access_changed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="DirectAccessChanged"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventDirectAccessChangedVariant value) =>
        new DirectAccessChanged(value);

    /// <summary>The <c>direct_access_change_acknowledged</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record DirectAccessChangeAcknowledged(AuditLogEventDirectAccessChangeAcknowledgedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "direct_access_change_acknowledged";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="DirectAccessChangeAcknowledged"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventDirectAccessChangeAcknowledgedVariant value) =>
        new DirectAccessChangeAcknowledged(value);

    /// <summary>The <c>service_account_sponsor_changed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ServiceAccountSponsorChanged(AuditLogEventServiceAccountSponsorChangedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "service_account_sponsor_changed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ServiceAccountSponsorChanged"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventServiceAccountSponsorChangedVariant value) =>
        new ServiceAccountSponsorChanged(value);

    /// <summary>The <c>service_account_sponsor_lost</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ServiceAccountSponsorLost(AuditLogEventServiceAccountSponsorLostVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "service_account_sponsor_lost";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ServiceAccountSponsorLost"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventServiceAccountSponsorLostVariant value) =>
        new ServiceAccountSponsorLost(value);

    /// <summary>The <c>sponsored_access_removed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record SponsoredAccessRemoved(AuditLogEventSponsoredAccessRemovedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "sponsored_access_removed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="SponsoredAccessRemoved"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventSponsoredAccessRemovedVariant value) =>
        new SponsoredAccessRemoved(value);

    /// <summary>The <c>environment_classified</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record EnvironmentClassified(AuditLogEventEnvironmentClassifiedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "environment_classified";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="EnvironmentClassified"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventEnvironmentClassifiedVariant value) =>
        new EnvironmentClassified(value);

    /// <summary>The <c>log_investigation</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record LogInvestigation(AuditLogEventLogInvestigationVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "log_investigation";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="LogInvestigation"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventLogInvestigationVariant value) =>
        new LogInvestigation(value);

    /// <summary>The <c>code_session_action</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record CodeSessionAction(AuditLogEventCodeSessionActionVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "code_session_action";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="CodeSessionAction"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventCodeSessionActionVariant value) =>
        new CodeSessionAction(value);

    /// <summary>The <c>argocd_connection_changed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ArgocdConnectionChanged(AuditLogEventArgocdConnectionChangedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "argocd_connection_changed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ArgocdConnectionChanged"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventArgocdConnectionChangedVariant value) =>
        new ArgocdConnectionChanged(value);

    /// <summary>The <c>argocd_sync_requested</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ArgocdSyncRequested(AuditLogEventArgocdSyncRequestedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "argocd_sync_requested";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ArgocdSyncRequested"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventArgocdSyncRequestedVariant value) =>
        new ArgocdSyncRequested(value);

    /// <summary>The <c>argocd_auto_sync_paused</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ArgocdAutoSyncPaused(AuditLogEventArgocdAutoSyncPausedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "argocd_auto_sync_paused";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ArgocdAutoSyncPaused"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventArgocdAutoSyncPausedVariant value) =>
        new ArgocdAutoSyncPaused(value);

    /// <summary>The <c>argocd_auto_sync_resumed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ArgocdAutoSyncResumed(AuditLogEventArgocdAutoSyncResumedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "argocd_auto_sync_resumed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ArgocdAutoSyncResumed"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventArgocdAutoSyncResumedVariant value) =>
        new ArgocdAutoSyncResumed(value);

    /// <summary>The <c>argocd_revision_changed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ArgocdRevisionChanged(AuditLogEventArgocdRevisionChangedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "argocd_revision_changed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ArgocdRevisionChanged"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventArgocdRevisionChangedVariant value) =>
        new ArgocdRevisionChanged(value);

    /// <summary>The <c>argocd_application_deleted</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ArgocdApplicationDeleted(AuditLogEventArgocdApplicationDeletedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "argocd_application_deleted";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ArgocdApplicationDeleted"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventArgocdApplicationDeletedVariant value) =>
        new ArgocdApplicationDeleted(value);

    /// <summary>The <c>mcp_tool_call</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record McpToolCall(AuditLogEventMcpToolCallVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "mcp_tool_call";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="McpToolCall"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventMcpToolCallVariant value) => new McpToolCall(value);

    /// <summary>The <c>mcp_gateway_call</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record McpGatewayCall(AuditLogEventMcpGatewayCallVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "mcp_gateway_call";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="McpGatewayCall"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventMcpGatewayCallVariant value) =>
        new McpGatewayCall(value);

    /// <summary>The <c>federation_peer_call</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record FederationPeerCall(AuditLogEventFederationPeerCallVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "federation_peer_call";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="FederationPeerCall"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventFederationPeerCallVariant value) =>
        new FederationPeerCall(value);

    /// <summary>The <c>security_rule_changed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record SecurityRuleChanged(AuditLogEventSecurityRuleChangedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "security_rule_changed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="SecurityRuleChanged"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventSecurityRuleChangedVariant value) =>
        new SecurityRuleChanged(value);

    /// <summary>The <c>cve_rule_changed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record CveRuleChanged(AuditLogEventCveRuleChangedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "cve_rule_changed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="CveRuleChanged"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventCveRuleChangedVariant value) =>
        new CveRuleChanged(value);

    /// <summary>The <c>workload_vulnerabilities_exported</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record WorkloadVulnerabilitiesExported(AuditLogEventWorkloadVulnerabilitiesExportedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "workload_vulnerabilities_exported";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="WorkloadVulnerabilitiesExported"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventWorkloadVulnerabilitiesExportedVariant value) =>
        new WorkloadVulnerabilitiesExported(value);

    /// <summary>The <c>mcp_server_changed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record McpServerChanged(AuditLogEventMcpServerChangedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "mcp_server_changed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="McpServerChanged"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventMcpServerChangedVariant value) =>
        new McpServerChanged(value);

    /// <summary>The <c>tags_rewrite</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record TagsRewrite(AuditLogEventTagsRewriteVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "tags_rewrite";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="TagsRewrite"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventTagsRewriteVariant value) => new TagsRewrite(value);

    /// <summary>The <c>egress_list_changed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record EgressListChanged(AuditLogEventEgressListChangedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "egress_list_changed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="EgressListChanged"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventEgressListChangedVariant value) =>
        new EgressListChanged(value);

    /// <summary>The <c>egress_item_reviewed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record EgressItemReviewed(AuditLogEventEgressItemReviewedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "egress_item_reviewed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="EgressItemReviewed"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventEgressItemReviewedVariant value) =>
        new EgressItemReviewed(value);

    /// <summary>The <c>egress_organization_list_changed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record EgressOrganizationListChanged(AuditLogEventEgressOrganizationListChangedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "egress_organization_list_changed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="EgressOrganizationListChanged"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventEgressOrganizationListChangedVariant value) =>
        new EgressOrganizationListChanged(value);

    /// <summary>The <c>egress_environment_list_changed</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record EgressEnvironmentListChanged(AuditLogEventEgressEnvironmentListChangedVariant Value)
        : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "egress_environment_list_changed";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="EgressEnvironmentListChanged"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventEgressEnvironmentListChangedVariant value) =>
        new EgressEnvironmentListChanged(value);

    /// <summary>The <c>egress_offer_accepted</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record EgressOfferAccepted(AuditLogEventEgressOfferAcceptedVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "egress_offer_accepted";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="EgressOfferAccepted"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventEgressOfferAcceptedVariant value) =>
        new EgressOfferAccepted(value);

    /// <summary>The <c>egress_entry_expiring</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record EgressEntryExpiring(AuditLogEventEgressEntryExpiringVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "egress_entry_expiring";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="EgressEntryExpiring"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventEgressEntryExpiringVariant value) =>
        new EgressEntryExpiring(value);

    /// <summary>The <c>egress_entry_expired</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record EgressEntryExpired(AuditLogEventEgressEntryExpiredVariant Value) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => "egress_entry_expired";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="EgressEntryExpired"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator AuditLogEvent(AuditLogEventEgressEntryExpiredVariant value) =>
        new EgressEntryExpired(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : AuditLogEvent
    {
        /// <inheritdoc/>
        public override string Type => Tag;

        /// <inheritdoc/>
        public bool Equals(Unrecognized? other) =>
            other is not null
            && base.Equals(other)
            && Tag == other.Tag
            && global::Hyperfluid.Equality.Equal(Raw, other.Raw);

        /// <inheritdoc/>
        public override int GetHashCode() => HashCode.Combine(base.GetHashCode(), Tag);
    }
}

internal sealed class AuditLogEventConverter : JsonConverter<AuditLogEvent>
{
    public override AuditLogEvent Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "data_dock_opa_evaluation" => new AuditLogEvent.DataDockOpaEvaluation(
                Json.Deserialize<AuditLogEventDataDockOpaEvaluationVariant>(root, options)
            ),
            "security_decision" => new AuditLogEvent.SecurityDecision(
                Json.Deserialize<AuditLogEventSecurityDecisionVariant>(root, options)
            ),
            "console_authz_decision" => new AuditLogEvent.ConsoleAuthzDecision(
                Json.Deserialize<AuditLogEventConsoleAuthzDecisionVariant>(root, options)
            ),
            "s3_gateway_decision" => new AuditLogEvent.S3GatewayDecision(
                Json.Deserialize<AuditLogEventS3GatewayDecisionVariant>(root, options)
            ),
            "s3_gateway_session_issued" => new AuditLogEvent.S3GatewaySessionIssued(
                Json.Deserialize<AuditLogEventS3GatewaySessionIssuedVariant>(root, options)
            ),
            "s3_gateway_gate_denied" => new AuditLogEvent.S3GatewayGateDenied(
                Json.Deserialize<AuditLogEventS3GatewayGateDeniedVariant>(root, options)
            ),
            "s3_gateway_access_summary" => new AuditLogEvent.S3GatewayAccessSummary(
                Json.Deserialize<AuditLogEventS3GatewayAccessSummaryVariant>(root, options)
            ),
            "s3_gateway_delegated" => new AuditLogEvent.S3GatewayDelegated(
                Json.Deserialize<AuditLogEventS3GatewayDelegatedVariant>(root, options)
            ),
            "sftp_session" => new AuditLogEvent.SftpSession(
                Json.Deserialize<AuditLogEventSftpSessionVariant>(root, options)
            ),
            "authz_organization_policy_revoked" => new AuditLogEvent.AuthzOrganizationPolicyRevoked(
                Json.Deserialize<AuditLogEventAuthzOrganizationPolicyRevokedVariant>(root, options)
            ),
            "authz_break_glass_used" => new AuditLogEvent.AuthzBreakGlassUsed(
                Json.Deserialize<AuditLogEventAuthzBreakGlassUsedVariant>(root, options)
            ),
            "platform_admin_action" => new AuditLogEvent.PlatformAdminAction(
                Json.Deserialize<AuditLogEventPlatformAdminActionVariant>(root, options)
            ),
            "runtime_security_alert" => new AuditLogEvent.RuntimeSecurityAlert(
                Json.Deserialize<AuditLogEventRuntimeSecurityAlertVariant>(root, options)
            ),
            "trino_query_completed" => new AuditLogEvent.TrinoQueryCompleted(
                Json.Deserialize<AuditLogEventTrinoQueryCompletedVariant>(root, options)
            ),
            "workstation_agent_request" => new AuditLogEvent.WorkstationAgentRequest(
                Json.Deserialize<AuditLogEventWorkstationAgentRequestVariant>(root, options)
            ),
            "workstation_terminal_command" => new AuditLogEvent.WorkstationTerminalCommand(
                Json.Deserialize<AuditLogEventWorkstationTerminalCommandVariant>(root, options)
            ),
            "workstation_preview_session" => new AuditLogEvent.WorkstationPreviewSession(
                Json.Deserialize<AuditLogEventWorkstationPreviewSessionVariant>(root, options)
            ),
            "workstation_file_access" => new AuditLogEvent.WorkstationFileAccess(
                Json.Deserialize<AuditLogEventWorkstationFileAccessVariant>(root, options)
            ),
            "managed_postgresql_import_created" => new AuditLogEvent.ManagedPostgresqlImportCreated(
                Json.Deserialize<AuditLogEventManagedPostgresqlImportCreatedVariant>(root, options)
            ),
            "virtual_machine_console_session" => new AuditLogEvent.VirtualMachineConsoleSession(
                Json.Deserialize<AuditLogEventVirtualMachineConsoleSessionVariant>(root, options)
            ),
            "container_app_image_synced" => new AuditLogEvent.ContainerAppImageSynced(
                Json.Deserialize<AuditLogEventContainerAppImageSyncedVariant>(root, options)
            ),
            "object_storage_owner_key_revealed" => new AuditLogEvent.ObjectStorageOwnerKeyRevealed(
                Json.Deserialize<AuditLogEventObjectStorageOwnerKeyRevealedVariant>(root, options)
            ),
            "object_storage_usage_collected" => new AuditLogEvent.ObjectStorageUsageCollected(
                Json.Deserialize<AuditLogEventObjectStorageUsageCollectedVariant>(root, options)
            ),
            "object_storage_replicated" => new AuditLogEvent.ObjectStorageReplicated(
                Json.Deserialize<AuditLogEventObjectStorageReplicatedVariant>(root, options)
            ),
            "scm_credential_changed" => new AuditLogEvent.ScmCredentialChanged(
                Json.Deserialize<AuditLogEventScmCredentialChangedVariant>(root, options)
            ),
            "ai_agent_matrix_relogin_requested" => new AuditLogEvent.AiAgentMatrixReloginRequested(
                Json.Deserialize<AuditLogEventAiAgentMatrixReloginRequestedVariant>(root, options)
            ),
            "matrix_bot_relogin_requested" => new AuditLogEvent.MatrixBotReloginRequested(
                Json.Deserialize<AuditLogEventMatrixBotReloginRequestedVariant>(root, options)
            ),
            "volume_backup_workspace_accessed" => new AuditLogEvent.VolumeBackupWorkspaceAccessed(
                Json.Deserialize<AuditLogEventVolumeBackupWorkspaceAccessedVariant>(root, options)
            ),
            "volume_backup_action" => new AuditLogEvent.VolumeBackupAction(
                Json.Deserialize<AuditLogEventVolumeBackupActionVariant>(root, options)
            ),
            "service_link_created" => new AuditLogEvent.ServiceLinkCreated(
                Json.Deserialize<AuditLogEventServiceLinkCreatedVariant>(root, options)
            ),
            "service_link_deleted" => new AuditLogEvent.ServiceLinkDeleted(
                Json.Deserialize<AuditLogEventServiceLinkDeletedVariant>(root, options)
            ),
            "network_edge_cut" => new AuditLogEvent.NetworkEdgeCut(
                Json.Deserialize<AuditLogEventNetworkEdgeCutVariant>(root, options)
            ),
            "network_edge_restored" => new AuditLogEvent.NetworkEdgeRestored(
                Json.Deserialize<AuditLogEventNetworkEdgeRestoredVariant>(root, options)
            ),
            "volume_lifecycle" => new AuditLogEvent.VolumeLifecycle(
                Json.Deserialize<AuditLogEventVolumeLifecycleVariant>(root, options)
            ),
            "virtual_machine_change" => new AuditLogEvent.VirtualMachineChange(
                Json.Deserialize<AuditLogEventVirtualMachineChangeVariant>(root, options)
            ),
            "archive_transfer" => new AuditLogEvent.ArchiveTransfer(
                Json.Deserialize<AuditLogEventArchiveTransferVariant>(root, options)
            ),
            "bucket_objects_copy" => new AuditLogEvent.BucketObjectsCopy(
                Json.Deserialize<AuditLogEventBucketObjectsCopyVariant>(root, options)
            ),
            "bucket_objects_move" => new AuditLogEvent.BucketObjectsMove(
                Json.Deserialize<AuditLogEventBucketObjectsMoveVariant>(root, options)
            ),
            "port_forward" => new AuditLogEvent.PortForward(
                Json.Deserialize<AuditLogEventPortForwardVariant>(root, options)
            ),
            "platform_uplink_event" => new AuditLogEvent.PlatformUplinkEvent(
                Json.Deserialize<AuditLogEventPlatformUplinkEventVariant>(root, options)
            ),
            "service_account_credentials_issued" => new AuditLogEvent.ServiceAccountCredentialsIssued(
                Json.Deserialize<AuditLogEventServiceAccountCredentialsIssuedVariant>(root, options)
            ),
            "kafka_data_plane" => new AuditLogEvent.KafkaDataPlane(
                Json.Deserialize<AuditLogEventKafkaDataPlaneVariant>(root, options)
            ),
            "red_team_repository_registered" => new AuditLogEvent.RedTeamRepositoryRegistered(
                Json.Deserialize<AuditLogEventRedTeamRepositoryRegisteredVariant>(root, options)
            ),
            "red_team_run_requested" => new AuditLogEvent.RedTeamRunRequested(
                Json.Deserialize<AuditLogEventRedTeamRunRequestedVariant>(root, options)
            ),
            "red_team_run_cancelled" => new AuditLogEvent.RedTeamRunCancelled(
                Json.Deserialize<AuditLogEventRedTeamRunCancelledVariant>(root, options)
            ),
            "red_team_finding_triaged" => new AuditLogEvent.RedTeamFindingTriaged(
                Json.Deserialize<AuditLogEventRedTeamFindingTriagedVariant>(root, options)
            ),
            "red_team_findings_exported" => new AuditLogEvent.RedTeamFindingsExported(
                Json.Deserialize<AuditLogEventRedTeamFindingsExportedVariant>(root, options)
            ),
            "red_team_finding_handed_off" => new AuditLogEvent.RedTeamFindingHandedOff(
                Json.Deserialize<AuditLogEventRedTeamFindingHandedOffVariant>(root, options)
            ),
            "red_team_settings_changed" => new AuditLogEvent.RedTeamSettingsChanged(
                Json.Deserialize<AuditLogEventRedTeamSettingsChangedVariant>(root, options)
            ),
            "red_team_schedule_disabled" => new AuditLogEvent.RedTeamScheduleDisabled(
                Json.Deserialize<AuditLogEventRedTeamScheduleDisabledVariant>(root, options)
            ),
            "manifests_applied" => new AuditLogEvent.ManifestsApplied(
                Json.Deserialize<AuditLogEventManifestsAppliedVariant>(root, options)
            ),
            "helm_conversion_repository_registered" => new AuditLogEvent.HelmConversionRepositoryRegistered(
                Json.Deserialize<AuditLogEventHelmConversionRepositoryRegisteredVariant>(root, options)
            ),
            "helm_conversion_repository_deleted" => new AuditLogEvent.HelmConversionRepositoryDeleted(
                Json.Deserialize<AuditLogEventHelmConversionRepositoryDeletedVariant>(root, options)
            ),
            "helm_conversion_pull_requests_consent" => new AuditLogEvent.HelmConversionPullRequestsConsent(
                Json.Deserialize<AuditLogEventHelmConversionPullRequestsConsentVariant>(root, options)
            ),
            "helm_conversion_settings_updated" => new AuditLogEvent.HelmConversionSettingsUpdated(
                Json.Deserialize<AuditLogEventHelmConversionSettingsUpdatedVariant>(root, options)
            ),
            "helm_conversion_run_started" => new AuditLogEvent.HelmConversionRunStarted(
                Json.Deserialize<AuditLogEventHelmConversionRunStartedVariant>(root, options)
            ),
            "helm_conversion_run_cancelled" => new AuditLogEvent.HelmConversionRunCancelled(
                Json.Deserialize<AuditLogEventHelmConversionRunCancelledVariant>(root, options)
            ),
            "helm_conversion_delivery_attempted" => new AuditLogEvent.HelmConversionDeliveryAttempted(
                Json.Deserialize<AuditLogEventHelmConversionDeliveryAttemptedVariant>(root, options)
            ),
            "helm_conversion_branch_pushed" => new AuditLogEvent.HelmConversionBranchPushed(
                Json.Deserialize<AuditLogEventHelmConversionBranchPushedVariant>(root, options)
            ),
            "helm_conversion_pull_request_opened" => new AuditLogEvent.HelmConversionPullRequestOpened(
                Json.Deserialize<AuditLogEventHelmConversionPullRequestOpenedVariant>(root, options)
            ),
            "helm_conversion_delivery_failed" => new AuditLogEvent.HelmConversionDeliveryFailed(
                Json.Deserialize<AuditLogEventHelmConversionDeliveryFailedVariant>(root, options)
            ),
            "bucket_created" => new AuditLogEvent.BucketCreated(
                Json.Deserialize<AuditLogEventBucketCreatedVariant>(root, options)
            ),
            "bucket_object_lock_updated" => new AuditLogEvent.BucketObjectLockUpdated(
                Json.Deserialize<AuditLogEventBucketObjectLockUpdatedVariant>(root, options)
            ),
            "bucket_lifecycle_updated" => new AuditLogEvent.BucketLifecycleUpdated(
                Json.Deserialize<AuditLogEventBucketLifecycleUpdatedVariant>(root, options)
            ),
            "sftp_exposure_changed" => new AuditLogEvent.SftpExposureChanged(
                Json.Deserialize<AuditLogEventSftpExposureChangedVariant>(root, options)
            ),
            "sftp_account_created" => new AuditLogEvent.SftpAccountCreated(
                Json.Deserialize<AuditLogEventSftpAccountCreatedVariant>(root, options)
            ),
            "sftp_account_deleted" => new AuditLogEvent.SftpAccountDeleted(
                Json.Deserialize<AuditLogEventSftpAccountDeletedVariant>(root, options)
            ),
            "sftp_account_updated" => new AuditLogEvent.SftpAccountUpdated(
                Json.Deserialize<AuditLogEventSftpAccountUpdatedVariant>(root, options)
            ),
            "sftp_key_added" => new AuditLogEvent.SftpKeyAdded(
                Json.Deserialize<AuditLogEventSftpKeyAddedVariant>(root, options)
            ),
            "sftp_key_revoked" => new AuditLogEvent.SftpKeyRevoked(
                Json.Deserialize<AuditLogEventSftpKeyRevokedVariant>(root, options)
            ),
            "managed_postgresql_identity_login_enrolled" => new AuditLogEvent.ManagedPostgresqlIdentityLoginEnrolled(
                Json.Deserialize<AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant>(root, options)
            ),
            "managed_postgresql_identity_login_unenrolled" =>
                new AuditLogEvent.ManagedPostgresqlIdentityLoginUnenrolled(
                    Json.Deserialize<AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant>(root, options)
                ),
            "managed_postgresql_identity_role_password_cleared" =>
                new AuditLogEvent.ManagedPostgresqlIdentityRolePasswordCleared(
                    Json.Deserialize<AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant>(root, options)
                ),
            "managed_postgresql_temporary_password_issued" =>
                new AuditLogEvent.ManagedPostgresqlTemporaryPasswordIssued(
                    Json.Deserialize<AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant>(root, options)
                ),
            "managed_postgresql_temporary_password_revoked" =>
                new AuditLogEvent.ManagedPostgresqlTemporaryPasswordRevoked(
                    Json.Deserialize<AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant>(root, options)
                ),
            "yggdrasil_process" => new AuditLogEvent.YggdrasilProcess(
                Json.Deserialize<AuditLogEventYggdrasilProcessVariant>(root, options)
            ),
            "virtual_desktop_session" => new AuditLogEvent.VirtualDesktopSession(
                Json.Deserialize<AuditLogEventVirtualDesktopSessionVariant>(root, options)
            ),
            "virtual_desktop_transport" => new AuditLogEvent.VirtualDesktopTransport(
                Json.Deserialize<AuditLogEventVirtualDesktopTransportVariant>(root, options)
            ),
            "virtual_desktop_channel_rules" => new AuditLogEvent.VirtualDesktopChannelRules(
                Json.Deserialize<AuditLogEventVirtualDesktopChannelRulesVariant>(root, options)
            ),
            "virtual_desktop_channel" => new AuditLogEvent.VirtualDesktopChannel(
                Json.Deserialize<AuditLogEventVirtualDesktopChannelVariant>(root, options)
            ),
            "access_request_created" => new AuditLogEvent.AccessRequestCreated(
                Json.Deserialize<AuditLogEventAccessRequestCreatedVariant>(root, options)
            ),
            "access_request_approved" => new AuditLogEvent.AccessRequestApproved(
                Json.Deserialize<AuditLogEventAccessRequestApprovedVariant>(root, options)
            ),
            "access_request_approval_invalidated" => new AuditLogEvent.AccessRequestApprovalInvalidated(
                Json.Deserialize<AuditLogEventAccessRequestApprovalInvalidatedVariant>(root, options)
            ),
            "access_request_narrowed" => new AuditLogEvent.AccessRequestNarrowed(
                Json.Deserialize<AuditLogEventAccessRequestNarrowedVariant>(root, options)
            ),
            "access_request_rejected" => new AuditLogEvent.AccessRequestRejected(
                Json.Deserialize<AuditLogEventAccessRequestRejectedVariant>(root, options)
            ),
            "access_request_cancelled" => new AuditLogEvent.AccessRequestCancelled(
                Json.Deserialize<AuditLogEventAccessRequestCancelledVariant>(root, options)
            ),
            "access_request_replaced" => new AuditLogEvent.AccessRequestReplaced(
                Json.Deserialize<AuditLogEventAccessRequestReplacedVariant>(root, options)
            ),
            "access_relinquished" => new AuditLogEvent.AccessRelinquished(
                Json.Deserialize<AuditLogEventAccessRelinquishedVariant>(root, options)
            ),
            "access_request_expired" => new AuditLogEvent.AccessRequestExpired(
                Json.Deserialize<AuditLogEventAccessRequestExpiredVariant>(root, options)
            ),
            "access_request_applied" => new AuditLogEvent.AccessRequestApplied(
                Json.Deserialize<AuditLogEventAccessRequestAppliedVariant>(root, options)
            ),
            "access_request_apply_failed" => new AuditLogEvent.AccessRequestApplyFailed(
                Json.Deserialize<AuditLogEventAccessRequestApplyFailedVariant>(root, options)
            ),
            "access_request_retried" => new AuditLogEvent.AccessRequestRetried(
                Json.Deserialize<AuditLogEventAccessRequestRetriedVariant>(root, options)
            ),
            "access_request_escalated" => new AuditLogEvent.AccessRequestEscalated(
                Json.Deserialize<AuditLogEventAccessRequestEscalatedVariant>(root, options)
            ),
            "access_request_platform_approved" => new AuditLogEvent.AccessRequestPlatformApproved(
                Json.Deserialize<AuditLogEventAccessRequestPlatformApprovedVariant>(root, options)
            ),
            "quota_temporary_raise_reverted" => new AuditLogEvent.QuotaTemporaryRaiseReverted(
                Json.Deserialize<AuditLogEventQuotaTemporaryRaiseRevertedVariant>(root, options)
            ),
            "approval_rule_changed" => new AuditLogEvent.ApprovalRuleChanged(
                Json.Deserialize<AuditLogEventApprovalRuleChangedVariant>(root, options)
            ),
            "temporary_grant_expired" => new AuditLogEvent.TemporaryGrantExpired(
                Json.Deserialize<AuditLogEventTemporaryGrantExpiredVariant>(root, options)
            ),
            "direct_access_change_bypassed_rule" => new AuditLogEvent.DirectAccessChangeBypassedRule(
                Json.Deserialize<AuditLogEventDirectAccessChangeBypassedRuleVariant>(root, options)
            ),
            "direct_access_changed" => new AuditLogEvent.DirectAccessChanged(
                Json.Deserialize<AuditLogEventDirectAccessChangedVariant>(root, options)
            ),
            "direct_access_change_acknowledged" => new AuditLogEvent.DirectAccessChangeAcknowledged(
                Json.Deserialize<AuditLogEventDirectAccessChangeAcknowledgedVariant>(root, options)
            ),
            "service_account_sponsor_changed" => new AuditLogEvent.ServiceAccountSponsorChanged(
                Json.Deserialize<AuditLogEventServiceAccountSponsorChangedVariant>(root, options)
            ),
            "service_account_sponsor_lost" => new AuditLogEvent.ServiceAccountSponsorLost(
                Json.Deserialize<AuditLogEventServiceAccountSponsorLostVariant>(root, options)
            ),
            "sponsored_access_removed" => new AuditLogEvent.SponsoredAccessRemoved(
                Json.Deserialize<AuditLogEventSponsoredAccessRemovedVariant>(root, options)
            ),
            "environment_classified" => new AuditLogEvent.EnvironmentClassified(
                Json.Deserialize<AuditLogEventEnvironmentClassifiedVariant>(root, options)
            ),
            "log_investigation" => new AuditLogEvent.LogInvestigation(
                Json.Deserialize<AuditLogEventLogInvestigationVariant>(root, options)
            ),
            "code_session_action" => new AuditLogEvent.CodeSessionAction(
                Json.Deserialize<AuditLogEventCodeSessionActionVariant>(root, options)
            ),
            "argocd_connection_changed" => new AuditLogEvent.ArgocdConnectionChanged(
                Json.Deserialize<AuditLogEventArgocdConnectionChangedVariant>(root, options)
            ),
            "argocd_sync_requested" => new AuditLogEvent.ArgocdSyncRequested(
                Json.Deserialize<AuditLogEventArgocdSyncRequestedVariant>(root, options)
            ),
            "argocd_auto_sync_paused" => new AuditLogEvent.ArgocdAutoSyncPaused(
                Json.Deserialize<AuditLogEventArgocdAutoSyncPausedVariant>(root, options)
            ),
            "argocd_auto_sync_resumed" => new AuditLogEvent.ArgocdAutoSyncResumed(
                Json.Deserialize<AuditLogEventArgocdAutoSyncResumedVariant>(root, options)
            ),
            "argocd_revision_changed" => new AuditLogEvent.ArgocdRevisionChanged(
                Json.Deserialize<AuditLogEventArgocdRevisionChangedVariant>(root, options)
            ),
            "argocd_application_deleted" => new AuditLogEvent.ArgocdApplicationDeleted(
                Json.Deserialize<AuditLogEventArgocdApplicationDeletedVariant>(root, options)
            ),
            "mcp_tool_call" => new AuditLogEvent.McpToolCall(
                Json.Deserialize<AuditLogEventMcpToolCallVariant>(root, options)
            ),
            "mcp_gateway_call" => new AuditLogEvent.McpGatewayCall(
                Json.Deserialize<AuditLogEventMcpGatewayCallVariant>(root, options)
            ),
            "federation_peer_call" => new AuditLogEvent.FederationPeerCall(
                Json.Deserialize<AuditLogEventFederationPeerCallVariant>(root, options)
            ),
            "security_rule_changed" => new AuditLogEvent.SecurityRuleChanged(
                Json.Deserialize<AuditLogEventSecurityRuleChangedVariant>(root, options)
            ),
            "cve_rule_changed" => new AuditLogEvent.CveRuleChanged(
                Json.Deserialize<AuditLogEventCveRuleChangedVariant>(root, options)
            ),
            "workload_vulnerabilities_exported" => new AuditLogEvent.WorkloadVulnerabilitiesExported(
                Json.Deserialize<AuditLogEventWorkloadVulnerabilitiesExportedVariant>(root, options)
            ),
            "mcp_server_changed" => new AuditLogEvent.McpServerChanged(
                Json.Deserialize<AuditLogEventMcpServerChangedVariant>(root, options)
            ),
            "tags_rewrite" => new AuditLogEvent.TagsRewrite(
                Json.Deserialize<AuditLogEventTagsRewriteVariant>(root, options)
            ),
            "egress_list_changed" => new AuditLogEvent.EgressListChanged(
                Json.Deserialize<AuditLogEventEgressListChangedVariant>(root, options)
            ),
            "egress_item_reviewed" => new AuditLogEvent.EgressItemReviewed(
                Json.Deserialize<AuditLogEventEgressItemReviewedVariant>(root, options)
            ),
            "egress_organization_list_changed" => new AuditLogEvent.EgressOrganizationListChanged(
                Json.Deserialize<AuditLogEventEgressOrganizationListChangedVariant>(root, options)
            ),
            "egress_environment_list_changed" => new AuditLogEvent.EgressEnvironmentListChanged(
                Json.Deserialize<AuditLogEventEgressEnvironmentListChangedVariant>(root, options)
            ),
            "egress_offer_accepted" => new AuditLogEvent.EgressOfferAccepted(
                Json.Deserialize<AuditLogEventEgressOfferAcceptedVariant>(root, options)
            ),
            "egress_entry_expiring" => new AuditLogEvent.EgressEntryExpiring(
                Json.Deserialize<AuditLogEventEgressEntryExpiringVariant>(root, options)
            ),
            "egress_entry_expired" => new AuditLogEvent.EgressEntryExpired(
                Json.Deserialize<AuditLogEventEgressEntryExpiredVariant>(root, options)
            ),
            var tag => new AuditLogEvent.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, AuditLogEvent value, JsonSerializerOptions options)
    {
        if (value is AuditLogEvent.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case AuditLogEvent.DataDockOpaEvaluation variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.SecurityDecision variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ConsoleAuthzDecision variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.S3GatewayDecision variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.S3GatewaySessionIssued variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.S3GatewayGateDenied variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.S3GatewayAccessSummary variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.S3GatewayDelegated variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.SftpSession variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.AuthzOrganizationPolicyRevoked variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.AuthzBreakGlassUsed variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.PlatformAdminAction variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.RuntimeSecurityAlert variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.TrinoQueryCompleted variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.WorkstationAgentRequest variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.WorkstationTerminalCommand variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.WorkstationPreviewSession variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.WorkstationFileAccess variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ManagedPostgresqlImportCreated variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.VirtualMachineConsoleSession variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ContainerAppImageSynced variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ObjectStorageOwnerKeyRevealed variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ObjectStorageUsageCollected variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ObjectStorageReplicated variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ScmCredentialChanged variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.AiAgentMatrixReloginRequested variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.MatrixBotReloginRequested variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.VolumeBackupWorkspaceAccessed variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.VolumeBackupAction variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ServiceLinkCreated variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ServiceLinkDeleted variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.NetworkEdgeCut variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.NetworkEdgeRestored variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.VolumeLifecycle variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.VirtualMachineChange variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ArchiveTransfer variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.BucketObjectsCopy variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.BucketObjectsMove variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.PortForward variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.PlatformUplinkEvent variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ServiceAccountCredentialsIssued variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.KafkaDataPlane variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.RedTeamRepositoryRegistered variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.RedTeamRunRequested variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.RedTeamRunCancelled variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.RedTeamFindingTriaged variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.RedTeamFindingsExported variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.RedTeamFindingHandedOff variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.RedTeamSettingsChanged variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.RedTeamScheduleDisabled variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ManifestsApplied variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.HelmConversionRepositoryRegistered variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.HelmConversionRepositoryDeleted variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.HelmConversionPullRequestsConsent variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.HelmConversionSettingsUpdated variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.HelmConversionRunStarted variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.HelmConversionRunCancelled variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.HelmConversionDeliveryAttempted variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.HelmConversionBranchPushed variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.HelmConversionPullRequestOpened variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.HelmConversionDeliveryFailed variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.BucketCreated variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.BucketObjectLockUpdated variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.BucketLifecycleUpdated variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.SftpExposureChanged variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.SftpAccountCreated variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.SftpAccountDeleted variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.SftpAccountUpdated variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.SftpKeyAdded variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.SftpKeyRevoked variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ManagedPostgresqlIdentityLoginEnrolled variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ManagedPostgresqlIdentityLoginUnenrolled variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ManagedPostgresqlIdentityRolePasswordCleared variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ManagedPostgresqlTemporaryPasswordIssued variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ManagedPostgresqlTemporaryPasswordRevoked variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.YggdrasilProcess variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.VirtualDesktopSession variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.VirtualDesktopTransport variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.VirtualDesktopChannelRules variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.VirtualDesktopChannel variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.AccessRequestCreated variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.AccessRequestApproved variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.AccessRequestApprovalInvalidated variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.AccessRequestNarrowed variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.AccessRequestRejected variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.AccessRequestCancelled variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.AccessRequestReplaced variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.AccessRelinquished variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.AccessRequestExpired variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.AccessRequestApplied variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.AccessRequestApplyFailed variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.AccessRequestRetried variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.AccessRequestEscalated variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.AccessRequestPlatformApproved variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.QuotaTemporaryRaiseReverted variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ApprovalRuleChanged variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.TemporaryGrantExpired variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.DirectAccessChangeBypassedRule variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.DirectAccessChanged variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.DirectAccessChangeAcknowledged variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ServiceAccountSponsorChanged variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ServiceAccountSponsorLost variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.SponsoredAccessRemoved variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.EnvironmentClassified variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.LogInvestigation variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.CodeSessionAction variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ArgocdConnectionChanged variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ArgocdSyncRequested variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ArgocdAutoSyncPaused variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ArgocdAutoSyncResumed variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ArgocdRevisionChanged variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.ArgocdApplicationDeleted variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.McpToolCall variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.McpGatewayCall variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.FederationPeerCall variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.SecurityRuleChanged variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.CveRuleChanged variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.WorkloadVulnerabilitiesExported variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.McpServerChanged variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.TagsRewrite variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.EgressListChanged variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.EgressItemReviewed variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.EgressOrganizationListChanged variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.EgressEnvironmentListChanged variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.EgressOfferAccepted variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.EgressEntryExpiring variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case AuditLogEvent.EgressEntryExpired variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
