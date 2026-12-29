// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface AcceptEgressItemRequest {
  /**
   * Write a reference to the platform rule that covers the item, instead
   * of the item's own rule (the item's rule when none covers it whole).
   */
  asReference?: boolean | null | undefined;
  comment?: string | null | undefined;
  /** RFC 3339, in the future. */
  expiresAt?: string | null | undefined;
}

/** Converts `AcceptEgressItemRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AcceptEgressItemRequestSerializer = {
  parse(json: any, path = "$"): AcceptEgressItemRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["as_reference", "comment", "expires_at"]),
      asReference:
        json["as_reference"] != null
          ? decodeBoolean(json["as_reference"], path, "as_reference")
          : json["as_reference"],
      comment:
        json["comment"] != null
          ? decodeString(json["comment"], path, "comment")
          : json["comment"],
      expiresAt:
        json["expires_at"] != null
          ? decodeString(json["expires_at"], path, "expires_at")
          : json["expires_at"],
    };
  },

  serialize(value: AcceptEgressItemRequest): any {
    return {
      ...extraProperties(value, ["asReference", "comment", "expiresAt"]),
      as_reference: value.asReference,
      comment: value.comment,
      expires_at: value.expiresAt,
    };
  },
};
