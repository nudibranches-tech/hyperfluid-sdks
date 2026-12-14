// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type SavedProductDraft,
  SavedProductDraftSerializer,
} from "./savedProductDraft.js";
/**
 * The caller's newest draft in progress in this catalog, when they have one (the routes without
 * an id, kept for a console that still calls them).
 */
export interface ProductDraftSlot {
  draft?: SavedProductDraft | null | undefined;
}

/** Converts `ProductDraftSlot` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProductDraftSlotSerializer = {
  parse(json: any, path = "$"): ProductDraftSlot {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["draft"]),
      draft:
        json["draft"] != null
          ? SavedProductDraftSerializer.parse(json["draft"], decodePath(path, "draft"))
          : json["draft"],
    };
  },

  serialize(value: ProductDraftSlot): any {
    return {
      ...extraProperties(value, ["draft"]),
      draft:
        value.draft != null
          ? SavedProductDraftSerializer.serialize(value.draft)
          : value.draft,
    };
  },
};
