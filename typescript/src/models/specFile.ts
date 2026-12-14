// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type Layer, LayerSerializer } from "./layer.js";
/** A file of the Spec as the repository holds it. */
export interface SpecFile {
  content: string;
  layer?: (Layer | (string & {})) | null | undefined;
  path: string;
}

/** Converts `SpecFile` values from (`parse`) and to (`serialize`) their JSON form. */
export const SpecFileSerializer = {
  parse(json: any, path = "$"): SpecFile {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["content", "layer", "path"]),
      content: decodeString(json["content"], path, "content"),
      layer:
        json["layer"] != null
          ? LayerSerializer.parse(json["layer"], decodePath(path, "layer"))
          : json["layer"],
      path: decodeString(json["path"], path, "path"),
    };
  },

  serialize(value: SpecFile): any {
    return {
      ...extraProperties(value, ["content", "layer", "path"]),
      content: value.content,
      layer: value.layer != null ? LayerSerializer.serialize(value.layer) : value.layer,
      path: value.path,
    };
  },
};
