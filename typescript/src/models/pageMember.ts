// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type PageMemberItemsItem,
  PageMemberItemsItemSerializer,
} from "./pageMemberItemsItem.js";

export interface PageMember {
  items: PageMemberItemsItem[];
  total: number;
}

/** Converts `PageMember` values from (`parse`) and to (`serialize`) their JSON form. */
export const PageMemberSerializer = {
  parse(json: any, path = "$"): PageMember {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["items", "total"]),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        PageMemberItemsItemSerializer.parse(item, decodePath(p, i))
      ),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: PageMember): any {
    return {
      ...extraProperties(value, ["items", "total"]),
      items: value.items.map((item: any) =>
        PageMemberItemsItemSerializer.serialize(item)
      ),
      total: value.total,
    };
  },
};
