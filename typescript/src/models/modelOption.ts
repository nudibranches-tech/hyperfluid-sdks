// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * A model the user can run a turn on. `id` is the "providerID/modelID" string
 * the message POST forwards to opencode. The list is opencode's OWN view
 * (`GET /config/providers`) filtered to the workstation's configured inference
 * provider, so every entry is by construction a model opencode can resolve —
 * the entrypoint registers the provider's full catalogue in opencode's config
 * (`dev-workstations/image/entrypoint.sh`, `configure_opencode_provider`).
 */
export interface ModelOption {
  /** The model accepts image input (attachments are handed to it). */
  attachment?: boolean | undefined;
  /** Context window length, when the provider reports it. */
  context?: number | null | undefined;
  /** "providerID/modelID", e.g. "openrouter/<provider>/<model>". */
  id: string;
  /**
   * True for the model opencode falls back to when a turn sends no explicit
   * `model`: opencode's configured `model` (which the entrypoint sets from the
   * workstation's `inference.model`, else its curated default). Read live from
   * this workstation's opencode, so it is always this workstation's default.
   * The picker uses it to name + pre-select the default instead of a generic
   * "Auto" entry.
   */
  isDefault?: boolean | undefined;
  /** Human label, e.g. "Anthropic: Claude 3.5 Sonnet". */
  label: string;
  /**
   * opencode provider id: "sapience" (in-cluster / local) or "openrouter"
   * (remote). The picker groups on it.
   */
  provider: string;
  /**
   * Provider display name as opencode reports it ("OpenRouter",
   * "Sapience (in-cluster)"), for the picker's group heading.
   */
  providerName?: string | undefined;
  /** The model emits a reasoning trace. */
  reasoning?: boolean | undefined;
  /** The model can call tools — an agentic turn needs this. */
  toolCall?: boolean | undefined;
}

/** Converts `ModelOption` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelOptionSerializer = {
  parse(json: any, path = "$"): ModelOption {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "attachment",
        "context",
        "id",
        "is_default",
        "label",
        "provider",
        "provider_name",
        "reasoning",
        "tool_call",
      ]),
      attachment:
        json["attachment"] != null
          ? decodeBoolean(json["attachment"], path, "attachment")
          : undefined,
      context:
        json["context"] != null
          ? decodeInteger(json["context"], path, "context")
          : json["context"],
      id: decodeString(json["id"], path, "id"),
      isDefault:
        json["is_default"] != null
          ? decodeBoolean(json["is_default"], path, "is_default")
          : undefined,
      label: decodeString(json["label"], path, "label"),
      provider: decodeString(json["provider"], path, "provider"),
      providerName:
        json["provider_name"] != null
          ? decodeString(json["provider_name"], path, "provider_name")
          : undefined,
      reasoning:
        json["reasoning"] != null
          ? decodeBoolean(json["reasoning"], path, "reasoning")
          : undefined,
      toolCall:
        json["tool_call"] != null
          ? decodeBoolean(json["tool_call"], path, "tool_call")
          : undefined,
    };
  },

  serialize(value: ModelOption): any {
    return {
      ...extraProperties(value, [
        "attachment",
        "context",
        "id",
        "isDefault",
        "label",
        "provider",
        "providerName",
        "reasoning",
        "toolCall",
      ]),
      attachment: value.attachment,
      context: value.context,
      id: value.id,
      is_default: value.isDefault,
      label: value.label,
      provider: value.provider,
      provider_name: value.providerName,
      reasoning: value.reasoning,
      tool_call: value.toolCall,
    };
  },
};
