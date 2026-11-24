// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Audit payload for a change of an environment's Red Team settings. */
export interface RedTeamSettingsChangedLog {
  /**
   * The environment's audit model after the change; absent: the platform
   * default applies again.
   */
  defaultModel?: string | null | undefined;
  harborId: string;
}

/** Converts `RedTeamSettingsChangedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamSettingsChangedLogSerializer = {
  parse(json: any, path = "$"): RedTeamSettingsChangedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["default_model", "harbor_id"]),
      defaultModel:
        json["default_model"] != null
          ? decodeString(json["default_model"], path, "default_model")
          : json["default_model"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
    };
  },

  serialize(value: RedTeamSettingsChangedLog): any {
    return {
      ...extraProperties(value, ["defaultModel", "harborId"]),
      default_model: value.defaultModel,
      harbor_id: value.harborId,
    };
  },
};
