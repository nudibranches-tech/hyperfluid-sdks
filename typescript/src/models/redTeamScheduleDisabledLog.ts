// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for a Red Team schedule the console disabled. The actor is
 * the schedule's owner, the principal who lost the permission.
 */
export interface RedTeamScheduleDisabledLog {
  harborId: string;
  /** The closed reason recorded on the schedule (`owner_lost_permission`). */
  reason: string;
  repositoryId: string;
  scheduleId: string;
}

/** Converts `RedTeamScheduleDisabledLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamScheduleDisabledLogSerializer = {
  parse(json: any, path = "$"): RedTeamScheduleDisabledLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["harbor_id", "reason", "repository_id", "schedule_id"]),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      reason: decodeString(json["reason"], path, "reason"),
      repositoryId: decodeString(json["repository_id"], path, "repository_id"),
      scheduleId: decodeString(json["schedule_id"], path, "schedule_id"),
    };
  },

  serialize(value: RedTeamScheduleDisabledLog): any {
    return {
      ...extraProperties(value, ["harborId", "reason", "repositoryId", "scheduleId"]),
      harbor_id: value.harborId,
      reason: value.reason,
      repository_id: value.repositoryId,
      schedule_id: value.scheduleId,
    };
  },
};
