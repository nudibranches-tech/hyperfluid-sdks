// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type VirtualDesktopResponse,
  VirtualDesktopResponseSerializer,
} from "./virtualDesktopResponse.js";

export interface ListMyVirtualDesktopsResponse {
  items: VirtualDesktopResponse[];
}

/** Converts `ListMyVirtualDesktopsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListMyVirtualDesktopsResponseSerializer = {
  parse(json: any, path = "$"): ListMyVirtualDesktopsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["items"]),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        VirtualDesktopResponseSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ListMyVirtualDesktopsResponse): any {
    return {
      ...extraProperties(value, ["items"]),
      items: value.items.map((item: any) =>
        VirtualDesktopResponseSerializer.serialize(item)
      ),
    };
  },
};
