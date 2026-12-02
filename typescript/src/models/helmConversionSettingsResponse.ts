// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type HelmConversionInferenceKeyKind,
  HelmConversionInferenceKeyKindSerializer,
} from "./helmConversionInferenceKeyKind.js";

export interface HelmConversionSettingsResponse {
  inferenceKeyKind?: (HelmConversionInferenceKeyKind | (string & {})) | null | undefined;
  inferenceKeySecretId?: string | null | undefined;
  model?: string | null | undefined;
  /** The platform default model; absent: the platform sets none. */
  platformDefaultModel?: string | null | undefined;
  updatedAt?: Date | null | undefined;
  updatedBy?: string | null | undefined;
}

/** Converts `HelmConversionSettingsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionSettingsResponseSerializer = {
  parse(json: any, path = "$"): HelmConversionSettingsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "inference_key_kind",
        "inference_key_secret_id",
        "model",
        "platform_default_model",
        "updated_at",
        "updated_by",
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
      platformDefaultModel:
        json["platform_default_model"] != null
          ? decodeString(json["platform_default_model"], path, "platform_default_model")
          : json["platform_default_model"],
      updatedAt:
        json["updated_at"] != null
          ? decodeDateTime(json["updated_at"], path, "updated_at")
          : json["updated_at"],
      updatedBy:
        json["updated_by"] != null
          ? decodeString(json["updated_by"], path, "updated_by")
          : json["updated_by"],
    };
  },

  serialize(value: HelmConversionSettingsResponse): any {
    return {
      ...extraProperties(value, [
        "inferenceKeyKind",
        "inferenceKeySecretId",
        "model",
        "platformDefaultModel",
        "updatedAt",
        "updatedBy",
      ]),
      inference_key_kind:
        value.inferenceKeyKind != null
          ? HelmConversionInferenceKeyKindSerializer.serialize(value.inferenceKeyKind)
          : value.inferenceKeyKind,
      inference_key_secret_id: value.inferenceKeySecretId,
      model: value.model,
      platform_default_model: value.platformDefaultModel,
      updated_at: value.updatedAt,
      updated_by: value.updatedBy,
    };
  },
};
