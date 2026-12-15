// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * The stream stopped; what arrived stays. `code` says why in a word the console translates
 * (`model_auth_failed`, `model_secret_missing`, `model_timeout`, `model_unavailable`…), and
 * `reason` what the provider answered when it was the provider (never a key, never ours).
 */
export interface DraftEventErrorVariant {
  code: string;
  reason?: string | null | undefined;
  type: "error";
}

/** Converts `DraftEventErrorVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftEventErrorVariantSerializer = {
  parse(json: any, path = "$"): DraftEventErrorVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["code", "reason", "type"]),
      code: decodeString(json["code"], path, "code"),
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "error")
          : "error",
    };
  },

  serialize(value: DraftEventErrorVariant): any {
    return {
      ...extraProperties(value, ["code", "reason", "type"]),
      code: value.code,
      reason: value.reason,
      type: value.type ?? "error",
    };
  },
};
