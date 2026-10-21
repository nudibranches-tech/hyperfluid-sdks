// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface RunnerFlavorDtoC8Variant {
  kind: "c8";
}

/** Converts `RunnerFlavorDtoC8Variant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorDtoC8VariantSerializer = {
  parse(json: any, path = "$"): RunnerFlavorDtoC8Variant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind"]),
      kind:
        json["kind"] != null ? (decodeString(json["kind"], path, "kind") as "c8") : "c8",
    };
  },

  serialize(value: RunnerFlavorDtoC8Variant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "c8",
    };
  },
};
