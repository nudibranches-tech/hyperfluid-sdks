// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeMap, decodeObject, decodeString } from "../decode.js";
/**
 * A saved New product: its id (the one its pages' URLs carry), its name, the workshop's state,
 * and, once an app was created from it, that app.
 */
export interface SavedProductDraft {
  createdAt: Date;
  form: { [key: string]: unknown };
  id: string;
  name: string;
  /**
   * The app created from it. A draft used for an app is kept (which conversation an app came
   * from), and its pages send on to the app's.
   */
  productId?: string | null | undefined;
  savedAt: Date;
  /** When the app was created from it; absent while it is a draft in progress. */
  usedAt?: Date | null | undefined;
}

/** Converts `SavedProductDraft` values from (`parse`) and to (`serialize`) their JSON form. */
export const SavedProductDraftSerializer = {
  parse(json: any, path = "$"): SavedProductDraft {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "form",
        "id",
        "name",
        "product_id",
        "saved_at",
        "used_at",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      form: decodeMap(json["form"], path, "form", (entry: any) => entry),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      productId:
        json["product_id"] != null
          ? decodeString(json["product_id"], path, "product_id")
          : json["product_id"],
      savedAt: decodeDateTime(json["saved_at"], path, "saved_at"),
      usedAt:
        json["used_at"] != null
          ? decodeDateTime(json["used_at"], path, "used_at")
          : json["used_at"],
    };
  },

  serialize(value: SavedProductDraft): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "form",
        "id",
        "name",
        "productId",
        "savedAt",
        "usedAt",
      ]),
      created_at: value.createdAt,
      form: value.form,
      id: value.id,
      name: value.name,
      product_id: value.productId,
      saved_at: value.savedAt,
      used_at: value.usedAt,
    };
  },
};
