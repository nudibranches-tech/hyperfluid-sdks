// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type FlinkJobGraphEdge,
  FlinkJobGraphEdgeSerializer,
} from "./flinkJobGraphEdge.js";
import {
  type FlinkJobGraphVertex,
  FlinkJobGraphVertexSerializer,
} from "./flinkJobGraphVertex.js";

export interface FlinkJobGraph {
  edges: FlinkJobGraphEdge[];
  vertices: FlinkJobGraphVertex[];
}

/** Converts `FlinkJobGraph` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkJobGraphSerializer = {
  parse(json: any, path = "$"): FlinkJobGraph {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["edges", "vertices"]),
      edges: decodeList(json["edges"], path, "edges", (item: any, p: string, i: number) =>
        FlinkJobGraphEdgeSerializer.parse(item, decodePath(p, i))
      ),
      vertices: decodeList(
        json["vertices"],
        path,
        "vertices",
        (item: any, p: string, i: number) =>
          FlinkJobGraphVertexSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: FlinkJobGraph): any {
    return {
      ...extraProperties(value, ["edges", "vertices"]),
      edges: value.edges.map((item: any) => FlinkJobGraphEdgeSerializer.serialize(item)),
      vertices: value.vertices.map((item: any) =>
        FlinkJobGraphVertexSerializer.serialize(item)
      ),
    };
  },
};
