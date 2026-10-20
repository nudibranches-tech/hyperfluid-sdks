// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface RunnerFlavorDtoC3Variant {
  kind: "c3";
}

/** Converts `RunnerFlavorDtoC3Variant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorDtoC3VariantSerializer = {
  parse(json: any, path = "$"): RunnerFlavorDtoC3Variant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind"]),
      kind:
        json["kind"] != null ? (decodeString(json["kind"], path, "kind") as "c3") : "c3",
    };
  },

  serialize(value: RunnerFlavorDtoC3Variant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "c3",
    };
  },
};
