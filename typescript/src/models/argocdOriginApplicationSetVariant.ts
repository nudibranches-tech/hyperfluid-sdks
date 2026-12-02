// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ArgocdOriginApplicationSetVariant {
  kind: "application_set";
  name: string;
}

/** Converts `ArgocdOriginApplicationSetVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdOriginApplicationSetVariantSerializer = {
  parse(json: any, path = "$"): ArgocdOriginApplicationSetVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "name"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "application_set")
          : "application_set",
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: ArgocdOriginApplicationSetVariant): any {
    return {
      ...extraProperties(value, ["kind", "name"]),
      kind: value.kind ?? "application_set",
      name: value.name,
    };
  },
};
