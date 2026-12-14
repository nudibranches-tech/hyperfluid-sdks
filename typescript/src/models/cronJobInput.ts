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
 * Runs the app's container to completion on a schedule, instead of serving
 * traffic. Setting it makes the app a CronJob: it must listen on no port, not
 * be exposed to the internet, and have neither autoscaling, custom domains, a
 * health check nor metrics.
 *
 * Every field but `schedule` is optional and, when left out, takes the platform
 * default at reconcile time (`Forbid`, 1 retry, no deadline, not suspended).
 */
export interface CronJobInput {
  /** Seconds a run may last before it is stopped and counts as failed. */
  activeDeadlineSeconds?: number | null | undefined;
  /** Times a failed run is retried before it counts as failed (at most 100). */
  backoffLimit?: number | null | undefined;
  concurrencyPolicy?: CronConcurrencyPolicy | null | undefined;
  /**
   * Cron expression with five fields (minute hour day-of-month month
   * day-of-week, numeric or `MON`/`JAN` names), or `@hourly`, `@daily`,
   * `@weekly`, `@monthly`, `@yearly`, `@every <duration>`. Read in
   * `time_zone`, UTC when that is absent.
   */
  schedule: string;
  /**
   * When true no new run starts; a run already going finishes. The app being
   * stopped (`enabled: false`) suspends it too.
   */
  suspend?: boolean | null | undefined;
  /** IANA time zone the schedule is read in (e.g. `Europe/Paris`). */
  timeZone?: string | null | undefined;
}

/** Converts `CronJobInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const CronJobInputSerializer = {
  parse(json: any, path = "$"): CronJobInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "active_deadline_seconds",
        "backoff_limit",
        "concurrency_policy",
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

  serialize(value: CronJobInput): any {
    return {
      ...extraProperties(value, [
        "activeDeadlineSeconds",
        "backoffLimit",
        "concurrencyPolicy",
        "schedule",
        "suspend",
        "timeZone",
      ]),
      active_deadline_seconds: value.activeDeadlineSeconds,
      backoff_limit: value.backoffLimit,
      concurrency_policy:
        value.concurrencyPolicy != null
          ? CronConcurrencyPolicySerializer.serialize(value.concurrencyPolicy)
          : value.concurrencyPolicy,
      schedule: value.schedule,
      suspend: value.suspend,
      time_zone: value.timeZone,
    };
  },
};
