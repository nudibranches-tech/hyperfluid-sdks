// this file is @generated
import { extraProperties } from "../json.js";

export interface RunnerFlavorDtoLVariant {
  kind: "l";
}

/** Converts `RunnerFlavorDtoLVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorDtoLVariantSerializer = {
  parse(json: any): RunnerFlavorDtoLVariant {
    return {
      ...extraProperties(json, ["kind"]),
      kind: json["kind"] ?? "l",
    };
  },

  serialize(value: RunnerFlavorDtoLVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "l",
    };
  },
};
