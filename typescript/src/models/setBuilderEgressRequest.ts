// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** Replace the hosts allowed for the product's Builder sessions (to take some away). */
export interface SetBuilderEgressRequest {
  fqdns: string[];
}

/** Converts `SetBuilderEgressRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetBuilderEgressRequestSerializer = {
  parse(json: any, path = "$"): SetBuilderEgressRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["fqdns"]),
      fqdns: decodeList(json["fqdns"], path, "fqdns", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
    };
  },

  serialize(value: SetBuilderEgressRequest): any {
    return {
      ...extraProperties(value, ["fqdns"]),
      fqdns: value.fqdns,
    };
  },
};
