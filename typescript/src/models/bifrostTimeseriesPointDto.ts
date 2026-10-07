// this file is @generated
import { extraProperties } from "../json.js";

export interface BifrostTimeseriesPointDto {
  protocol: string;
  ts: number;
  value: number;
}

/** Converts `BifrostTimeseriesPointDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const BifrostTimeseriesPointDtoSerializer = {
  parse(json: any): BifrostTimeseriesPointDto {
    return {
      ...extraProperties(json, ["protocol", "ts", "value"]),
      protocol: json["protocol"],
      ts: json["ts"],
      value: json["value"],
    };
  },

  serialize(value: BifrostTimeseriesPointDto): any {
    return {
      ...extraProperties(value, ["protocol", "ts", "value"]),
      protocol: value.protocol,
      ts: value.ts,
      value: value.value,
    };
  },
};
