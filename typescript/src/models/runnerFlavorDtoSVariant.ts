// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface RunnerFlavorDtoSVariant {
  kind: "s";
}

/** Converts `RunnerFlavorDtoSVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorDtoSVariantSerializer = {
  parse(json: any, path = "$"): RunnerFlavorDtoSVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind"]),
      kind:
        json["kind"] != null ? (decodeString(json["kind"], path, "kind") as "s") : "s",
    };
  },

  serialize(value: RunnerFlavorDtoSVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "s",
    };
  },
};
