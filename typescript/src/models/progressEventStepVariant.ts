// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ProgressStep, ProgressStepSerializer } from "./progressStep.js";
/** A step begins: the steps before it are done. */
export interface ProgressEventStepVariant {
  step: ProgressStep | (string & {});
  type: "step";
}

/** Converts `ProgressEventStepVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProgressEventStepVariantSerializer = {
  parse(json: any, path = "$"): ProgressEventStepVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["step", "type"]),
      step: ProgressStepSerializer.parse(json["step"], decodePath(path, "step")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "step")
          : "step",
    };
  },

  serialize(value: ProgressEventStepVariant): any {
    return {
      ...extraProperties(value, ["step", "type"]),
      step: ProgressStepSerializer.serialize(value.step),
      type: value.type ?? "step",
    };
  },
};
