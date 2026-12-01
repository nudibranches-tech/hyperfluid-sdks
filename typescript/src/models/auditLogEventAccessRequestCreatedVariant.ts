// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AccessRequestCreatedLog,
  AccessRequestCreatedLogSerializer,
} from "./accessRequestCreatedLog.js";
/** A member opened an access request (ADR-0077). */
export interface AuditLogEventAccessRequestCreatedVariant {
  data: AccessRequestCreatedLog;
  type: "access_request_created";
}

/** Converts `AuditLogEventAccessRequestCreatedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventAccessRequestCreatedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventAccessRequestCreatedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: AccessRequestCreatedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "access_request_created")
          : "access_request_created",
    };
  },

  serialize(value: AuditLogEventAccessRequestCreatedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: AccessRequestCreatedLogSerializer.serialize(value.data),
      type: value.type ?? "access_request_created",
    };
  },
};
