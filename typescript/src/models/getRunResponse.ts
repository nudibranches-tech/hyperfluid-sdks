// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type PipelineRun, PipelineRunSerializer } from "./pipelineRun.js";

export interface GetRunResponse {
  run: PipelineRun;
}

/** Converts `GetRunResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const GetRunResponseSerializer = {
  parse(json: any, path = "$"): GetRunResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["run"]),
      run: PipelineRunSerializer.parse(json["run"], decodePath(path, "run")),
    };
  },

  serialize(value: GetRunResponse): any {
    return {
      ...extraProperties(value, ["run"]),
      run: PipelineRunSerializer.serialize(value.run),
    };
  },
};
