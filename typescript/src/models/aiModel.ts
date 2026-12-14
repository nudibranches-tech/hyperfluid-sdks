// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type InferenceProvider,
  InferenceProviderSerializer,
} from "./inferenceProvider.js";
/**
 * The provider, the model and the key a catalog calls. The key is never here: `secret_id` is the
 * id of a console secret, read server-side at call time and never returned by any route.
 */
export interface AiModel {
  /**
   * `sapience:flavor|shared|org/<name>` for Sapience, the provider's own id otherwise
   * (`anthropic/claude-sonnet-4.5` on OpenRouter, `claude-sonnet-4-5` on Anthropic).
   */
  model: string;
  provider: InferenceProvider;
  /**
   * The org-scoped `plaintext` secret holding the key: required for `openrouter` and `claude`,
   * absent for `sapience`, which needs no key.
   */
  secretId?: string | null | undefined;
}

/** Converts `AiModel` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiModelSerializer = {
  parse(json: any, path = "$"): AiModel {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["model", "provider", "secret_id"]),
      model: decodeString(json["model"], path, "model"),
      provider: InferenceProviderSerializer.parse(
        json["provider"],
        decodePath(path, "provider")
      ),
      secretId:
        json["secret_id"] != null
          ? decodeString(json["secret_id"], path, "secret_id")
          : json["secret_id"],
    };
  },

  serialize(value: AiModel): any {
    return {
      ...extraProperties(value, ["model", "provider", "secretId"]),
      model: value.model,
      provider: InferenceProviderSerializer.serialize(value.provider),
      secret_id: value.secretId,
    };
  },
};
