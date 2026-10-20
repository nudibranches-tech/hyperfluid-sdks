// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface RunnerFlavorDtoC2Variant {
  kind: "c2";
}

/** Converts `RunnerFlavorDtoC2Variant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorDtoC2VariantSerializer = {
  parse(json: any, path = "$"): RunnerFlavorDtoC2Variant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind"]),
      kind:
        json["kind"] != null ? (decodeString(json["kind"], path, "kind") as "c2") : "c2",
    };
  },

  serialize(value: RunnerFlavorDtoC2Variant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "c2",
    };
  },
};
