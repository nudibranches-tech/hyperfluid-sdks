// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface DecideAccessRequestBody {
  /** An optional note kept with the approval, at most 2000 characters. */
  comment?: string | null | undefined;
  /**
   * The `impact_hash` of the impact you read for this request
   * (`GET .../impact`). The decision is refused with `IMPACT_CHANGED` when
   * the request, or what approving it would do, is no longer what it was.
   * Required for a request for access; a request of another kind has no
   * impact and ignores it.
   */
  impactHash?: string | null | undefined;
}

/** Converts `DecideAccessRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const DecideAccessRequestBodySerializer = {
  parse(json: any, path = "$"): DecideAccessRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["comment", "impact_hash"]),
      comment:
        json["comment"] != null
          ? decodeString(json["comment"], path, "comment")
          : json["comment"],
      impactHash:
        json["impact_hash"] != null
          ? decodeString(json["impact_hash"], path, "impact_hash")
          : json["impact_hash"],
    };
  },

  serialize(value: DecideAccessRequestBody): any {
    return {
      ...extraProperties(value, ["comment", "impactHash"]),
      comment: value.comment,
      impact_hash: value.impactHash,
    };
  },
};
