// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ProgressStep, ProgressStepSerializer } from "./progressStep.js";
/** The steps still to come, in order: the ones not begun yet are replaced by these. */
export interface ProgressEventStepsVariant {
  steps: (ProgressStep | (string & {}))[];
  type: "steps";
}

/** Converts `ProgressEventStepsVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProgressEventStepsVariantSerializer = {
  parse(json: any, path = "$"): ProgressEventStepsVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["steps", "type"]),
      steps: decodeList(json["steps"], path, "steps", (item: any, p: string, i: number) =>
        ProgressStepSerializer.parse(item, decodePath(p, i))
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "steps")
          : "steps",
    };
  },

  serialize(value: ProgressEventStepsVariant): any {
    return {
      ...extraProperties(value, ["steps", "type"]),
      steps: value.steps.map((item: any) => ProgressStepSerializer.serialize(item)),
      type: value.type ?? "steps",
    };
  },
};
