// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type EdgeCut, EdgeCutSerializer } from "./edgeCut.js";

export interface EdgeActionResponse {
  cut?: EdgeCut | null | undefined;
  edgeId: string;
}

/** Converts `EdgeActionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const EdgeActionResponseSerializer = {
  parse(json: any, path = "$"): EdgeActionResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cut", "edge_id"]),
      cut:
        json["cut"] != null
          ? EdgeCutSerializer.parse(json["cut"], decodePath(path, "cut"))
          : json["cut"],
      edgeId: decodeString(json["edge_id"], path, "edge_id"),
    };
  },

  serialize(value: EdgeActionResponse): any {
    return {
      ...extraProperties(value, ["cut", "edgeId"]),
      cut: value.cut != null ? EdgeCutSerializer.serialize(value.cut) : value.cut,
      edge_id: value.edgeId,
    };
  },
};
