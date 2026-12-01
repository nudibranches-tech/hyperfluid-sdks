// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type PlacementDefaultItem,
  PlacementDefaultItemSerializer,
} from "./placementDefaultItem.js";
/** The defaults an organization has set (D5), per product and level. */
export interface PlacementDefaults {
  /** Sorted by product, organization level first, then harbor. */
  items: PlacementDefaultItem[];
}

/** Converts `PlacementDefaults` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlacementDefaultsSerializer = {
  parse(json: any, path = "$"): PlacementDefaults {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["items"]),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        PlacementDefaultItemSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: PlacementDefaults): any {
    return {
      ...extraProperties(value, ["items"]),
      items: value.items.map((item: any) =>
        PlacementDefaultItemSerializer.serialize(item)
      ),
    };
  },
};
