// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface FlinkJobGraphEdge {
  shipStrategy: string;
  source: string;
  target: string;
}

/** Converts `FlinkJobGraphEdge` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkJobGraphEdgeSerializer = {
  parse(json: any, path = "$"): FlinkJobGraphEdge {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["ship_strategy", "source", "target"]),
      shipStrategy: decodeString(json["ship_strategy"], path, "ship_strategy"),
      source: decodeString(json["source"], path, "source"),
      target: decodeString(json["target"], path, "target"),
    };
  },

  serialize(value: FlinkJobGraphEdge): any {
    return {
      ...extraProperties(value, ["shipStrategy", "source", "target"]),
      ship_strategy: value.shipStrategy,
      source: value.source,
      target: value.target,
    };
  },
};
