// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ArgocdOriginStandaloneVariant {
  kind: "standalone";
}

/** Converts `ArgocdOriginStandaloneVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdOriginStandaloneVariantSerializer = {
  parse(json: any, path = "$"): ArgocdOriginStandaloneVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "standalone")
          : "standalone",
    };
  },

  serialize(value: ArgocdOriginStandaloneVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "standalone",
    };
  },
};
