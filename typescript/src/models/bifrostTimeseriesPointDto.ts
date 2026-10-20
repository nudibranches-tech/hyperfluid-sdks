// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeNumber, decodeObject, decodeString } from "../decode.js";

export interface BifrostTimeseriesPointDto {
  protocol: string;
  ts: number;
  value: number;
}

/** Converts `BifrostTimeseriesPointDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const BifrostTimeseriesPointDtoSerializer = {
  parse(json: any, path = "$"): BifrostTimeseriesPointDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["protocol", "ts", "value"]),
      protocol: decodeString(json["protocol"], path, "protocol"),
      ts: decodeInteger(json["ts"], path, "ts"),
      value: decodeNumber(json["value"], path, "value"),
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
