// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Written before the origin was recorded. */
export interface AccessOriginUnknownVariant {
  kind: "unknown";
}

/** Converts `AccessOriginUnknownVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessOriginUnknownVariantSerializer = {
  parse(json: any, path = "$"): AccessOriginUnknownVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "unknown")
          : "unknown",
    };
  },

  serialize(value: AccessOriginUnknownVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "unknown",
    };
  },
};
