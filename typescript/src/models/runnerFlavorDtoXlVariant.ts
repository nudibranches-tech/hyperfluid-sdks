// this file is @generated
import { extraProperties } from "../json.js";

export interface RunnerFlavorDtoXlVariant {
  kind: "xl";
}

/** Converts `RunnerFlavorDtoXlVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorDtoXlVariantSerializer = {
  parse(json: any): RunnerFlavorDtoXlVariant {
    return {
      ...extraProperties(json, ["kind"]),
      kind: json["kind"] ?? "xl",
    };
  },

  serialize(value: RunnerFlavorDtoXlVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "xl",
    };
  },
};
