// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type FlowDirection, FlowDirectionSerializer } from "./flowDirection.js";
import { type FlowVerdict, FlowVerdictSerializer } from "./flowVerdict.js";

export interface ObservedFlow {
  count: number;
  /**
   * `true` when this flow matches a `ServiceLink` pair or is intra-
   * namespace traffic — i.e. it was expected, not just observed.
   */
  declared: boolean;
  direction: FlowDirection | (string & {});
  peerNamespace: string;
  peerWorkload: string;
  verdict: FlowVerdict | (string & {});
}

/** Converts `ObservedFlow` values from (`parse`) and to (`serialize`) their JSON form. */
export const ObservedFlowSerializer = {
  parse(json: any, path = "$"): ObservedFlow {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "count",
        "declared",
        "direction",
        "peer_namespace",
        "peer_workload",
        "verdict",
      ]),
      count: decodeInteger(json["count"], path, "count"),
      declared: decodeBoolean(json["declared"], path, "declared"),
      direction: FlowDirectionSerializer.parse(
        json["direction"],
        decodePath(path, "direction")
      ),
      peerNamespace: decodeString(json["peer_namespace"], path, "peer_namespace"),
      peerWorkload: decodeString(json["peer_workload"], path, "peer_workload"),
      verdict: FlowVerdictSerializer.parse(json["verdict"], decodePath(path, "verdict")),
    };
  },

  serialize(value: ObservedFlow): any {
    return {
      ...extraProperties(value, [
        "count",
        "declared",
        "direction",
        "peerNamespace",
        "peerWorkload",
        "verdict",
      ]),
      count: value.count,
      declared: value.declared,
      direction: FlowDirectionSerializer.serialize(value.direction),
      peer_namespace: value.peerNamespace,
      peer_workload: value.peerWorkload,
      verdict: FlowVerdictSerializer.serialize(value.verdict),
    };
  },
};
