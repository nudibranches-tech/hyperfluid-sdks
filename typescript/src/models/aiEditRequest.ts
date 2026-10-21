// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface AiEditRequest {
  /**
   * Optional surrounding code (rest of the file / function) for context. Sent
   * for reference only — the model must not echo it back.
   */
  context?: string | null | undefined;
  /** Natural-language instruction, e.g. "add error handling", "make it async". */
  instruction: string;
  /** Language id for the prompt (e.g. "typescript", "rust"). Best-effort hint. */
  language?: string | null | undefined;
  /**
   * Override the model id for this edit (paired with `provider`). Falls back to
   * the workstation's configured model when unset.
   */
  model?: string | null | undefined;
  /**
   * Override the inference PROVIDER for THIS edit ("sapience" | "openrouter"),
   * so the IDE can pick the inline-edit model independently of the agent (the
   * per-VM inline selector). Falls back to the workstation's configured
   * provider when unset. The key is still resolved server-side from the
   * workstation's own secrets, so the override can't exfiltrate anything.
   */
  provider?: string | null | undefined;
  /** The code the user selected to rewrite. */
  selection: string;
}

/** Converts `AiEditRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiEditRequestSerializer = {
  parse(json: any, path = "$"): AiEditRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "context",
        "instruction",
        "language",
        "model",
        "provider",
        "selection",
      ]),
      context:
        json["context"] != null
          ? decodeString(json["context"], path, "context")
          : json["context"],
      instruction: decodeString(json["instruction"], path, "instruction"),
      language:
        json["language"] != null
          ? decodeString(json["language"], path, "language")
          : json["language"],
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      provider:
        json["provider"] != null
          ? decodeString(json["provider"], path, "provider")
          : json["provider"],
      selection: decodeString(json["selection"], path, "selection"),
    };
  },

  serialize(value: AiEditRequest): any {
    return {
      ...extraProperties(value, [
        "context",
        "instruction",
        "language",
        "model",
        "provider",
        "selection",
      ]),
      context: value.context,
      instruction: value.instruction,
      language: value.language,
      model: value.model,
      provider: value.provider,
      selection: value.selection,
    };
  },
};
