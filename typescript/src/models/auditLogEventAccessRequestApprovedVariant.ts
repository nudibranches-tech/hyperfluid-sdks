// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AccessRequestApprovedLog,
  AccessRequestApprovedLogSerializer,
} from "./accessRequestApprovedLog.js";
/** An eligible approver approved an access request; `approvals` of `required_approvals` are in. */
export interface AuditLogEventAccessRequestApprovedVariant {
  data: AccessRequestApprovedLog;
  type: "access_request_approved";
}

/** Converts `AuditLogEventAccessRequestApprovedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventAccessRequestApprovedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventAccessRequestApprovedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: AccessRequestApprovedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "access_request_approved")
          : "access_request_approved",
    };
  },

  serialize(value: AuditLogEventAccessRequestApprovedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: AccessRequestApprovedLogSerializer.serialize(value.data),
      type: value.type ?? "access_request_approved",
    };
  },
};
