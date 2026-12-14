// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type Layer, LayerSerializer } from "./layer.js";
import { type TouchedItem, TouchedItemSerializer } from "./touchedItem.js";
/** A node the Change touches, in which layers, and which items. */
export interface Touched {
  items: TouchedItem[];
  layers: Layer[];
  node: string;
}

/** Converts `Touched` values from (`parse`) and to (`serialize`) their JSON form. */
export const TouchedSerializer = {
  parse(json: any, path = "$"): Touched {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["items", "layers", "node"]),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        TouchedItemSerializer.parse(item, decodePath(p, i))
      ),
      layers: decodeList(
        json["layers"],
        path,
        "layers",
        (item: any, p: string, i: number) => LayerSerializer.parse(item, decodePath(p, i))
      ),
      node: decodeString(json["node"], path, "node"),
    };
  },

  serialize(value: Touched): any {
    return {
      ...extraProperties(value, ["items", "layers", "node"]),
      items: value.items.map((item: any) => TouchedItemSerializer.serialize(item)),
      layers: value.layers.map((item: any) => LayerSerializer.serialize(item)),
      node: value.node,
    };
  },
};
