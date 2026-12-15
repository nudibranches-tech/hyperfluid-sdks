// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type Layer, LayerSerializer } from "./layer.js";
/** One row of the index (`yggdrasil_items`, or an edge seen as an item). */
export interface ItemRecord {
  hash: string;
  key: string;
  layer: Layer | (string & {});
  /** Where it is written, relative to the repository root. */
  path: string;
  title: string;
}

/** Converts `ItemRecord` values from (`parse`) and to (`serialize`) their JSON form. */
export const ItemRecordSerializer = {
  parse(json: any, path = "$"): ItemRecord {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["hash", "key", "layer", "path", "title"]),
      hash: decodeString(json["hash"], path, "hash"),
      key: decodeString(json["key"], path, "key"),
      layer: LayerSerializer.parse(json["layer"], decodePath(path, "layer")),
      path: decodeString(json["path"], path, "path"),
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: ItemRecord): any {
    return {
      ...extraProperties(value, ["hash", "key", "layer", "path", "title"]),
      hash: value.hash,
      key: value.key,
      layer: LayerSerializer.serialize(value.layer),
      path: value.path,
      title: value.title,
    };
  },
};
