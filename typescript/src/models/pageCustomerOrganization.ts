// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type PageCustomerOrganizationItemsItem,
  PageCustomerOrganizationItemsItemSerializer,
} from "./pageCustomerOrganizationItemsItem.js";

export interface PageCustomerOrganization {
  items: PageCustomerOrganizationItemsItem[];
  total: number;
}

/** Converts `PageCustomerOrganization` values from (`parse`) and to (`serialize`) their JSON form. */
export const PageCustomerOrganizationSerializer = {
  parse(json: any, path = "$"): PageCustomerOrganization {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["items", "total"]),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        PageCustomerOrganizationItemsItemSerializer.parse(item, decodePath(p, i))
      ),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: PageCustomerOrganization): any {
    return {
      ...extraProperties(value, ["items", "total"]),
      items: value.items.map((item: any) =>
        PageCustomerOrganizationItemsItemSerializer.serialize(item)
      ),
      total: value.total,
    };
  },
};
