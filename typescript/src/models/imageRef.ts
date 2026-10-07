// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): ImageRef {
    return {
      ...extraProperties(json, ["digest", "image_ref"]),
      digest: json["digest"],
      imageRef: json["image_ref"],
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
