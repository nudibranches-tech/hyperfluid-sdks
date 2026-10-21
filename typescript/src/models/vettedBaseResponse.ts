// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A single base image the picker may offer: vetted and not retired. */
export interface VettedBaseResponse {
  /** Fully-qualified image reference. */
  image: string;
}

/** Converts `VettedBaseResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const VettedBaseResponseSerializer = {
  parse(json: any, path = "$"): VettedBaseResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["image"]),
      image: decodeString(json["image"], path, "image"),
    };
  },

  serialize(value: VettedBaseResponse): any {
    return {
      ...extraProperties(value, ["image"]),
      image: value.image,
    };
  },
};
