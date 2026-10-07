// this file is @generated
import { extraProperties } from "../json.js";
import { type GpuFleetSummary, GpuFleetSummarySerializer } from "./gpuFleetSummary.js";
import { type GpuNodeView, GpuNodeViewSerializer } from "./gpuNodeView.js";
/** Cluster GPU inventory + allocation for the AI Gateway Resources tab. */
export interface GpuResourcesResponse {
  /** Per-node inventory + allocation, one entry per `GpuNode` CR. */
  nodes: GpuNodeView[];
  summary: GpuFleetSummary;
}

/** Converts `GpuResourcesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const GpuResourcesResponseSerializer = {
  parse(json: any): GpuResourcesResponse {
    return {
      ...extraProperties(json, ["nodes", "summary"]),
      nodes: json["nodes"].map((item: any) => GpuNodeViewSerializer.parse(item)),
      summary: GpuFleetSummarySerializer.parse(json["summary"]),
    };
  },

  serialize(value: GpuResourcesResponse): any {
    return {
      ...extraProperties(value, ["nodes", "summary"]),
      nodes: value.nodes.map((item: any) => GpuNodeViewSerializer.serialize(item)),
      summary: GpuFleetSummarySerializer.serialize(value.summary),
    };
  },
};
