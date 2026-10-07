// this file is @generated

export const AuditLogEventType = {
  DataDockOpaEvaluation: "data_dock_opa_evaluation",
  SecurityDecision: "security_decision",
  ConsoleAuthzDecision: "console_authz_decision",
  S3GatewayDecision: "s3_gateway_decision",
  AuthzOrganizationPolicyRevoked: "authz_organization_policy_revoked",
  AuthzBreakGlassUsed: "authz_break_glass_used",
  S3GatewaySessionIssued: "s3_gateway_session_issued",
  S3GatewayGateDenied: "s3_gateway_gate_denied",
  PlatformAdminAction: "platform_admin_action",
  RuntimeSecurityAlert: "runtime_security_alert",
  TrinoQueryCompleted: "trino_query_completed",
  WorkstationAgentRequest: "workstation_agent_request",
  WorkstationTerminalCommand: "workstation_terminal_command",
  WorkstationPreviewSession: "workstation_preview_session",
  ManagedPostgresqlImportCreated: "managed_postgresql_import_created",
} as const;
export type AuditLogEventType =
  | (typeof AuditLogEventType)[keyof typeof AuditLogEventType]
  | (string & {});

/** Converts `AuditLogEventType` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventTypeSerializer = {
  parse(json: any): AuditLogEventType {
    return json;
  },

  serialize(value: AuditLogEventType): any {
    return value;
  },
};
