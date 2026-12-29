// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface FlinkSavepointPolicyDto {
  intervalMinutes?: number | null | undefined;
  retention?: number | null | undefined;
}

/** Converts `FlinkSavepointPolicyDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkSavepointPolicyDtoSerializer = {
  parse(json: any, path = "$"): FlinkSavepointPolicyDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["interval_minutes", "retention"]),
      intervalMinutes:
        json["interval_minutes"] != null
          ? decodeInteger(json["interval_minutes"], path, "interval_minutes")
          : json["interval_minutes"],
      retention:
        json["retention"] != null
          ? decodeInteger(json["retention"], path, "retention")
          : json["retention"],
    };
  },

  serialize(value: FlinkSavepointPolicyDto): any {
    return {
      ...extraProperties(value, ["intervalMinutes", "retention"]),
      interval_minutes: value.intervalMinutes,
      retention: value.retention,
    };
  },
};
