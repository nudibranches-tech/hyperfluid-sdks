// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface FlinkCheckpointCountsDto {
  completed: number;
  failed: number;
  inProgress: number;
  restored: number;
  total: number;
}

/** Converts `FlinkCheckpointCountsDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkCheckpointCountsDtoSerializer = {
  parse(json: any, path = "$"): FlinkCheckpointCountsDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "completed",
        "failed",
        "in_progress",
        "restored",
        "total",
      ]),
      completed: decodeInteger(json["completed"], path, "completed"),
      failed: decodeInteger(json["failed"], path, "failed"),
      inProgress: decodeInteger(json["in_progress"], path, "in_progress"),
      restored: decodeInteger(json["restored"], path, "restored"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: FlinkCheckpointCountsDto): any {
    return {
      ...extraProperties(value, [
        "completed",
        "failed",
        "inProgress",
        "restored",
        "total",
      ]),
      completed: value.completed,
      failed: value.failed,
      in_progress: value.inProgress,
      restored: value.restored,
      total: value.total,
    };
  },
};
