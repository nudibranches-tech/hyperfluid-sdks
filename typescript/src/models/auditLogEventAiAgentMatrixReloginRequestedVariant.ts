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
 * gateway for a bounded time. Always recorded: it hands long-term credentials
 * to a workload again. Names the agent and the secrets, never a value.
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
