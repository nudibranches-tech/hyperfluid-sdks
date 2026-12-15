// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type InboxChange, InboxChangeSerializer } from "./inboxChange.js";
/**
 * A Change whose next action could not be read, or a product whose Changes and releases could
 * not be: listed, never silently left out.
 */
export interface InboxUnread {
  change?: InboxChange | null | undefined;
  productId: string;
  productName: string;
}

/** Converts `InboxUnread` values from (`parse`) and to (`serialize`) their JSON form. */
export const InboxUnreadSerializer = {
  parse(json: any, path = "$"): InboxUnread {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["change", "product_id", "product_name"]),
      change:
        json["change"] != null
          ? InboxChangeSerializer.parse(json["change"], decodePath(path, "change"))
          : json["change"],
      productId: decodeString(json["product_id"], path, "product_id"),
      productName: decodeString(json["product_name"], path, "product_name"),
    };
  },

  serialize(value: InboxUnread): any {
    return {
      ...extraProperties(value, ["change", "productId", "productName"]),
      change:
        value.change != null
          ? InboxChangeSerializer.serialize(value.change)
          : value.change,
      product_id: value.productId,
      product_name: value.productName,
    };
  },
};
