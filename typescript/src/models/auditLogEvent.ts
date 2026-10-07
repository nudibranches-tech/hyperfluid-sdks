// this file is @generated
import {
  type AuditLogEventAuthzBreakGlassUsedVariant,
  AuditLogEventAuthzBreakGlassUsedVariantSerializer,
} from "./auditLogEventAuthzBreakGlassUsedVariant.js";
import {
  type AuditLogEventAuthzOrganizationPolicyRevokedVariant,
  AuditLogEventAuthzOrganizationPolicyRevokedVariantSerializer,
} from "./auditLogEventAuthzOrganizationPolicyRevokedVariant.js";
import {
  type AuditLogEventConsoleAuthzDecisionVariant,
  AuditLogEventConsoleAuthzDecisionVariantSerializer,
} from "./auditLogEventConsoleAuthzDecisionVariant.js";
import {
  type AuditLogEventDataDockOpaEvaluationVariant,
  AuditLogEventDataDockOpaEvaluationVariantSerializer,
} from "./auditLogEventDataDockOpaEvaluationVariant.js";
import {
  type AuditLogEventManagedPostgresqlImportCreatedVariant,
  AuditLogEventManagedPostgresqlImportCreatedVariantSerializer,
} from "./auditLogEventManagedPostgresqlImportCreatedVariant.js";
import {
  type AuditLogEventPlatformAdminActionVariant,
  AuditLogEventPlatformAdminActionVariantSerializer,
} from "./auditLogEventPlatformAdminActionVariant.js";
import {
  type AuditLogEventRuntimeSecurityAlertVariant,
  AuditLogEventRuntimeSecurityAlertVariantSerializer,
} from "./auditLogEventRuntimeSecurityAlertVariant.js";
import {
  type AuditLogEventS3GatewayDecisionVariant,
  AuditLogEventS3GatewayDecisionVariantSerializer,
} from "./auditLogEventS3GatewayDecisionVariant.js";
import {
  type AuditLogEventS3GatewayGateDeniedVariant,
  AuditLogEventS3GatewayGateDeniedVariantSerializer,
} from "./auditLogEventS3GatewayGateDeniedVariant.js";
import {
  type AuditLogEventS3GatewaySessionIssuedVariant,
  AuditLogEventS3GatewaySessionIssuedVariantSerializer,
} from "./auditLogEventS3GatewaySessionIssuedVariant.js";
import {
  type AuditLogEventSecurityDecisionVariant,
  AuditLogEventSecurityDecisionVariantSerializer,
} from "./auditLogEventSecurityDecisionVariant.js";
import {
  type AuditLogEventTrinoQueryCompletedVariant,
  AuditLogEventTrinoQueryCompletedVariantSerializer,
} from "./auditLogEventTrinoQueryCompletedVariant.js";
import {
  type AuditLogEventWorkstationAgentRequestVariant,
  AuditLogEventWorkstationAgentRequestVariantSerializer,
} from "./auditLogEventWorkstationAgentRequestVariant.js";
import {
  type AuditLogEventWorkstationPreviewSessionVariant,
  AuditLogEventWorkstationPreviewSessionVariantSerializer,
} from "./auditLogEventWorkstationPreviewSessionVariant.js";
import {
  type AuditLogEventWorkstationTerminalCommandVariant,
  AuditLogEventWorkstationTerminalCommandVariantSerializer,
} from "./auditLogEventWorkstationTerminalCommandVariant.js";

