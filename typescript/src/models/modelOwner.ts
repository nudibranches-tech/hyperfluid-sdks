// this file is @generated
import { decodeString } from "../decode.js";
/** Whether a model is one of the platform's or one of the organization's own. */
export const ModelOwner = {
  Shared: "shared",
  Organization: "organization",
} as const;
export type ModelOwner = (typeof ModelOwner)[keyof typeof ModelOwner];

/** Converts `ModelOwner` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelOwnerSerializer = {
  parse(json: any, path = "$"): ModelOwner {
    return decodeString(json, path) as ModelOwner;
  },

  serialize(value: ModelOwner | (string & {})): any {
    return value;
  },
};
