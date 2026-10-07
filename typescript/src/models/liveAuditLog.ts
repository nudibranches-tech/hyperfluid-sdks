// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type ListAuditLogItem, ListAuditLogItemSerializer } from "./listAuditLogItem.js";
/** The live tail: raw, per-decision rows not yet compacted into the durable log. */
export interface LiveAuditLog {
  /**
   * The durable log's watermark; rows start one rollup overlap before it, so the newest few
   * minutes of the durable log also appear here. `None` when no rollup has run yet, in which
   * case the tail is bounded to the last hour instead.
   */
  completeAsOf?: Date | null | undefined;
  /** Newest first, capped by the request `limit`. */
  data: ListAuditLogItem[];
}

/** Converts `LiveAuditLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const LiveAuditLogSerializer = {
  parse(json: any): LiveAuditLog {
    return {
      ...extraProperties(json, ["complete_as_of", "data"]),
      completeAsOf:
        json["complete_as_of"] != null
          ? parseDateTime(json["complete_as_of"])
          : json["complete_as_of"],
      data: json["data"].map((item: any) => ListAuditLogItemSerializer.parse(item)),
    };
  },

  serialize(value: LiveAuditLog): any {
    return {
      ...extraProperties(value, ["completeAsOf", "data"]),
      complete_as_of: value.completeAsOf,
      data: value.data.map((item: any) => ListAuditLogItemSerializer.serialize(item)),
    };
  },
};
