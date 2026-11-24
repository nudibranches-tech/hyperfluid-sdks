// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type RedTeamProfile, RedTeamProfileSerializer } from "./redTeamProfile.js";
/** `PUT …/schedules/{schedule_id}`: the whole definition, replaced. */
export interface UpdateRedTeamScheduleRequest {
  budget?: number | null | undefined;
  cron: string;
  /**
   * Enabling clears the last refusal and needs the
   * `red_team_scheduled_runs` rule.
   */
  enabled: boolean;
  /**
   * The schedule's `updated_at` as the caller read it. When given, the
   * replace is refused with 409 if the schedule changed since (a fire
   * disabled it or recorded a refusal, another manager edited it), so a
   * replace built from an earlier read never silently undoes it. Absent:
   * replace whatever is stored.
   */
  expectedUpdatedAt?: Date | null | undefined;
  /** Absent: the platform default (a replace, so absent clears a model). */
  model?: string | null | undefined;
  profile: RedTeamProfile;
  scopePaths?: string[] | null | undefined;
  /**
   * Makes the caller the owner: how a manager takes over a schedule whose
   * owner lost the permission.
   */
  takeOwnership?: boolean | undefined;
}

/** Converts `UpdateRedTeamScheduleRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateRedTeamScheduleRequestSerializer = {
  parse(json: any, path = "$"): UpdateRedTeamScheduleRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "budget",
        "cron",
        "enabled",
        "expected_updated_at",
        "model",
        "profile",
        "scope_paths",
        "take_ownership",
      ]),
      budget:
        json["budget"] != null
          ? decodeInteger(json["budget"], path, "budget")
          : json["budget"],
      cron: decodeString(json["cron"], path, "cron"),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      expectedUpdatedAt:
        json["expected_updated_at"] != null
          ? decodeDateTime(json["expected_updated_at"], path, "expected_updated_at")
          : json["expected_updated_at"],
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      profile: RedTeamProfileSerializer.parse(
        json["profile"],
        decodePath(path, "profile")
      ),
      scopePaths:
        json["scope_paths"] != null
          ? decodeList(
              json["scope_paths"],
              path,
              "scope_paths",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["scope_paths"],
      takeOwnership:
        json["take_ownership"] != null
          ? decodeBoolean(json["take_ownership"], path, "take_ownership")
          : undefined,
    };
  },

  serialize(value: UpdateRedTeamScheduleRequest): any {
    return {
      ...extraProperties(value, [
        "budget",
        "cron",
        "enabled",
        "expectedUpdatedAt",
        "model",
        "profile",
        "scopePaths",
        "takeOwnership",
      ]),
      budget: value.budget,
      cron: value.cron,
      enabled: value.enabled,
      expected_updated_at: value.expectedUpdatedAt,
      model: value.model,
      profile: RedTeamProfileSerializer.serialize(value.profile),
      scope_paths: value.scopePaths,
      take_ownership: value.takeOwnership,
    };
  },
};
