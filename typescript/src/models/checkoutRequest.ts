// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface CheckoutRequest {
  /** Branch to switch to (or create when `create` is true). */
  branch: string;
  /**
   * Create the branch from the current HEAD instead of switching to an
   * existing one (`git checkout -b`).
   */
  create?: boolean | undefined;
}

/** Converts `CheckoutRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CheckoutRequestSerializer = {
  parse(json: any, path = "$"): CheckoutRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["branch", "create"]),
      branch: decodeString(json["branch"], path, "branch"),
      create:
        json["create"] != null
          ? decodeBoolean(json["create"], path, "create")
          : undefined,
    };
  },

  serialize(value: CheckoutRequest): any {
    return {
      ...extraProperties(value, ["branch", "create"]),
      branch: value.branch,
      create: value.create,
    };
  },
};
