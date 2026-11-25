// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
} from "../decode.js";
import { type CollectorStatus, CollectorStatusSerializer } from "./collectorStatus.js";
import { type NetworkEdge, NetworkEdgeSerializer } from "./networkEdge.js";
import { type NetworkNode, NetworkNodeSerializer } from "./networkNode.js";

export interface NetworkMapResponse {
  collector: CollectorStatus;
  edges: NetworkEdge[];
  nodes: NetworkNode[];
  /** Edges last seen at or after this instant. */
  since: Date;
  /** More edges matched than the response carries; narrow the filters. */
  truncated: boolean;
}

/** Converts `NetworkMapResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const NetworkMapResponseSerializer = {
  parse(json: any, path = "$"): NetworkMapResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["collector", "edges", "nodes", "since", "truncated"]),
      collector: CollectorStatusSerializer.parse(
        json["collector"],
        decodePath(path, "collector")
      ),
      edges: decodeList(json["edges"], path, "edges", (item: any, p: string, i: number) =>
        NetworkEdgeSerializer.parse(item, decodePath(p, i))
      ),
      nodes: decodeList(json["nodes"], path, "nodes", (item: any, p: string, i: number) =>
        NetworkNodeSerializer.parse(item, decodePath(p, i))
      ),
      since: decodeDateTime(json["since"], path, "since"),
      truncated: decodeBoolean(json["truncated"], path, "truncated"),
    };
  },

  serialize(value: NetworkMapResponse): any {
    return {
      ...extraProperties(value, ["collector", "edges", "nodes", "since", "truncated"]),
      collector: CollectorStatusSerializer.serialize(value.collector),
      edges: value.edges.map((item: any) => NetworkEdgeSerializer.serialize(item)),
      nodes: value.nodes.map((item: any) => NetworkNodeSerializer.serialize(item)),
      since: value.since,
      truncated: value.truncated,
    };
  },
};
