// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface RunnerFlavorDtoXlVariant {
  kind: "xl";
}

/** Converts `RunnerFlavorDtoXlVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorDtoXlVariantSerializer = {
  parse(json: any, path = "$"): RunnerFlavorDtoXlVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind"]),
      kind:
        json["kind"] != null ? (decodeString(json["kind"], path, "kind") as "xl") : "xl",
    };
  },

  serialize(value: RunnerFlavorDtoXlVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "xl",
    };
  },
};
