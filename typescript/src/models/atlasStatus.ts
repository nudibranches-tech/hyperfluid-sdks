// this file is @generated
import { decodeString } from "../decode.js";

export const AtlasStatus = {
  Draft: "draft",
  Published: "published",
  InProgress: "in_progress",
  Completed: "completed",
} as const;
export type AtlasStatus = (typeof AtlasStatus)[keyof typeof AtlasStatus];

/** Converts `AtlasStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasStatusSerializer = {
  parse(json: any, path = "$"): AtlasStatus {
    return decodeString(json, path) as AtlasStatus;
  },

  serialize(value: AtlasStatus | (string & {})): any {
    return value;
  },
};
