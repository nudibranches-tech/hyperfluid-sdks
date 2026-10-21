// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * One `(digest, image_ref)` pair, the minimal image identity a workload row
 * lists.
 */
export interface ImageRef {
  digest: string;
  imageRef: string;
}

/** Converts `ImageRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImageRefSerializer = {
  parse(json: any, path = "$"): ImageRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["digest", "image_ref"]),
      digest: decodeString(json["digest"], path, "digest"),
      imageRef: decodeString(json["image_ref"], path, "image_ref"),
    };
  },

  serialize(value: ImageRef): any {
    return {
      ...extraProperties(value, ["digest", "imageRef"]),
      digest: value.digest,
      image_ref: value.imageRef,
    };
  },
};
