// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface AcceptEgressOfferRequest {
  comment?: string | null | undefined;
  /** RFC 3339, in the future. */
  expiresAt?: string | null | undefined;
}

/** Converts `AcceptEgressOfferRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AcceptEgressOfferRequestSerializer = {
  parse(json: any, path = "$"): AcceptEgressOfferRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["comment", "expires_at"]),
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

  serialize(value: AcceptEgressOfferRequest): any {
    return {
      ...extraProperties(value, ["comment", "expiresAt"]),
      comment: value.comment,
      expires_at: value.expiresAt,
    };
  },
};