export interface AuditLogEventDataDockOpaEvaluation
  extends AuditLogEventDataDockOpaEvaluationVariant {
  type: "data_dock_opa_evaluation";
}
export interface AuditLogEventSecurityDecision
  extends AuditLogEventSecurityDecisionVariant {
  type: "security_decision";
}
export interface AuditLogEventConsoleAuthzDecision
  extends AuditLogEventConsoleAuthzDecisionVariant {
  type: "console_authz_decision";
}
export interface AuditLogEventS3GatewayDecision
  extends AuditLogEventS3GatewayDecisionVariant {
  type: "s3_gateway_decision";
}
export interface AuditLogEventS3GatewaySessionIssued
  extends AuditLogEventS3GatewaySessionIssuedVariant {
  type: "s3_gateway_session_issued";
}
export interface AuditLogEventS3GatewayGateDenied
  extends AuditLogEventS3GatewayGateDeniedVariant {
  type: "s3_gateway_gate_denied";
}
export interface AuditLogEventAuthzOrganizationPolicyRevoked
  extends AuditLogEventAuthzOrganizationPolicyRevokedVariant {
  type: "authz_organization_policy_revoked";
}
export interface AuditLogEventAuthzBreakGlassUsed
  extends AuditLogEventAuthzBreakGlassUsedVariant {
  type: "authz_break_glass_used";
}
export interface AuditLogEventPlatformAdminAction
  extends AuditLogEventPlatformAdminActionVariant {
  type: "platform_admin_action";
}
export interface AuditLogEventRuntimeSecurityAlert
  extends AuditLogEventRuntimeSecurityAlertVariant {
  type: "runtime_security_alert";
}
export interface AuditLogEventTrinoQueryCompleted
  extends AuditLogEventTrinoQueryCompletedVariant {
  type: "trino_query_completed";
}
export interface AuditLogEventWorkstationAgentRequest
  extends AuditLogEventWorkstationAgentRequestVariant {
  type: "workstation_agent_request";
}
export interface AuditLogEventWorkstationTerminalCommand
  extends AuditLogEventWorkstationTerminalCommandVariant {
  type: "workstation_terminal_command";
}
export interface AuditLogEventWorkstationPreviewSession
  extends AuditLogEventWorkstationPreviewSessionVariant {
  type: "workstation_preview_session";
}
export interface AuditLogEventManagedPostgresqlImportCreated
  extends AuditLogEventManagedPostgresqlImportCreatedVariant {
  type: "managed_postgresql_import_created";
}

export type AuditLogEvent =
  | AuditLogEventDataDockOpaEvaluation
  | AuditLogEventSecurityDecision
  | AuditLogEventConsoleAuthzDecision
  | AuditLogEventS3GatewayDecision
  | AuditLogEventS3GatewaySessionIssued
  | AuditLogEventS3GatewayGateDenied
  | AuditLogEventAuthzOrganizationPolicyRevoked
  | AuditLogEventAuthzBreakGlassUsed
  | AuditLogEventPlatformAdminAction
  | AuditLogEventRuntimeSecurityAlert
  | AuditLogEventTrinoQueryCompleted
  | AuditLogEventWorkstationAgentRequest
  | AuditLogEventWorkstationTerminalCommand
  | AuditLogEventWorkstationPreviewSession
  | AuditLogEventManagedPostgresqlImportCreated;

