// this file is @generated
import { decodeString } from "../decode.js";
/** `previews:` of an attached resource: what a Spec says its Previews get of it. */
export const PreviewsChoice = {
  Shared: "shared",
} as const;
export type PreviewsChoice = (typeof PreviewsChoice)[keyof typeof PreviewsChoice];

/** Converts `PreviewsChoice` values from (`parse`) and to (`serialize`) their JSON form. */
export const PreviewsChoiceSerializer = {
  parse(json: any, path = "$"): PreviewsChoice {
    return decodeString(json, path) as PreviewsChoice;
  },

  serialize(value: PreviewsChoice | (string & {})): any {
    return value;
  },
};
