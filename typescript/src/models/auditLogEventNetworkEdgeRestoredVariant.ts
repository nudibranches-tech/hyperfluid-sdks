// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type NetworkEdgeAuditLog,
  NetworkEdgeAuditLogSerializer,
} from "./networkEdgeAuditLog.js";
/** A principal restored a cut edge of the network map. */
export interface AuditLogEventNetworkEdgeRestoredVariant {
  data: NetworkEdgeAuditLog;
  type: "network_edge_restored";
}

/** Converts `AuditLogEventNetworkEdgeRestoredVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventNetworkEdgeRestoredVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventNetworkEdgeRestoredVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: NetworkEdgeAuditLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "network_edge_restored")
          : "network_edge_restored",
    };
  },

  serialize(value: AuditLogEventNetworkEdgeRestoredVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: NetworkEdgeAuditLogSerializer.serialize(value.data),
      type: value.type ?? "network_edge_restored",
    };
  },
};
