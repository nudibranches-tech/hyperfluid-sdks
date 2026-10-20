// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Stamped with `source=ui`. Deleting from the UI is the normal path. */
export interface CrdOwnerUiVariant {
  kind: "ui";
}

/** Converts `CrdOwnerUiVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CrdOwnerUiVariantSerializer = {
  parse(json: any, path = "$"): CrdOwnerUiVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind"]),
      kind:
        json["kind"] != null ? (decodeString(json["kind"], path, "kind") as "ui") : "ui",
    };
  },

  serialize(value: CrdOwnerUiVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "ui",
    };
  },
};
