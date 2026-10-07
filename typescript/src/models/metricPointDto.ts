// this file is @generated
import { extraProperties } from "../json.js";

export interface MetricPointDto {
  ts: number;
  value?: number | null | undefined;
}

/** Converts `MetricPointDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const MetricPointDtoSerializer = {
  parse(json: any): MetricPointDto {
    return {
      ...extraProperties(json, ["ts", "value"]),
      ts: json["ts"],
      value: json["value"],
    };
  },

  serialize(value: MetricPointDto): any {
    return {
      ...extraProperties(value, ["ts", "value"]),
      ts: value.ts,
      value: value.value,
    };
  },
};
