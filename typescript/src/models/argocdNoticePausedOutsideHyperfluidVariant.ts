// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ArgocdNoticePausedOutsideHyperfluidVariant {
  kind: "paused_outside_hyperfluid";
}

/** Converts `ArgocdNoticePausedOutsideHyperfluidVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdNoticePausedOutsideHyperfluidVariantSerializer = {
  parse(json: any, path = "$"): ArgocdNoticePausedOutsideHyperfluidVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "paused_outside_hyperfluid")
          : "paused_outside_hyperfluid",
    };
  },

  serialize(value: ArgocdNoticePausedOutsideHyperfluidVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "paused_outside_hyperfluid",
    };
  },
};
