// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface PrRequest {
  /**
   * Push even though the clone's `origin` is not the repository registered
   * for this directory (a reused folder, or a deliberate repoint such as a
   * fork). Without it such a push answers 409 `origin_mismatch`, with the real
   * origin in `fields[1]`; resend with `true` only after the user confirmed
   * that origin. Local commits never need it.
   */
  allowOriginMismatch?: boolean | null | undefined;
  body?: string | undefined;
  title: string;
}

/** Converts `PrRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PrRequestSerializer = {
  parse(json: any, path = "$"): PrRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["allow_origin_mismatch", "body", "title"]),
      allowOriginMismatch:
        json["allow_origin_mismatch"] != null
          ? decodeBoolean(json["allow_origin_mismatch"], path, "allow_origin_mismatch")
          : json["allow_origin_mismatch"],
      body: json["body"] != null ? decodeString(json["body"], path, "body") : undefined,
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: PrRequest): any {
    return {
      ...extraProperties(value, ["allowOriginMismatch", "body", "title"]),
      allow_origin_mismatch: value.allowOriginMismatch,
      body: value.body,
      title: value.title,
    };
  },
};
