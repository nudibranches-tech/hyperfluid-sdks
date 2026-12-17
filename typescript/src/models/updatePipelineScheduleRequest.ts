// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Change only when a pipeline runs: the edit every pipeline accepts. */
export interface UpdatePipelineScheduleRequest {
  /** Cron expression or `"one_off"`, of the same kind as the current one. */
  schedule: string;
}

/** Converts `UpdatePipelineScheduleRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdatePipelineScheduleRequestSerializer = {
  parse(json: any, path = "$"): UpdatePipelineScheduleRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["schedule"]),
      schedule: decodeString(json["schedule"], path, "schedule"),
    };
  },

  serialize(value: UpdatePipelineScheduleRequest): any {
    return {
      ...extraProperties(value, ["schedule"]),
      schedule: value.schedule,
    };
  },
};
