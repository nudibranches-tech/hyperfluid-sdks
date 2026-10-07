// this file is @generated
import { extraProperties } from "../json.js";

export interface RunnerFlavorDtoC4Variant {
  kind: "c4";
}

/** Converts `RunnerFlavorDtoC4Variant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorDtoC4VariantSerializer = {
  parse(json: any): RunnerFlavorDtoC4Variant {
    return {
      ...extraProperties(json, ["kind"]),
      kind: json["kind"] ?? "c4",
    };
  },

  serialize(value: RunnerFlavorDtoC4Variant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "c4",
    };
  },
};
