// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface UpdateRedTeamSettingsRequest {
  /**
   * The model this environment's audits use when a run names none. Absent
   * or empty: back to the platform default.
   */
  defaultModel?: string | null | undefined;
}

/** Converts `UpdateRedTeamSettingsRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateRedTeamSettingsRequestSerializer = {
  parse(json: any, path = "$"): UpdateRedTeamSettingsRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["default_model"]),
      defaultModel:
        json["default_model"] != null
          ? decodeString(json["default_model"], path, "default_model")
          : json["default_model"],
    };
  },

  serialize(value: UpdateRedTeamSettingsRequest): any {
    return {
      ...extraProperties(value, ["defaultModel"]),
      default_model: value.defaultModel,
    };
  },
};
