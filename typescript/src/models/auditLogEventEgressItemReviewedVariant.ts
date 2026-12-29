// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type EgressItemReviewedLog,
  EgressItemReviewedLogSerializer,
} from "./egressItemReviewedLog.js";
/** A reviewer accepted, refused or escalated a proposed egress destination. */
export interface AuditLogEventEgressItemReviewedVariant {
  data: EgressItemReviewedLog;
  type: "egress_item_reviewed";
}

/** Converts `AuditLogEventEgressItemReviewedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventEgressItemReviewedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventEgressItemReviewedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: EgressItemReviewedLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "egress_item_reviewed")
          : "egress_item_reviewed",
    };
  },

  serialize(value: AuditLogEventEgressItemReviewedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: EgressItemReviewedLogSerializer.serialize(value.data),
      type: value.type ?? "egress_item_reviewed",
    };
  },
};
