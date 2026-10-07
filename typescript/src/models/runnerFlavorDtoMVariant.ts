// this file is @generated
import { extraProperties } from "../json.js";

export interface RunnerFlavorDtoMVariant {
  kind: "m";
}

/** Converts `RunnerFlavorDtoMVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorDtoMVariantSerializer = {
  parse(json: any): RunnerFlavorDtoMVariant {
    return {
      ...extraProperties(json, ["kind"]),
      kind: json["kind"] ?? "m",
    };
  },

  serialize(value: RunnerFlavorDtoMVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "m",
    };
  },
};
