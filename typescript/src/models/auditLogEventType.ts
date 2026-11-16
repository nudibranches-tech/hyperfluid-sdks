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
