// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AccessRequestApprovalInvalidatedLog,
  AccessRequestApprovalInvalidatedLogSerializer,
} from "./accessRequestApprovalInvalidatedLog.js";
/** A recorded approval failed the eligibility re-check, was deleted, and the request went back to `pending`. */
export interface AuditLogEventAccessRequestApprovalInvalidatedVariant {
  data: AccessRequestApprovalInvalidatedLog;
  type: "access_request_approval_invalidated";
}

/** Converts `AuditLogEventAccessRequestApprovalInvalidatedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventAccessRequestApprovalInvalidatedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventAccessRequestApprovalInvalidatedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: AccessRequestApprovalInvalidatedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "access_request_approval_invalidated")
          : "access_request_approval_invalidated",
    };
  },

  serialize(value: AuditLogEventAccessRequestApprovalInvalidatedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: AccessRequestApprovalInvalidatedLogSerializer.serialize(value.data),
      type: value.type ?? "access_request_approval_invalidated",
    };
  },
};
