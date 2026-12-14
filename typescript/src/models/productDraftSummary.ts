// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";
/** A draft in progress as "My apps" lists it: what it is called and when it was last saved. */
export interface ProductDraftSummary {
  createdAt: Date;
  id: string;
  name: string;
  savedAt: Date;
}

/** Converts `ProductDraftSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProductDraftSummarySerializer = {
  parse(json: any, path = "$"): ProductDraftSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["created_at", "id", "name", "saved_at"]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      savedAt: decodeDateTime(json["saved_at"], path, "saved_at"),
    };
  },

  serialize(value: ProductDraftSummary): any {
    return {
      ...extraProperties(value, ["createdAt", "id", "name", "savedAt"]),
      created_at: value.createdAt,
      id: value.id,
      name: value.name,
      saved_at: value.savedAt,
    };
  },
};
