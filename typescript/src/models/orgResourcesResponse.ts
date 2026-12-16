// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import { type InventoryKind, InventoryKindSerializer } from "./inventoryKind.js";
import { type ResourceItem, ResourceItemSerializer } from "./resourceItem.js";

export interface OrgResourcesResponse {
  items: ResourceItem[];
  /**
   * The kinds the caller may see some of, whatever the filters: the
   * products the organization has and the caller's list pages would show.
   */
  kinds: (InventoryKind | (string & {}))[];
  page: number;
  perPage: number;
  total: number;
}

/** Converts `OrgResourcesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgResourcesResponseSerializer = {
  parse(json: any, path = "$"): OrgResourcesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["items", "kinds", "page", "per_page", "total"]),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        ResourceItemSerializer.parse(item, decodePath(p, i))
      ),
      kinds: decodeList(json["kinds"], path, "kinds", (item: any, p: string, i: number) =>
        InventoryKindSerializer.parse(item, decodePath(p, i))
      ),
      page: decodeInteger(json["page"], path, "page"),
      perPage: decodeInteger(json["per_page"], path, "per_page"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: OrgResourcesResponse): any {
    return {
      ...extraProperties(value, ["items", "kinds", "page", "perPage", "total"]),
      items: value.items.map((item: any) => ResourceItemSerializer.serialize(item)),
      kinds: value.kinds.map((item: any) => InventoryKindSerializer.serialize(item)),
      page: value.page,
      per_page: value.perPage,
      total: value.total,
    };
  },
};
