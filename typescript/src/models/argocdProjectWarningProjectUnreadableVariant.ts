// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ArgocdProjectWarningProjectUnreadableVariant {
  kind: "project_unreadable";
}

/** Converts `ArgocdProjectWarningProjectUnreadableVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdProjectWarningProjectUnreadableVariantSerializer = {
  parse(json: any, path = "$"): ArgocdProjectWarningProjectUnreadableVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "project_unreadable")
          : "project_unreadable",
    };
  },

  serialize(value: ArgocdProjectWarningProjectUnreadableVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "project_unreadable",
    };
  },
};
