// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Nothing says who created it. */
export interface CrdOwnerUnknownVariant {
  kind: "unknown";
}

/** Converts `CrdOwnerUnknownVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CrdOwnerUnknownVariantSerializer = {
  parse(json: any, path = "$"): CrdOwnerUnknownVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "unknown")
          : "unknown",
    };
  },

  serialize(value: CrdOwnerUnknownVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "unknown",
    };
  },
};
