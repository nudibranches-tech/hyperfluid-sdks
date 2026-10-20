// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * A natural-language question about the org's ontology. The assistant is
 * grounded ONLY on the semantic definitions (object types, properties, links,
 * actions) — pure console-DB metadata, no Trino — so it can answer "how do
 * Patient and Encounter relate?" or "what can I do to an Encounter?" and point
 * the user at the right object type / action to open next. It resolves no
 * instances itself; navigating to real rows stays the (JWT-governed) instance
 * layer's job.
 */
export interface AssistantRequest {
  /**
   * Model override, same contract as [`GenerateOntologyRequest::model`];
   * `None` uses the deployment's configured copilot model.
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
