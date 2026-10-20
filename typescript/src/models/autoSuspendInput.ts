// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject } from "../decode.js";
/** Idle auto-suspend policy. */
export interface AutoSuspendInput {
  enabled?: boolean | undefined;
  idleMinutes?: number | undefined;
}

/** Converts `AutoSuspendInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const AutoSuspendInputSerializer = {
  parse(json: any, path = "$"): AutoSuspendInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["enabled", "idle_minutes"]),
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : undefined,
      idleMinutes:
        json["idle_minutes"] != null
          ? decodeInteger(json["idle_minutes"], path, "idle_minutes")
          : undefined,
    };
  },

  serialize(value: AutoSuspendInput): any {
    return {
      ...extraProperties(value, ["enabled", "idleMinutes"]),
      enabled: value.enabled,
      idle_minutes: value.idleMinutes,
    };
  },
};
