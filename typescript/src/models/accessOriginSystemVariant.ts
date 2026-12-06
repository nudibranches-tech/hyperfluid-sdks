// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Written by the platform. */
export interface AccessOriginSystemVariant {
  kind: "system";
}

/** Converts `AccessOriginSystemVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessOriginSystemVariantSerializer = {
  parse(json: any, path = "$"): AccessOriginSystemVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "system")
          : "system",
    };
  },

  serialize(value: AccessOriginSystemVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "system",
    };
  },
};
