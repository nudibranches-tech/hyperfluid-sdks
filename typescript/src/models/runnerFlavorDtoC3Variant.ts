// this file is @generated
import { extraProperties } from "../json.js";

export interface RunnerFlavorDtoC3Variant {
  kind: "c3";
}

/** Converts `RunnerFlavorDtoC3Variant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorDtoC3VariantSerializer = {
  parse(json: any): RunnerFlavorDtoC3Variant {
    return {
      ...extraProperties(json, ["kind"]),
      kind: json["kind"] ?? "c3",
    };
  },

  serialize(value: RunnerFlavorDtoC3Variant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "c3",
    };
  },
};
