// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Points an application at another branch, tag or version. */
export interface ArgocdChangeRevisionRequest {
  /**
   * A plain name: at most 255 of `A-Za-z0-9._/+@-`, no `..`, `refs/` only
   * as `refs/heads/` or `refs/tags/`.
   */
  revision: string;
}

/** Converts `ArgocdChangeRevisionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdChangeRevisionRequestSerializer = {
  parse(json: any, path = "$"): ArgocdChangeRevisionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["revision"]),
      revision: decodeString(json["revision"], path, "revision"),
    };
  },

  serialize(value: ArgocdChangeRevisionRequest): any {
    return {
      ...extraProperties(value, ["revision"]),
      revision: value.revision,
    };
  },
};
