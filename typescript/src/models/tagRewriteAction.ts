// this file is @generated
import { decodeString } from "../decode.js";
/** What a rewrite does to the tags it names. */
export const TagRewriteAction = {
  Rename: "rename",
  Merge: "merge",
  Delete: "delete",
} as const;
export type TagRewriteAction = (typeof TagRewriteAction)[keyof typeof TagRewriteAction];

/** Converts `TagRewriteAction` values from (`parse`) and to (`serialize`) their JSON form. */
export const TagRewriteActionSerializer = {
  parse(json: any, path = "$"): TagRewriteAction {
    return decodeString(json, path) as TagRewriteAction;
  },

  serialize(value: TagRewriteAction | (string & {})): any {
    return value;
  },
};
