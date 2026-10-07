// this file is @generated
import { extraProperties } from "../json.js";
import { type AccessCheckItem, AccessCheckItemSerializer } from "./accessCheckItem.js";

export interface AccessCheckRequestBody {
  checks: AccessCheckItem[];
}

/** Converts `AccessCheckRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessCheckRequestBodySerializer = {
  parse(json: any): AccessCheckRequestBody {
    return {
      ...extraProperties(json, ["checks"]),
      checks: json["checks"].map((item: any) => AccessCheckItemSerializer.parse(item)),
    };
  },

  serialize(value: AccessCheckRequestBody): any {
    return {
      ...extraProperties(value, ["checks"]),
      checks: value.checks.map((item: any) => AccessCheckItemSerializer.serialize(item)),
    };
  },
};
