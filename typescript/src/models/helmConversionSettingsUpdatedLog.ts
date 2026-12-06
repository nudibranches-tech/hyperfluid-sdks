// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface HelmConversionSettingsUpdatedLog {
  harborId: string;
  /** `openRouterKey` or `hyperfluidModel` (`anthropicApiKey` and `claudeOauthToken` in entries written before they were retired). */
  inferenceKeyKind?: string | null | undefined;
  inferenceKeySecretId?: string | null | undefined;
  model?: string | null | undefined;
}

/** Converts `HelmConversionSettingsUpdatedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionSettingsUpdatedLogSerializer = {
  parse(json: any, path = "$"): HelmConversionSettingsUpdatedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "harbor_id",
        "inference_key_kind",
        "inference_key_secret_id",
        "model",
      ]),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      inferenceKeyKind:
        json["inference_key_kind"] != null
          ? decodeString(json["inference_key_kind"], path, "inference_key_kind")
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

  serialize(value: HelmConversionSettingsUpdatedLog): any {
    return {
      ...extraProperties(value, [
        "harborId",
        "inferenceKeyKind",
        "inferenceKeySecretId",
        "model",
      ]),
      harbor_id: value.harborId,
      inference_key_kind: value.inferenceKeyKind,
      inference_key_secret_id: value.inferenceKeySecretId,
      model: value.model,
    };
  },
};
