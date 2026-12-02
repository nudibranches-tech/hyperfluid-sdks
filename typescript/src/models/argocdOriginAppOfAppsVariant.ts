// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ArgocdOriginAppOfAppsVariant {
  kind: "app_of_apps";
  parent: string;
}

/** Converts `ArgocdOriginAppOfAppsVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdOriginAppOfAppsVariantSerializer = {
  parse(json: any, path = "$"): ArgocdOriginAppOfAppsVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "parent"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "app_of_apps")
          : "app_of_apps",
      parent: decodeString(json["parent"], path, "parent"),
    };
  },

  serialize(value: ArgocdOriginAppOfAppsVariant): any {
    return {
      ...extraProperties(value, ["kind", "parent"]),
      kind: value.kind ?? "app_of_apps",
      parent: value.parent,
    };
  },
};
