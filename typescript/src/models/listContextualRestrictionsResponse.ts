// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type ContextualRestrictionResponse,
  ContextualRestrictionResponseSerializer,
} from "./contextualRestrictionResponse.js";
/** Response for list of contextual restrictions. */
export interface ListContextualRestrictionsResponse {
  restrictions: ContextualRestrictionResponse[];
}

/** Converts `ListContextualRestrictionsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListContextualRestrictionsResponseSerializer = {
  parse(json: any, path = "$"): ListContextualRestrictionsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["restrictions"]),
      restrictions: decodeList(
        json["restrictions"],
        path,
        "restrictions",
        (item: any, p: string, i: number) =>
          ContextualRestrictionResponseSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ListContextualRestrictionsResponse): any {
    return {
      ...extraProperties(value, ["restrictions"]),
      restrictions: value.restrictions.map((item: any) =>
        ContextualRestrictionResponseSerializer.serialize(item)
      ),
    };
  },
};
