// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AiAgentMatrixReloginRequestedLog,
  AiAgentMatrixReloginRequestedLogSerializer,
} from "./aiAgentMatrixReloginRequestedLog.js";
/**
 * A user asked for an agent's Matrix bot to log in again (ADR-0058 §6): the
 * operator then mounts the bot's password and recovery key in its channel
 * gateway for a bounded time. Written after every accepted request, best-effort
 * like the audit rows that follow a write already made (a failed write is
 * logged, the request is not undone). Names the agent and the secrets, never a
 * value.
 */
export interface AuditLogEventAiAgentMatrixReloginRequestedVariant {
  data: AiAgentMatrixReloginRequestedLog;
  type: "ai_agent_matrix_relogin_requested";
}

/** Converts `AuditLogEventAiAgentMatrixReloginRequestedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventAiAgentMatrixReloginRequestedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventAiAgentMatrixReloginRequestedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: AiAgentMatrixReloginRequestedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "ai_agent_matrix_relogin_requested")
          : "ai_agent_matrix_relogin_requested",
    };
  },

  serialize(value: AuditLogEventAiAgentMatrixReloginRequestedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: AiAgentMatrixReloginRequestedLogSerializer.serialize(value.data),
      type: value.type ?? "ai_agent_matrix_relogin_requested",
    };
  },
};
