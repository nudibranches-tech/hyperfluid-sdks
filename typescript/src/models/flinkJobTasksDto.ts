// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface FlinkJobTasksDto {
  canceled: number;
  failed: number;
  finished: number;
  running: number;
  total: number;
}

/** Converts `FlinkJobTasksDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkJobTasksDtoSerializer = {
  parse(json: any, path = "$"): FlinkJobTasksDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["canceled", "failed", "finished", "running", "total"]),
      canceled: decodeInteger(json["canceled"], path, "canceled"),
      failed: decodeInteger(json["failed"], path, "failed"),
      finished: decodeInteger(json["finished"], path, "finished"),
      running: decodeInteger(json["running"], path, "running"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: FlinkJobTasksDto): any {
    return {
      ...extraProperties(value, ["canceled", "failed", "finished", "running", "total"]),
      canceled: value.canceled,
      failed: value.failed,
      finished: value.finished,
      running: value.running,
      total: value.total,
    };
  },
};
