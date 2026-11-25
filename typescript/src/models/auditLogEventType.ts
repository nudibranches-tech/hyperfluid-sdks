// this file is @generated
import { decodeString } from "../decode.js";

export const AuditLogEventType = {
  DataDockOpaEvaluation: "data_dock_opa_evaluation",
  SecurityDecision: "security_decision",
  ConsoleAuthzDecision: "console_authz_decision",
  S3GatewayDecision: "s3_gateway_decision",
  AuthzOrganizationPolicyRevoked: "authz_organization_policy_revoked",
  AuthzBreakGlassUsed: "authz_break_glass_used",
  S3GatewaySessionIssued: "s3_gateway_session_issued",
  S3GatewayGateDenied: "s3_gateway_gate_denied",
  S3GatewayAccessSummary: "s3_gateway_access_summary",
  S3GatewayDelegated: "s3_gateway_delegated",
  PlatformAdminAction: "platform_admin_action",
  RuntimeSecurityAlert: "runtime_security_alert",
  TrinoQueryCompleted: "trino_query_completed",
  WorkstationAgentRequest: "workstation_agent_request",
  WorkstationTerminalCommand: "workstation_terminal_command",
  WorkstationPreviewSession: "workstation_preview_session",
  WorkstationFileAccess: "workstation_file_access",
  ManagedPostgresqlImportCreated: "managed_postgresql_import_created",
  VirtualMachineConsoleSession: "virtual_machine_console_session",
  ContainerAppImageSynced: "container_app_image_synced",
  ObjectStorageOwnerKeyRevealed: "object_storage_owner_key_revealed",
  ObjectStorageUsageCollected: "object_storage_usage_collected",
  ObjectStorageReplicated: "object_storage_replicated",
  ScmCredentialChanged: "scm_credential_changed",
  AiAgentMatrixReloginRequested: "ai_agent_matrix_relogin_requested",
  MatrixBotReloginRequested: "matrix_bot_relogin_requested",
  VolumeBackupWorkspaceAccessed: "volume_backup_workspace_accessed",
  VolumeBackupAction: "volume_backup_action",
  ServiceLinkCreated: "service_link_created",
  ServiceLinkDeleted: "service_link_deleted",
  NetworkEdgeCut: "network_edge_cut",
  NetworkEdgeRestored: "network_edge_restored",
  VolumeLifecycle: "volume_lifecycle",
  PortForward: "port_forward",
  PlatformUplinkEvent: "platform_uplink_event",
  ServiceAccountCredentialsIssued: "service_account_credentials_issued",
  RedTeamRepositoryRegistered: "red_team_repository_registered",
  RedTeamRunRequested: "red_team_run_requested",
  RedTeamRunCancelled: "red_team_run_cancelled",
  RedTeamFindingTriaged: "red_team_finding_triaged",
  RedTeamFindingsExported: "red_team_findings_exported",
  RedTeamFindingHandedOff: "red_team_finding_handed_off",
  RedTeamSettingsChanged: "red_team_settings_changed",
  RedTeamScheduleDisabled: "red_team_schedule_disabled",
  BucketCreated: "bucket_created",
  BucketObjectLockUpdated: "bucket_object_lock_updated",
  BucketLifecycleUpdated: "bucket_lifecycle_updated",
} as const;
export type AuditLogEventType =
  (typeof AuditLogEventType)[keyof typeof AuditLogEventType];

/** Converts `AuditLogEventType` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventTypeSerializer = {
  parse(json: any, path = "$"): AuditLogEventType {
    return decodeString(json, path) as AuditLogEventType;
  },

  serialize(value: AuditLogEventType | (string & {})): any {
    return value;
  },
};
