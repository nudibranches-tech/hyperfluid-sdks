// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type CronConcurrencyPolicy,
  CronConcurrencyPolicySerializer,
} from "./cronConcurrencyPolicy.js";
/**
 * The schedule of a CronJob app, as declared, with what the CronJob reports.
 * An absent tunable means the platform default applies.
 */
export interface CronJobResponse {
  activeDeadlineSeconds?: number | null | undefined;
  /** Runs going right now. Absent until the operator has read the CronJob. */
  activeJobs?: number | null | undefined;
  backoffLimit?: number | null | undefined;
  concurrencyPolicy?: (CronConcurrencyPolicy | (string & {})) | null | undefined;
  /** RFC 3339 time the CronJob last started a run. Absent before the first run. */
  lastScheduleTime?: string | null | undefined;
  /** RFC 3339 time a run last completed successfully. Absent until one has. */
  lastSuccessfulTime?: string | null | undefined;
  schedule: string;
  suspend?: boolean | null | undefined;
  timeZone?: string | null | undefined;
}

/** Converts `CronJobResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CronJobResponseSerializer = {
  parse(json: any, path = "$"): CronJobResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "active_deadline_seconds",
        "active_jobs",
        "backoff_limit",
        "concurrency_policy",
        "last_schedule_time",
        "last_successful_time",
        "schedule",
        "suspend",
        "time_zone",
      ]),
      activeDeadlineSeconds:
        json["active_deadline_seconds"] != null
          ? decodeInteger(
              json["active_deadline_seconds"],
              path,
              "active_deadline_seconds"
            )
          : json["active_deadline_seconds"],
      activeJobs:
        json["active_jobs"] != null
          ? decodeInteger(json["active_jobs"], path, "active_jobs")
          : json["active_jobs"],
      backoffLimit:
        json["backoff_limit"] != null
          ? decodeInteger(json["backoff_limit"], path, "backoff_limit")
          : json["backoff_limit"],
      concurrencyPolicy:
        json["concurrency_policy"] != null
          ? CronConcurrencyPolicySerializer.parse(
              json["concurrency_policy"],
              decodePath(path, "concurrency_policy")
            )
          : json["concurrency_policy"],
      lastScheduleTime:
        json["last_schedule_time"] != null
          ? decodeString(json["last_schedule_time"], path, "last_schedule_time")
          : json["last_schedule_time"],
      lastSuccessfulTime:
        json["last_successful_time"] != null
          ? decodeString(json["last_successful_time"], path, "last_successful_time")
          : json["last_successful_time"],
      schedule: decodeString(json["schedule"], path, "schedule"),
      suspend:
        json["suspend"] != null
          ? decodeBoolean(json["suspend"], path, "suspend")
          : json["suspend"],
      timeZone:
        json["time_zone"] != null
          ? decodeString(json["time_zone"], path, "time_zone")
          : json["time_zone"],
    };
  },

  serialize(value: CronJobResponse): any {
    return {
      ...extraProperties(value, [
        "activeDeadlineSeconds",
        "activeJobs",
        "backoffLimit",
        "concurrencyPolicy",
        "lastScheduleTime",
        "lastSuccessfulTime",
        "schedule",
        "suspend",
        "timeZone",
      ]),
      active_deadline_seconds: value.activeDeadlineSeconds,
      active_jobs: value.activeJobs,
      backoff_limit: value.backoffLimit,
      concurrency_policy:
        value.concurrencyPolicy != null
          ? CronConcurrencyPolicySerializer.serialize(value.concurrencyPolicy)
          : value.concurrencyPolicy,
      last_schedule_time: value.lastScheduleTime,
      last_successful_time: value.lastSuccessfulTime,
      schedule: value.schedule,
      suspend: value.suspend,
      time_zone: value.timeZone,
    };
  },
};
