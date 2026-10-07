// this file is @generated
import { extraProperties } from "../json.js";
import { type PipelineRun, PipelineRunSerializer } from "./pipelineRun.js";

export interface ListRunsResponse {
  runs: PipelineRun[];
}

/** Converts `ListRunsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListRunsResponseSerializer = {
  parse(json: any): ListRunsResponse {
    return {
      ...extraProperties(json, ["runs"]),
      runs: json["runs"].map((item: any) => PipelineRunSerializer.parse(item)),
    };
  },

  serialize(value: ListRunsResponse): any {
    return {
      ...extraProperties(value, ["runs"]),
      runs: value.runs.map((item: any) => PipelineRunSerializer.serialize(item)),
    };
  },
};
