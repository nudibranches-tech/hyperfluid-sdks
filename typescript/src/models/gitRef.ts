// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type GitRefBranchVariant,
  GitRefBranchVariantSerializer,
} from "./gitRefBranchVariant.js";
import { type GitRefTagVariant, GitRefTagVariantSerializer } from "./gitRefTagVariant.js";

export interface GitRefBranch extends GitRefBranchVariant {
  type: "Branch";
}
export interface GitRefTag extends GitRefTagVariant {
  type: "Tag";
}

/**
 * Which revision of the repository the file is read at.
 *
 * Serialized with a `type` discriminator (`{type: Branch, name}` /
 * `{type: Tag, pattern}`). Its CRD schema is written by hand: the one schemars
 * derives for a multi-variant tagged enum is a `oneOf` that kube cannot make
 * structural.
 */
export type GitRef = GitRefBranch | GitRefTag;

/** Converts `GitRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const GitRefSerializer = {
  parse(json: any, path = "$"): GitRef {
    decodeObject(json, path);
    switch (json["type"]) {
      case "Branch":
        return {
          ...GitRefBranchVariantSerializer.parse(json, path),
          type: "Branch",
        };
      case "Tag":
        return {
          ...GitRefTagVariantSerializer.parse(json, path),
          type: "Tag",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: GitRef): any {
    switch (value.type) {
      case "Branch":
        return {
          ...GitRefBranchVariantSerializer.serialize(value),
          type: "Branch",
        };
      case "Tag":
        return {
          ...GitRefTagVariantSerializer.serialize(value),
          type: "Tag",
        };
      default:
        return value;
    }
  },
};
