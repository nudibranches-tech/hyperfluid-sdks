// this file is @generated
import { extraProperties } from "../json.js";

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
  parse(json: any): CheckoutRequest {
    return {
      ...extraProperties(json, ["branch", "create"]),
      branch: json["branch"],
      create: json["create"],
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
