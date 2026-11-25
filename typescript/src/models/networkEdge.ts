// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type DeclaredBy, DeclaredBySerializer } from "./declaredBy.js";
import { type EdgeCut, EdgeCutSerializer } from "./edgeCut.js";
import { type NetworkDirection, NetworkDirectionSerializer } from "./networkDirection.js";
import { type NetworkProtocol, NetworkProtocolSerializer } from "./networkProtocol.js";
import { type NetworkVerdict, NetworkVerdictSerializer } from "./networkVerdict.js";

export interface NetworkEdge {
  cut?: EdgeCut | null | undefined;
  /**
   * The edge can be cut: a declaration allows it and nothing cuts it yet.
   * Whether the caller may do it is decided when they try.
   */
  cuttable: boolean;
  declaredBy?: DeclaredBy | null | undefined;
  /** A [`NetworkNode::id`]. */
  destination: string;
  direction: NetworkDirection | (string & {});
  /**
   * For traffic entering a resource that has a public endpoint: the
   * hostname or address it is reached at from outside.
   */
  entryPoint?: string | null | undefined;
  firstSeen: Date;
  /** Flow events folded into this edge since it was first seen. */
  flowCount: number;
  id: string;
  lastSeen: Date;
  /** The destination port; `None` for ICMP. */
  port?: number | null | undefined;
  protocol: NetworkProtocol | (string & {});
  /** A [`NetworkNode::id`]. */
  source: string;
  verdict: NetworkVerdict | (string & {});
}

/** Converts `NetworkEdge` values from (`parse`) and to (`serialize`) their JSON form. */
export const NetworkEdgeSerializer = {
  parse(json: any, path = "$"): NetworkEdge {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "cut",
        "cuttable",
        "declared_by",
        "destination",
        "direction",
        "entry_point",
        "first_seen",
        "flow_count",
        "id",
        "last_seen",
        "port",
        "protocol",
        "source",
        "verdict",
      ]),
      cut:
        json["cut"] != null
          ? EdgeCutSerializer.parse(json["cut"], decodePath(path, "cut"))
          : json["cut"],
      cuttable: decodeBoolean(json["cuttable"], path, "cuttable"),
      declaredBy:
        json["declared_by"] != null
          ? DeclaredBySerializer.parse(
              json["declared_by"],
              decodePath(path, "declared_by")
            )
          : json["declared_by"],
      destination: decodeString(json["destination"], path, "destination"),
      direction: NetworkDirectionSerializer.parse(
        json["direction"],
        decodePath(path, "direction")
      ),
      entryPoint:
        json["entry_point"] != null
          ? decodeString(json["entry_point"], path, "entry_point")
          : json["entry_point"],
      firstSeen: decodeDateTime(json["first_seen"], path, "first_seen"),
      flowCount: decodeInteger(json["flow_count"], path, "flow_count"),
      id: decodeString(json["id"], path, "id"),
      lastSeen: decodeDateTime(json["last_seen"], path, "last_seen"),
      port:
        json["port"] != null ? decodeInteger(json["port"], path, "port") : json["port"],
      protocol: NetworkProtocolSerializer.parse(
        json["protocol"],
        decodePath(path, "protocol")
      ),
      source: decodeString(json["source"], path, "source"),
      verdict: NetworkVerdictSerializer.parse(
        json["verdict"],
        decodePath(path, "verdict")
      ),
    };
  },

  serialize(value: NetworkEdge): any {
    return {
      ...extraProperties(value, [
        "cut",
        "cuttable",
        "declaredBy",
        "destination",
        "direction",
        "entryPoint",
        "firstSeen",
        "flowCount",
        "id",
        "lastSeen",
        "port",
        "protocol",
        "source",
        "verdict",
      ]),
      cut: value.cut != null ? EdgeCutSerializer.serialize(value.cut) : value.cut,
      cuttable: value.cuttable,
      declared_by:
        value.declaredBy != null
          ? DeclaredBySerializer.serialize(value.declaredBy)
          : value.declaredBy,
      destination: value.destination,
      direction: NetworkDirectionSerializer.serialize(value.direction),
      entry_point: value.entryPoint,
      first_seen: value.firstSeen,
      flow_count: value.flowCount,
      id: value.id,
      last_seen: value.lastSeen,
      port: value.port,
      protocol: NetworkProtocolSerializer.serialize(value.protocol),
      source: value.source,
      verdict: NetworkVerdictSerializer.serialize(value.verdict),
    };
  },
};
