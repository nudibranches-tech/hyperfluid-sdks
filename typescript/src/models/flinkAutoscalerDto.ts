// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface FlinkAutoscalerDto {
  maxParallelism: number;
  minParallelism?: number | null | undefined;
  targetUtilizationPercent?: number | null | undefined;
}

/** Converts `FlinkAutoscalerDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkAutoscalerDtoSerializer = {
  parse(json: any, path = "$"): FlinkAutoscalerDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "max_parallelism",
        "min_parallelism",
        "target_utilization_percent",
      ]),
      maxParallelism: decodeInteger(json["max_parallelism"], path, "max_parallelism"),
      minParallelism:
        json["min_parallelism"] != null
          ? decodeInteger(json["min_parallelism"], path, "min_parallelism")
          : json["min_parallelism"],
      targetUtilizationPercent:
        json["target_utilization_percent"] != null
          ? decodeInteger(
              json["target_utilization_percent"],
              path,
              "target_utilization_percent"
            )
          : json["target_utilization_percent"],
    };
  },

  serialize(value: FlinkAutoscalerDto): any {
    return {
      ...extraProperties(value, [
        "maxParallelism",
        "minParallelism",
        "targetUtilizationPercent",
      ]),
      max_parallelism: value.maxParallelism,
      min_parallelism: value.minParallelism,
      target_utilization_percent: value.targetUtilizationPercent,
    };
  },
};
