// this file is @generated
import { extraProperties } from "../json.js";
/** Inference selection for an agent. */
export interface AiAgentInferenceDto {
  /**
   * Id of a Passe Partout secret of type `plaintext` holding the OpenRouter
   * API key. Required when `provider` is `openrouter`.
   */
  apiKeySecretId?: string | null | undefined;
  /** TEST-ONLY (#3021): OpenAI-compatible base URL for the `custom` provider. */
  endpointUrl?: string | null | undefined;
  /**
   * Model selection. For `sapience`: `sapience:shared/<name>` or
   * `sapience:org/<name>`. For `openrouter`: the bare model id
   * (e.g. `deepseek/deepseek-chat`).
   */
  model?: string | null | undefined;
  /** `sapience` (in-cluster LLMaaS, default) or `openrouter` (external). */
  provider: string;
}

/** Converts `AiAgentInferenceDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentInferenceDtoSerializer = {
  parse(json: any): AiAgentInferenceDto {
    return {
      ...extraProperties(json, [
        "api_key_secret_id",
        "endpoint_url",
        "model",
        "provider",
      ]),
      apiKeySecretId: json["api_key_secret_id"],
      endpointUrl: json["endpoint_url"],
      model: json["model"],
      provider: json["provider"],
    };
  },

  serialize(value: AiAgentInferenceDto): any {
    return {
      ...extraProperties(value, ["apiKeySecretId", "endpointUrl", "model", "provider"]),
      api_key_secret_id: value.apiKeySecretId,
      endpoint_url: value.endpointUrl,
      model: value.model,
      provider: value.provider,
    };
  },
};
