// this file is @generated
import { extraProperties } from "../json.js";
/**
 * The assistant's grounded answer plus machine-usable pointers the UI turns
 * into one-click chips: `suggested_object_types`/`suggested_actions` are
 * `api_name`s that MUST exist in the model (the server drops any the LLM
 * invents before returning — same defence-in-depth posture as
 * `sanitize_proposal`).
 */
export interface AssistantAnswer {
  answer: string;
  suggestedActions?: string[] | undefined;
  suggestedObjectTypes?: string[] | undefined;
}

/** Converts `AssistantAnswer` values from (`parse`) and to (`serialize`) their JSON form. */
export const AssistantAnswerSerializer = {
  parse(json: any): AssistantAnswer {
    return {
      ...extraProperties(json, ["answer", "suggested_actions", "suggested_object_types"]),
      answer: json["answer"],
      suggestedActions: json["suggested_actions"],
      suggestedObjectTypes: json["suggested_object_types"],
    };
  },

  serialize(value: AssistantAnswer): any {
    return {
      ...extraProperties(value, ["answer", "suggestedActions", "suggestedObjectTypes"]),
      answer: value.answer,
      suggested_actions: value.suggestedActions,
      suggested_object_types: value.suggestedObjectTypes,
    };
  },
};
