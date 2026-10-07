// this file is @generated
import { extraProperties } from "../json.js";

export interface RunnerFlavorDtoC8Variant {
  kind: "c8";
}

/** Converts `RunnerFlavorDtoC8Variant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorDtoC8VariantSerializer = {
  parse(json: any): RunnerFlavorDtoC8Variant {
    return {
      ...extraProperties(json, ["kind"]),
      kind: json["kind"] ?? "c8",
    };
  },

  serialize(value: RunnerFlavorDtoC8Variant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "c8",
    };
  },
};
