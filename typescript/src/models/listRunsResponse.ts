// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type PipelineRun, PipelineRunSerializer } from "./pipelineRun.js";

export interface ListRunsResponse {
  runs: PipelineRun[];
}

/** Converts `ListRunsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListRunsResponseSerializer = {
  parse(json: any, path = "$"): ListRunsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["runs"]),
      runs: decodeList(json["runs"], path, "runs", (item: any, p: string, i: number) =>
        PipelineRunSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ListRunsResponse): any {
    return {
      ...extraProperties(value, ["runs"]),
      runs: value.runs.map((item: any) => PipelineRunSerializer.serialize(item)),
    };
  },
};
