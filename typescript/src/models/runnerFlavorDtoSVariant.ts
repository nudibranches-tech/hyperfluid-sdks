// this file is @generated
import { extraProperties } from "../json.js";

export interface RunnerFlavorDtoSVariant {
  kind: "s";
}

/** Converts `RunnerFlavorDtoSVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorDtoSVariantSerializer = {
  parse(json: any): RunnerFlavorDtoSVariant {
    return {
      ...extraProperties(json, ["kind"]),
      kind: json["kind"] ?? "s",
    };
  },

  serialize(value: RunnerFlavorDtoSVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "s",
    };
  },
};
