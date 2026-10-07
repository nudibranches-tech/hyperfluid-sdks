// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): ListContextualRestrictionsResponse {
    return {
      ...extraProperties(json, ["restrictions"]),
      restrictions: json["restrictions"].map((item: any) =>
        ContextualRestrictionResponseSerializer.parse(item)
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
