// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ArgocdNoticeRevisionRevertedVariant {
  kind: "revision_reverted";
}

/** Converts `ArgocdNoticeRevisionRevertedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdNoticeRevisionRevertedVariantSerializer = {
  parse(json: any, path = "$"): ArgocdNoticeRevisionRevertedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "revision_reverted")
          : "revision_reverted",
    };
  },

  serialize(value: ArgocdNoticeRevisionRevertedVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "revision_reverted",
    };
  },
};
