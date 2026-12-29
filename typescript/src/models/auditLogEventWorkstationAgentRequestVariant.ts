// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type WorkstationAgentRequestLog,
  WorkstationAgentRequestLogSerializer,
} from "./workstationAgentRequestLog.js";
/**
 * A request a user made of the agent inside a dev workstation, recorded
 * because the organization is in workstation audit mode.
 */
export interface AuditLogEventWorkstationAgentRequestVariant {
  data: WorkstationAgentRequestLog;
  type: "workstation_agent_request";
}

/** Converts `AuditLogEventWorkstationAgentRequestVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventWorkstationAgentRequestVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventWorkstationAgentRequestVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: WorkstationAgentRequestLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "workstation_agent_request")
          : "workstation_agent_request",
    };
  },

  serialize(value: AuditLogEventWorkstationAgentRequestVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: WorkstationAgentRequestLogSerializer.serialize(value.data),
      type: value.type ?? "workstation_agent_request",
    };
  },
};
