// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * `POST releases/{release_id}/sign-off`: the failing Examples the sign-off accepts; every one that
 * fails on Staging must be listed (409 `failing_not_accepted`). Every Example no Staging check ran
 * must be listed in `accepted_unchecked` (409 `unchecked_examples`, followed by their ids).
 */
export interface SignOffRequest {
  acceptFailing?: string[] | undefined;
  acceptedUnchecked?: string[] | undefined;
}

/** Converts `SignOffRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SignOffRequestSerializer = {
  parse(json: any, path = "$"): SignOffRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["accept_failing", "accepted_unchecked"]),
      acceptFailing:
        json["accept_failing"] != null
          ? decodeList(
              json["accept_failing"],
              path,
              "accept_failing",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      acceptedUnchecked:
        json["accepted_unchecked"] != null
          ? decodeList(
              json["accepted_unchecked"],
              path,
              "accepted_unchecked",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
    };
  },

  serialize(value: SignOffRequest): any {
    return {
      ...extraProperties(value, ["acceptFailing", "acceptedUnchecked"]),
      accept_failing: value.acceptFailing,
      accepted_unchecked: value.acceptedUnchecked,
    };
  },
};
