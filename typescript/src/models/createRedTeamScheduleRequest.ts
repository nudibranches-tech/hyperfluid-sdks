// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type RedTeamProfile, RedTeamProfileSerializer } from "./redTeamProfile.js";
/**
 * `POST …/schedules`. The caller becomes the schedule's owner: its runs are
 * attributed to them, and it stops when they lose `red_team:manage`.
 */
export interface CreateRedTeamScheduleRequest {
  /**
   * Agent invocations per run. Absent: the profile's default, resolved
   * when each run is reconciled.
   */
  budget?: number | null | undefined;
  /**
   * Five fields (minute hour day-of-month month day-of-week, Sunday 0) or
   * `@hourly`, `@daily`, `@weekly`, `@monthly`; at most once an hour. UTC.
   */
  cron: string;
  /**
   * The model each run requests, one the `red_team_allowed_models` rule
   * lists (checked now and at every fire). Absent: the platform default,
   * resolved when each run is reconciled.
   */
  model?: string | null | undefined;
  profile: RedTeamProfile;
  repositoryId: string;
  scopePaths?: string[] | null | undefined;
}

/** Converts `CreateRedTeamScheduleRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateRedTeamScheduleRequestSerializer = {
  parse(json: any, path = "$"): CreateRedTeamScheduleRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "budget",
        "cron",
        "model",
        "profile",
        "repository_id",
        "scope_paths",
      ]),
      budget:
        json["budget"] != null
          ? decodeInteger(json["budget"], path, "budget")
          : json["budget"],
      cron: decodeString(json["cron"], path, "cron"),
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      profile: RedTeamProfileSerializer.parse(
        json["profile"],
        decodePath(path, "profile")
      ),
      repositoryId: decodeString(json["repository_id"], path, "repository_id"),
      scopePaths:
        json["scope_paths"] != null
          ? decodeList(
              json["scope_paths"],
              path,
              "scope_paths",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["scope_paths"],
    };
  },

  serialize(value: CreateRedTeamScheduleRequest): any {
    return {
      ...extraProperties(value, [
        "budget",
        "cron",
        "model",
        "profile",
        "repositoryId",
        "scopePaths",
      ]),
      budget: value.budget,
      cron: value.cron,
      model: value.model,
      profile: RedTeamProfileSerializer.serialize(value.profile),
      repository_id: value.repositoryId,
      scope_paths: value.scopePaths,
    };
  },
};
