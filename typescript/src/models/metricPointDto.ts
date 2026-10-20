// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeNumber, decodeObject } from "../decode.js";

export interface MetricPointDto {
  ts: number;
  value?: number | null | undefined;
}

/** Converts `MetricPointDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const MetricPointDtoSerializer = {
  parse(json: any, path = "$"): MetricPointDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["ts", "value"]),
      ts: decodeInteger(json["ts"], path, "ts"),
      value:
        json["value"] != null
          ? decodeNumber(json["value"], path, "value")
          : json["value"],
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
