// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AccessRequestEscalatedLog,
  AccessRequestEscalatedLogSerializer,
} from "./accessRequestEscalatedLog.js";
/** An access request collected its organization endorsements and went to the platform team. */
export interface AuditLogEventAccessRequestEscalatedVariant {
  data: AccessRequestEscalatedLog;
  type: "access_request_escalated";
}

/** Converts `AuditLogEventAccessRequestEscalatedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventAccessRequestEscalatedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventAccessRequestEscalatedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: AccessRequestEscalatedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "access_request_escalated")
          : "access_request_escalated",
    };
  },

  serialize(value: AuditLogEventAccessRequestEscalatedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: AccessRequestEscalatedLogSerializer.serialize(value.data),
      type: value.type ?? "access_request_escalated",
    };
  },
};
