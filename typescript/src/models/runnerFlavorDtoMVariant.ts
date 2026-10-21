// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface RunnerFlavorDtoMVariant {
  kind: "m";
}

/** Converts `RunnerFlavorDtoMVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorDtoMVariantSerializer = {
  parse(json: any, path = "$"): RunnerFlavorDtoMVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind"]),
      kind:
        json["kind"] != null ? (decodeString(json["kind"], path, "kind") as "m") : "m",
    };
  },

  serialize(value: RunnerFlavorDtoMVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "m",
    };
  },
};
