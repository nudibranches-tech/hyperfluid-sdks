// this file is @generated
import { extraProperties } from "../json.js";
/**
 * No ownership markers at all — legacy CRD or created by a tool we
 * don't recognize.
 */
export interface CrdOwnerUnknownVariant {
  kind: "unknown";
}

/** Converts `CrdOwnerUnknownVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CrdOwnerUnknownVariantSerializer = {
  parse(json: any): CrdOwnerUnknownVariant {
    return {
      ...extraProperties(json, ["kind"]),
      kind: json["kind"] ?? "unknown",
    };
  },

  serialize(value: CrdOwnerUnknownVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "unknown",
    };
  },
};
