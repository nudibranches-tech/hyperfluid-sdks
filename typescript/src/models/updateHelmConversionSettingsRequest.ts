// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type HelmConversionInferenceKeyKind,
  HelmConversionInferenceKeyKindSerializer,
} from "./helmConversionInferenceKeyKind.js";
/**
 * `PUT /settings`. A key and its kind go together: both or neither. A
 * Hyperfluid model (`hyperfluidModel`) is the one kind that names no secret,
 * and needs a `model`.
 */
export interface UpdateHelmConversionSettingsRequest {
  inferenceKeyKind?: HelmConversionInferenceKeyKind | null | undefined;
  /**
   * An organization-scoped plaintext secret holding the environment's key
   * for the engine's provider. Absent for a Hyperfluid model.
   */
  inferenceKeySecretId?: string | null | undefined;
  /**
   * The model runs use; absent: the platform default for an OpenRouter
   * key. For a Hyperfluid model, the gateway model's reference
   * (`sapience:shared/<name>` or `sapience:flavor/<name>`), required.
   */
  model?: string | null | undefined;
}

/** Converts `UpdateHelmConversionSettingsRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateHelmConversionSettingsRequestSerializer = {
  parse(json: any, path = "$"): UpdateHelmConversionSettingsRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "inference_key_kind",
        "inference_key_secret_id",
        "model",
      ]),
      inferenceKeyKind:
        json["inference_key_kind"] != null
          ? HelmConversionInferenceKeyKindSerializer.parse(
              json["inference_key_kind"],
              decodePath(path, "inference_key_kind")
            )
          : json["inference_key_kind"],
      inferenceKeySecretId:
        json["inference_key_secret_id"] != null
          ? decodeString(json["inference_key_secret_id"], path, "inference_key_secret_id")
          : json["inference_key_secret_id"],
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
    };
  },

  serialize(value: UpdateHelmConversionSettingsRequest): any {
    return {
      ...extraProperties(value, ["inferenceKeyKind", "inferenceKeySecretId", "model"]),
      inference_key_kind:
        value.inferenceKeyKind != null
          ? HelmConversionInferenceKeyKindSerializer.serialize(value.inferenceKeyKind)
          : value.inferenceKeyKind,
      inference_key_secret_id: value.inferenceKeySecretId,
      model: value.model,
    };
  },
};
