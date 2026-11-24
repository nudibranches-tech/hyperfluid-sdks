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
import {
  type RedTeamScheduleRefusal,
  RedTeamScheduleRefusalSerializer,
} from "./redTeamScheduleRefusal.js";

export interface RedTeamScheduleResponse {
  budget?: number | null | undefined;
  createdAt: Date;
  cron: string;
  enabled: boolean;
  harborId: string;
  id: string;
  lastFiredAt?: Date | null | undefined;
  lastRefusal?: (RedTeamScheduleRefusal | (string & {})) | null | undefined;
  lastRunId?: string | null | undefined;
  /** The model each run requests; absent: the platform default. */
  model?: string | null | undefined;
  nextRunAt?: Date | null | undefined;
  organizationId: string;
  /** The member the schedule's runs are attributed to. */
  ownedBy: string;
  profile: RedTeamProfile | (string & {});
  repositoryId: string;
  scopePaths: string[];
  updatedAt: Date;
}

/** Converts `RedTeamScheduleResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamScheduleResponseSerializer = {
  parse(json: any, path = "$"): RedTeamScheduleResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "budget",
        "created_at",
        "cron",
        "enabled",
        "harbor_id",
        "id",
        "last_fired_at",
        "last_refusal",
        "last_run_id",
        "model",
        "next_run_at",
        "organization_id",
        "owned_by",
        "profile",
        "repository_id",
        "scope_paths",
        "updated_at",
      ]),
      budget:
        json["budget"] != null
          ? decodeInteger(json["budget"], path, "budget")
          : json["budget"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      cron: decodeString(json["cron"], path, "cron"),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      lastFiredAt:
        json["last_fired_at"] != null
          ? decodeDateTime(json["last_fired_at"], path, "last_fired_at")
          : json["last_fired_at"],
      lastRefusal:
        json["last_refusal"] != null
          ? RedTeamScheduleRefusalSerializer.parse(
              json["last_refusal"],
              decodePath(path, "last_refusal")
            )
          : json["last_refusal"],
      lastRunId:
        json["last_run_id"] != null
          ? decodeString(json["last_run_id"], path, "last_run_id")
          : json["last_run_id"],
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      nextRunAt:
        json["next_run_at"] != null
          ? decodeDateTime(json["next_run_at"], path, "next_run_at")
          : json["next_run_at"],
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      ownedBy: decodeString(json["owned_by"], path, "owned_by"),
      profile: RedTeamProfileSerializer.parse(
        json["profile"],
        decodePath(path, "profile")
      ),
      repositoryId: decodeString(json["repository_id"], path, "repository_id"),
      scopePaths: decodeList(
        json["scope_paths"],
        path,
        "scope_paths",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: RedTeamScheduleResponse): any {
    return {
      ...extraProperties(value, [
        "budget",
        "createdAt",
        "cron",
        "enabled",
        "harborId",
        "id",
        "lastFiredAt",
        "lastRefusal",
        "lastRunId",
        "model",
        "nextRunAt",
        "organizationId",
        "ownedBy",
        "profile",
        "repositoryId",
        "scopePaths",
        "updatedAt",
      ]),
      budget: value.budget,
      created_at: value.createdAt,
      cron: value.cron,
      enabled: value.enabled,
      harbor_id: value.harborId,
      id: value.id,
      last_fired_at: value.lastFiredAt,
      last_refusal:
        value.lastRefusal != null
          ? RedTeamScheduleRefusalSerializer.serialize(value.lastRefusal)
          : value.lastRefusal,
      last_run_id: value.lastRunId,
      model: value.model,
      next_run_at: value.nextRunAt,
      organization_id: value.organizationId,
      owned_by: value.ownedBy,
      profile: RedTeamProfileSerializer.serialize(value.profile),
      repository_id: value.repositoryId,
      scope_paths: value.scopePaths,
      updated_at: value.updatedAt,
    };
  },
};