/** Converts `AuditLogEvent` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventSerializer = {
  parse(json: any): AuditLogEvent {
    switch (json["type"]) {
      case "data_dock_opa_evaluation":
        return {
          ...AuditLogEventDataDockOpaEvaluationVariantSerializer.parse(json),
          type: "data_dock_opa_evaluation",
        };
      case "security_decision":
        return {
          ...AuditLogEventSecurityDecisionVariantSerializer.parse(json),
          type: "security_decision",
        };
      case "console_authz_decision":
        return {
          ...AuditLogEventConsoleAuthzDecisionVariantSerializer.parse(json),
          type: "console_authz_decision",
        };
      case "s3_gateway_decision":
        return {
          ...AuditLogEventS3GatewayDecisionVariantSerializer.parse(json),
          type: "s3_gateway_decision",
        };
      case "s3_gateway_session_issued":
        return {
          ...AuditLogEventS3GatewaySessionIssuedVariantSerializer.parse(json),
          type: "s3_gateway_session_issued",
        };
      case "s3_gateway_gate_denied":
        return {
          ...AuditLogEventS3GatewayGateDeniedVariantSerializer.parse(json),
          type: "s3_gateway_gate_denied",
        };
      case "authz_organization_policy_revoked":
        return {
          ...AuditLogEventAuthzOrganizationPolicyRevokedVariantSerializer.parse(json),
          type: "authz_organization_policy_revoked",
        };
      case "authz_break_glass_used":
        return {
          ...AuditLogEventAuthzBreakGlassUsedVariantSerializer.parse(json),
          type: "authz_break_glass_used",
        };
      case "platform_admin_action":
        return {
          ...AuditLogEventPlatformAdminActionVariantSerializer.parse(json),
          type: "platform_admin_action",
        };
      case "runtime_security_alert":
        return {
          ...AuditLogEventRuntimeSecurityAlertVariantSerializer.parse(json),
          type: "runtime_security_alert",
        };
      case "trino_query_completed":
        return {
          ...AuditLogEventTrinoQueryCompletedVariantSerializer.parse(json),
          type: "trino_query_completed",
        };
      case "workstation_agent_request":
        return {
          ...AuditLogEventWorkstationAgentRequestVariantSerializer.parse(json),
          type: "workstation_agent_request",
        };
      case "workstation_terminal_command":
        return {
          ...AuditLogEventWorkstationTerminalCommandVariantSerializer.parse(json),
          type: "workstation_terminal_command",
        };
      case "workstation_preview_session":
        return {
          ...AuditLogEventWorkstationPreviewSessionVariantSerializer.parse(json),
          type: "workstation_preview_session",
        };
      case "managed_postgresql_import_created":
        return {
          ...AuditLogEventManagedPostgresqlImportCreatedVariantSerializer.parse(json),
          type: "managed_postgresql_import_created",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: AuditLogEvent): any {
    switch (value.type) {
      case "data_dock_opa_evaluation":
        return {
          ...AuditLogEventDataDockOpaEvaluationVariantSerializer.serialize(value),
          type: "data_dock_opa_evaluation",
        };
      case "security_decision":
        return {
          ...AuditLogEventSecurityDecisionVariantSerializer.serialize(value),
          type: "security_decision",
        };
      case "console_authz_decision":
        return {
          ...AuditLogEventConsoleAuthzDecisionVariantSerializer.serialize(value),
          type: "console_authz_decision",
        };
      case "s3_gateway_decision":
        return {
          ...AuditLogEventS3GatewayDecisionVariantSerializer.serialize(value),
          type: "s3_gateway_decision",
        };
      case "s3_gateway_session_issued":
        return {
          ...AuditLogEventS3GatewaySessionIssuedVariantSerializer.serialize(value),
          type: "s3_gateway_session_issued",
        };
      case "s3_gateway_gate_denied":
        return {
          ...AuditLogEventS3GatewayGateDeniedVariantSerializer.serialize(value),
          type: "s3_gateway_gate_denied",
        };
      case "authz_organization_policy_revoked":
        return {
          ...AuditLogEventAuthzOrganizationPolicyRevokedVariantSerializer.serialize(
            value
          ),
          type: "authz_organization_policy_revoked",
        };
      case "authz_break_glass_used":
        return {
          ...AuditLogEventAuthzBreakGlassUsedVariantSerializer.serialize(value),
          type: "authz_break_glass_used",
        };
      case "platform_admin_action":
        return {
          ...AuditLogEventPlatformAdminActionVariantSerializer.serialize(value),
          type: "platform_admin_action",
        };
      case "runtime_security_alert":
        return {
          ...AuditLogEventRuntimeSecurityAlertVariantSerializer.serialize(value),
          type: "runtime_security_alert",
        };
      case "trino_query_completed":
        return {
          ...AuditLogEventTrinoQueryCompletedVariantSerializer.serialize(value),
          type: "trino_query_completed",
        };
      case "workstation_agent_request":
        return {
          ...AuditLogEventWorkstationAgentRequestVariantSerializer.serialize(value),
          type: "workstation_agent_request",
        };
      case "workstation_terminal_command":
        return {
          ...AuditLogEventWorkstationTerminalCommandVariantSerializer.serialize(value),
          type: "workstation_terminal_command",
        };
      case "workstation_preview_session":
        return {
          ...AuditLogEventWorkstationPreviewSessionVariantSerializer.serialize(value),
          type: "workstation_preview_session",
        };
      case "managed_postgresql_import_created":
        return {
          ...AuditLogEventManagedPostgresqlImportCreatedVariantSerializer.serialize(
            value
          ),
          type: "managed_postgresql_import_created",
        };
      default:
        return value;
    }
  },
};
