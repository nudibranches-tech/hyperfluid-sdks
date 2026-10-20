// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Git hosting platforms Nextflow's SCM file knows. Serialised lowercase,
 * which is also the spelling Nextflow expects in `platform = '…'`.
 */
export const NextflowScmPlatform = {
  Github: "github",
  Gitlab: "gitlab",
  Gitea: "gitea",
  Bitbucket: "bitbucket",
} as const;
export type NextflowScmPlatform =
  | (typeof NextflowScmPlatform)[keyof typeof NextflowScmPlatform]
  | (string & {});

/** Converts `NextflowScmPlatform` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextflowScmPlatformSerializer = {
  parse(json: any, path = "$"): NextflowScmPlatform {
    return decodeString(json, path);
  },

  serialize(value: NextflowScmPlatform): any {
    return value;
  },
};
