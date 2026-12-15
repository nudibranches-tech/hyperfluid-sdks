// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type Layer, LayerSerializer } from "./layer.js";
/** A comment on a Change: about the whole Change, one layer, or one Spec item. */
export interface CommentRequest {
  /** 1 to 4000 characters once trimmed. */
  body: string;
  /** The key of the Spec item it is about (`<node>/<kind>/<id>`), when it is about one. */
  item?: string | null | undefined;
  layer?: Layer | null | undefined;
}

/** Converts `CommentRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CommentRequestSerializer = {
  parse(json: any, path = "$"): CommentRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["body", "item", "layer"]),
      body: decodeString(json["body"], path, "body"),
      item:
        json["item"] != null ? decodeString(json["item"], path, "item") : json["item"],
      layer:
        json["layer"] != null
          ? LayerSerializer.parse(json["layer"], decodePath(path, "layer"))
          : json["layer"],
    };
  },

  serialize(value: CommentRequest): any {
    return {
      ...extraProperties(value, ["body", "item", "layer"]),
      body: value.body,
      item: value.item,
      layer: value.layer != null ? LayerSerializer.serialize(value.layer) : value.layer,
    };
  },
};
