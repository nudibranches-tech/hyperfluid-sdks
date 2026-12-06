// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type SelfLimit, SelfLimitSerializer } from "./selfLimit.js";
/**
 * `GET|PUT .../sapience/budgets/limits` answer: every row the organization
 * set, narrowest scope first.
 */
export interface SelfLimits {
  limits: SelfLimit[];
}

/** Converts `SelfLimits` values from (`parse`) and to (`serialize`) their JSON form. */
export const SelfLimitsSerializer = {
  parse(json: any, path = "$"): SelfLimits {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["limits"]),
      limits: decodeList(
        json["limits"],
        path,
        "limits",
        (item: any, p: string, i: number) =>
          SelfLimitSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: SelfLimits): any {
    return {
      ...extraProperties(value, ["limits"]),
      limits: value.limits.map((item: any) => SelfLimitSerializer.serialize(item)),
    };
  },
};
