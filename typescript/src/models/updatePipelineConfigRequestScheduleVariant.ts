// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type UpdatePipelineScheduleRequest,
  UpdatePipelineScheduleRequestSerializer,
} from "./updatePipelineScheduleRequest.js";
/** Only the schedule, for a pipeline whose settings have no editor. */
export interface UpdatePipelineConfigRequestScheduleVariant
  extends UpdatePipelineScheduleRequest {
  type: "schedule";
}

/** Converts `UpdatePipelineConfigRequestScheduleVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdatePipelineConfigRequestScheduleVariantSerializer = {
  parse(json: any, path = "$"): UpdatePipelineConfigRequestScheduleVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type", "schedule"]),
      ...pickProperties(UpdatePipelineScheduleRequestSerializer.parse(json, path), [
        "schedule",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "schedule")
          : "schedule",
    };
  },

  serialize(value: UpdatePipelineConfigRequestScheduleVariant): any {
    return {
      ...extraProperties(value, ["type", "schedule"]),
      ...pickProperties(UpdatePipelineScheduleRequestSerializer.serialize(value), [
        "schedule",
      ]),
      type: value.type ?? "schedule",
    };
  },
};
