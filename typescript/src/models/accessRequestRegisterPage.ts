// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AccessRequestRegisterItem,
  AccessRequestRegisterItemSerializer,
} from "./accessRequestRegisterItem.js";
/** One page of the register, newest first. */
export interface AccessRequestRegisterPage {
  items: AccessRequestRegisterItem[];
  /** Pass it as `cursor` for the next page; absent on the last. */
  nextCursor?: string | null | undefined;
}

/** Converts `AccessRequestRegisterPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestRegisterPageSerializer = {
  parse(json: any, path = "$"): AccessRequestRegisterPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["items", "next_cursor"]),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        AccessRequestRegisterItemSerializer.parse(item, decodePath(p, i))
      ),
      nextCursor:
        json["next_cursor"] != null
          ? decodeString(json["next_cursor"], path, "next_cursor")
          : json["next_cursor"],
    };
  },

  serialize(value: AccessRequestRegisterPage): any {
    return {
      ...extraProperties(value, ["items", "nextCursor"]),
      items: value.items.map((item: any) =>
        AccessRequestRegisterItemSerializer.serialize(item)
      ),
      next_cursor: value.nextCursor,
    };
  },
};
