// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type PagePoolUserItemsItem,
  PagePoolUserItemsItemSerializer,
} from "./pagePoolUserItemsItem.js";

export interface PagePoolUser {
  items: PagePoolUserItemsItem[];
  total: number;
}

/** Converts `PagePoolUser` values from (`parse`) and to (`serialize`) their JSON form. */
export const PagePoolUserSerializer = {
  parse(json: any, path = "$"): PagePoolUser {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["items", "total"]),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        PagePoolUserItemsItemSerializer.parse(item, decodePath(p, i))
      ),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: PagePoolUser): any {
    return {
      ...extraProperties(value, ["items", "total"]),
      items: value.items.map((item: any) =>
        PagePoolUserItemsItemSerializer.serialize(item)
      ),
      total: value.total,
    };
  },
};
