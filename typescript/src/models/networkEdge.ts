// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeNumber,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type DeclaredBy, DeclaredBySerializer } from "./declaredBy.js";
import { type EdgeClass, EdgeClassSerializer } from "./edgeClass.js";
import { type EdgeCut, EdgeCutSerializer } from "./edgeCut.js";
import { type EdgeLink, EdgeLinkSerializer } from "./edgeLink.js";
import { type NetworkDirection, NetworkDirectionSerializer } from "./networkDirection.js";
import { type NetworkProtocol, NetworkProtocolSerializer } from "./networkProtocol.js";
import { type NetworkVerdict, NetworkVerdictSerializer } from "./networkVerdict.js";

export interface NetworkEdge {
  /**
   * `flow_count` over the edge's life, in seconds (at least 60). Hubble flow
   * events, not connections: the weight of a line, never a rate "now".
   */
  avgFlowsPerSec?: number | undefined;
  class?: (EdgeClass | (string & {})) | undefined;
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
  /**
   * Observed, and last seen more than 15 minutes before the collector's last
   * success. `false` when the collector has no success yet: a stale
   * collector never turns lines idle. A missing value means `false`.
   */
  idle?: boolean | undefined;
  lastSeen: Date;
  link?: EdgeLink | null | undefined;
  /**
   * `false`: a declared link no observed edge matches (only with
   * `include_declared`). A missing value means `true`.
   */
  observed?: boolean | undefined;
  /**
   * `class == platform` only: whether the platform component's role explains
   * this flow. `None` for the other classes.
   */
  platformExpected?: boolean | null | undefined;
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
        "avg_flows_per_sec",
        "class",
        "cut",
        "cuttable",
        "declared_by",
        "destination",
        "direction",
        "entry_point",
        "first_seen",
        "flow_count",
        "id",
        "idle",
        "last_seen",
        "link",
        "observed",
        "platform_expected",
        "port",
        "protocol",
        "source",
        "verdict",
      ]),
      avgFlowsPerSec:
        json["avg_flows_per_sec"] != null
          ? decodeNumber(json["avg_flows_per_sec"], path, "avg_flows_per_sec")
          : undefined,
      class:
        json["class"] != null
          ? EdgeClassSerializer.parse(json["class"], decodePath(path, "class"))
          : undefined,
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
      idle: json["idle"] != null ? decodeBoolean(json["idle"], path, "idle") : undefined,
      lastSeen: decodeDateTime(json["last_seen"], path, "last_seen"),
      link:
        json["link"] != null
          ? EdgeLinkSerializer.parse(json["link"], decodePath(path, "link"))
          : json["link"],
      observed:
        json["observed"] != null
          ? decodeBoolean(json["observed"], path, "observed")
          : undefined,
      platformExpected:
        json["platform_expected"] != null
          ? decodeBoolean(json["platform_expected"], path, "platform_expected")
          : json["platform_expected"],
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
        "avgFlowsPerSec",
        "class",
        "cut",
        "cuttable",
        "declaredBy",
        "destination",
        "direction",
        "entryPoint",
        "firstSeen",
        "flowCount",
        "id",
        "idle",
        "lastSeen",
        "link",
        "observed",
        "platformExpected",
        "port",
        "protocol",
        "source",
        "verdict",
      ]),
      avg_flows_per_sec: value.avgFlowsPerSec,
      class: value.class != null ? EdgeClassSerializer.serialize(value.class) : undefined,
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
      idle: value.idle,
      last_seen: value.lastSeen,
      link: value.link != null ? EdgeLinkSerializer.serialize(value.link) : value.link,
      observed: value.observed,
      platform_expected: value.platformExpected,
      port: value.port,
      protocol: NetworkProtocolSerializer.serialize(value.protocol),
      source: value.source,
      verdict: NetworkVerdictSerializer.serialize(value.verdict),
    };
  },
};
