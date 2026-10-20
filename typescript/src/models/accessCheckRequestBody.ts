// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type AccessCheckItem, AccessCheckItemSerializer } from "./accessCheckItem.js";

export interface AccessCheckRequestBody {
  checks: AccessCheckItem[];
}

/** Converts `AccessCheckRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessCheckRequestBodySerializer = {
  parse(json: any, path = "$"): AccessCheckRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["checks"]),
      checks: decodeList(
        json["checks"],
        path,
        "checks",
        (item: any, p: string, i: number) =>
          AccessCheckItemSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: AccessCheckRequestBody): any {
    return {
      ...extraProperties(value, ["checks"]),
      checks: value.checks.map((item: any) => AccessCheckItemSerializer.serialize(item)),
    };
  },
};
