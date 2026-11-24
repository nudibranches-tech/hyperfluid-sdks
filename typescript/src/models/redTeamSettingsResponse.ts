// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeList, decodeObject, decodeString } from "../decode.js";
/** What decides the model of an environment's audits. */
export interface RedTeamSettingsResponse {
  /**
   * The model this environment's audits use when a run names none.
   * Absent: the platform default applies.
   */
  defaultModel?: string | null | undefined;
  /**
   * The models the organization's `red_team_allowed_models` rule lets an
   * audit reach outside the cluster. Any other model is only reached
   * while it is served in the cluster.
   */
  externalModels: string[];
  /**
   * The platform's default model. Absent: the platform sets none, so an
   * audit needs a model from the environment or from the run itself.
   */
  platformDefaultModel?: string | null | undefined;
  /** When the environment's model was last set or cleared. */
  updatedAt?: Date | null | undefined;
}

/** Converts `RedTeamSettingsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamSettingsResponseSerializer = {
  parse(json: any, path = "$"): RedTeamSettingsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "default_model",
        "external_models",
        "platform_default_model",
        "updated_at",
      ]),
      defaultModel:
        json["default_model"] != null
          ? decodeString(json["default_model"], path, "default_model")
          : json["default_model"],
      externalModels: decodeList(
        json["external_models"],
        path,
        "external_models",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      platformDefaultModel:
        json["platform_default_model"] != null
          ? decodeString(json["platform_default_model"], path, "platform_default_model")
          : json["platform_default_model"],
      updatedAt:
        json["updated_at"] != null
          ? decodeDateTime(json["updated_at"], path, "updated_at")
          : json["updated_at"],
    };
  },

  serialize(value: RedTeamSettingsResponse): any {
    return {
      ...extraProperties(value, [
        "defaultModel",
        "externalModels",
        "platformDefaultModel",
        "updatedAt",
      ]),
      default_model: value.defaultModel,
      external_models: value.externalModels,
      platform_default_model: value.platformDefaultModel,
      updated_at: value.updatedAt,
    };
  },
};
