// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type NetworkEdgeAuditLog,
  NetworkEdgeAuditLogSerializer,
} from "./networkEdgeAuditLog.js";
/**
 * A principal cut an edge of the network map (#5723): the declaration that
 * allowed the path now revokes it.
 */
export interface AuditLogEventNetworkEdgeCutVariant {
  data: NetworkEdgeAuditLog;
  type: "network_edge_cut";
}

/** Converts `AuditLogEventNetworkEdgeCutVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventNetworkEdgeCutVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventNetworkEdgeCutVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: NetworkEdgeAuditLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "network_edge_cut")
          : "network_edge_cut",
    };
  },

  serialize(value: AuditLogEventNetworkEdgeCutVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: NetworkEdgeAuditLogSerializer.serialize(value.data),
      type: value.type ?? "network_edge_cut",
    };
  },
};
