// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type AccessCheckItem, AccessCheckItemSerializer } from "./accessCheckItem.js";

export interface ExplainAccessBody {
  /** 1 to 50 checks. Each one counts against 100 checks a minute. */
  checks: AccessCheckItem[];
}

/** Converts `ExplainAccessBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExplainAccessBodySerializer = {
  parse(json: any, path = "$"): ExplainAccessBody {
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

  serialize(value: ExplainAccessBody): any {
    return {
      ...extraProperties(value, ["checks"]),
      checks: value.checks.map((item: any) => AccessCheckItemSerializer.serialize(item)),
    };
  },
};
