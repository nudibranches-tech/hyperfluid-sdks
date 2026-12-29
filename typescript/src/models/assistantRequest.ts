// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A natural-language question about the org's ontology. */
export interface AssistantRequest {
  /**
   * Model override, same contract as `model`;
   * absent uses the deployment's configured copilot model.
   */
  model?: string | null | undefined;
  question: string;
}

/** Converts `AssistantRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AssistantRequestSerializer = {
  parse(json: any, path = "$"): AssistantRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["model", "question"]),
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      question: decodeString(json["question"], path, "question"),
    };
  },

  serialize(value: AssistantRequest): any {
    return {
      ...extraProperties(value, ["model", "question"]),
      model: value.model,
      question: value.question,
    };
  },
};
