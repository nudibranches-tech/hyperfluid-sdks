// this file is @generated
import { decodeString } from "../decode.js";

export const AtlasVisibility = {
  Private: "private",
  Organization: "organization",
} as const;
export type AtlasVisibility =
  | (typeof AtlasVisibility)[keyof typeof AtlasVisibility]
  | (string & {});

/** Converts `AtlasVisibility` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasVisibilitySerializer = {
  parse(json: any, path = "$"): AtlasVisibility {
    return decodeString(json, path);
  },

  serialize(value: AtlasVisibility): any {
    return value;
  },
};
