// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VolumeBackupInput,
  VolumeBackupInputSerializer,
} from "./volumeBackupInput.js";
/**
 * Partial update of a workstation's inference settings. Every field is
 * optional; only present fields are applied to the CR `spec.inference`.
 */
export interface UpdateDevWorkstationRequest {
  /**
   * Provider-qualified opencode model id to default to. When present (even
   * empty), replaces the workstation's default model; an empty string clears
   * it so the entrypoint's curated default applies again.
   */
  inferenceModel?: string | null | undefined;
  /**
   * Inference provider: `sapience` (in-cluster LLMaaS), `openrouter`
   * (external), or `claude` (Claude Code as the workstation agent). When
   * present, replaces the workstation's provider.
   */
  inferenceProvider?: string | null | undefined;
  /**
   * Id of a Passe Partout secret of type `plaintext` holding the OpenRouter
   * API key. When present, replaces the workstation's key secret reference.
   */
  openrouterKeySecretId?: string | null | undefined;
  volumeBackup?: VolumeBackupInput | null | undefined;
}

/** Converts `UpdateDevWorkstationRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateDevWorkstationRequestSerializer = {
  parse(json: any, path = "$"): UpdateDevWorkstationRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "inference_model",
        "inference_provider",
        "openrouter_key_secret_id",
        "volume_backup",
      ]),
      inferenceModel:
        json["inference_model"] != null
          ? decodeString(json["inference_model"], path, "inference_model")
          : json["inference_model"],
      inferenceProvider:
        json["inference_provider"] != null
          ? decodeString(json["inference_provider"], path, "inference_provider")
          : json["inference_provider"],
      openrouterKeySecretId:
        json["openrouter_key_secret_id"] != null
          ? decodeString(
              json["openrouter_key_secret_id"],
              path,
              "openrouter_key_secret_id"
            )
          : json["openrouter_key_secret_id"],
      volumeBackup:
        json["volume_backup"] != null
          ? VolumeBackupInputSerializer.parse(
              json["volume_backup"],
              decodePath(path, "volume_backup")
            )
          : json["volume_backup"],
    };
  },

  serialize(value: UpdateDevWorkstationRequest): any {
    return {
      ...extraProperties(value, [
        "inferenceModel",
        "inferenceProvider",
        "openrouterKeySecretId",
        "volumeBackup",
      ]),
      inference_model: value.inferenceModel,
      inference_provider: value.inferenceProvider,
      openrouter_key_secret_id: value.openrouterKeySecretId,
      volume_backup:
        value.volumeBackup != null
          ? VolumeBackupInputSerializer.serialize(value.volumeBackup)
          : value.volumeBackup,
    };
  },
};
