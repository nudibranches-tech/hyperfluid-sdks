// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type RateAxis, RateAxisSerializer } from "./rateAxis.js";
/** One rate axis of the key: requests or tokens per minute. */
export interface LlmKeyLimitRateVariant {
  axis: RateAxis;
  type: "rate";
  value: number;
}

/** Converts `LlmKeyLimitRateVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const LlmKeyLimitRateVariantSerializer = {
  parse(json: any, path = "$"): LlmKeyLimitRateVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["axis", "type", "value"]),
      axis: RateAxisSerializer.parse(json["axis"], decodePath(path, "axis")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "rate")
          : "rate",
      value: decodeInteger(json["value"], path, "value"),
    };
  },

  serialize(value: LlmKeyLimitRateVariant): any {
    return {
      ...extraProperties(value, ["axis", "type", "value"]),
      axis: RateAxisSerializer.serialize(value.axis),
      type: value.type ?? "rate",
      value: value.value,
    };
  },
};
