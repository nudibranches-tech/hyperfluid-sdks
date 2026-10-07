// this file is @generated
import { extraProperties } from "../json.js";
/** A single base image the picker may offer: vetted and not retired. */
export interface VettedBaseResponse {
  /** Fully-qualified image reference. */
  image: string;
}

/** Converts `VettedBaseResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const VettedBaseResponseSerializer = {
  parse(json: any): VettedBaseResponse {
    return {
      ...extraProperties(json, ["image"]),
      image: json["image"],
    };
  },

  serialize(value: VettedBaseResponse): any {
    return {
      ...extraProperties(value, ["image"]),
      image: value.image,
    };
  },
};
