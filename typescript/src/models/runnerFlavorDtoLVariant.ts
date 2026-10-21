// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface RunnerFlavorDtoLVariant {
  kind: "l";
}

/** Converts `RunnerFlavorDtoLVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorDtoLVariantSerializer = {
  parse(json: any, path = "$"): RunnerFlavorDtoLVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind"]),
      kind:
        json["kind"] != null ? (decodeString(json["kind"], path, "kind") as "l") : "l",
    };
  },

  serialize(value: RunnerFlavorDtoLVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "l",
    };
  },
};
