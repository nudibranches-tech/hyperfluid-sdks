// this file is @generated
import { decodeString } from "../decode.js";
/** Git hosting provider of an image source. */
export const GitProvider = {
  Github: "github",
  Gitlab: "gitlab",
  Forgejo: "forgejo",
} as const;
export type GitProvider = (typeof GitProvider)[keyof typeof GitProvider];

/** Converts `GitProvider` values from (`parse`) and to (`serialize`) their JSON form. */
export const GitProviderSerializer = {
  parse(json: any, path = "$"): GitProvider {
    return decodeString(json, path) as GitProvider;
  },

  serialize(value: GitProvider | (string & {})): any {
    return value;
  },
};
