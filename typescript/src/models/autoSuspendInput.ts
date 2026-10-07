// this file is @generated
import { extraProperties } from "../json.js";
/** Idle auto-suspend policy. */
export interface AutoSuspendInput {
  enabled?: boolean | undefined;
  idleMinutes?: number | undefined;
}

/** Converts `AutoSuspendInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const AutoSuspendInputSerializer = {
  parse(json: any): AutoSuspendInput {
    return {
      ...extraProperties(json, ["enabled", "idle_minutes"]),
      enabled: json["enabled"],
      idleMinutes: json["idle_minutes"],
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
