// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type TrinoQueryCompletedLog,
  TrinoQueryCompletedLogSerializer,
} from "./trinoQueryCompletedLog.js";
/**
 * A Trino query completed — the SQL + outcome trace root beyond OPA
 * (ADR-0040 roadmap item 4), from the coordinator's built-in HTTP event
 * listener.
 */
export interface AuditLogEventTrinoQueryCompletedVariant {
  data: TrinoQueryCompletedLog;
  type: "trino_query_completed";
}

/** Converts `AuditLogEventTrinoQueryCompletedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventTrinoQueryCompletedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventTrinoQueryCompletedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: TrinoQueryCompletedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "trino_query_completed")
          : "trino_query_completed",
    };
  },

  serialize(value: AuditLogEventTrinoQueryCompletedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: TrinoQueryCompletedLogSerializer.serialize(value.data),
      type: value.type ?? "trino_query_completed",
    };
  },
};
