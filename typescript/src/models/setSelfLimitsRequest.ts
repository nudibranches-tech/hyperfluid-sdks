// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type SelfLimitInput, SelfLimitInputSerializer } from "./selfLimitInput.js";
/**
 * `PUT .../sapience/budgets/limits` body: the WHOLE list of the organization's
 * rows. A row absent from it is deleted, and sending the same list twice
 * changes nothing.
 */
export interface SetSelfLimitsRequest {
  limits: SelfLimitInput[];
}

/** Converts `SetSelfLimitsRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetSelfLimitsRequestSerializer = {
  parse(json: any, path = "$"): SetSelfLimitsRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["limits"]),
      limits: decodeList(
        json["limits"],
        path,
        "limits",
        (item: any, p: string, i: number) =>
          SelfLimitInputSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: SetSelfLimitsRequest): any {
    return {
      ...extraProperties(value, ["limits"]),
      limits: value.limits.map((item: any) => SelfLimitInputSerializer.serialize(item)),
    };
  },
};
