// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type ScheduledRunStatus,
  ScheduledRunStatusSerializer,
} from "./scheduledRunStatus.js";
/**
 * A saved query's cron schedule and everything about its scheduled
 * execution — grouped into one type so "does this query have a schedule"
 * and "what's its run state" can't drift apart into independently optional
 * columns that are only ever meaningful together. Absent on
 * `SavedQuery.schedule` means on-demand execution only; every field here is
 * otherwise only ever read once that's `Some`.
 */
export interface ScheduleState {
  /**
   * Whether the query has its default "keeps failing" alert rule. The
   * rule itself lives on the Alerting page, where it can be tuned.
   */
  alertOnFailure: boolean;
  /**
   * Consecutive scheduled-run failures, reset to 0 on a successful run.
   * Lets the UI distinguish a single blip from a schedule that's been
   * failing repeatedly.
   */
  consecutiveFailures: number;
  /**
   * Cron expression: 5 fields with ranges, steps, lists and `JAN`/`MON` names, or a
   * `@daily`/`@every 1h` shorthand, the same grammar as Pipelines.
   */
  cron: string;
  /**
   * Why the last run failed. Absent for every reader except the query's owner: engine errors
   * name catalogs, schemas, tables and columns.
   */
  lastError?: string | null | undefined;
  lastRunAt?: Date | null | undefined;
  lastStatus?: (ScheduledRunStatus | (string & {})) | null | undefined;
  /**
   * When this schedule last completed successfully, distinct from
   * `last_run_at` (which updates on every attempt, success or failure).
   * Absent if it has never succeeded. Measures staleness in wall-clock
   * time — `consecutive_failures` alone can't tell a 5-minute schedule
   * apart from a daily one that's failed the same number of times.
   */
  lastSuccessAt?: Date | null | undefined;
  /** When the next run is due. */
  nextRunAt?: Date | null | undefined;
  /**
   * The service account this schedule runs as. The query runs with the rights of this account,
   * not with those of `created_by`.
   */
  serviceAccountId?: string | null | undefined;
  /**
   * While `true`, the poller's `claim_due` never claims this row, even
   * past its stored `next_run_at` — a schedule can be paused without
   * losing its cron or its run history.
   */
  suspended: boolean;
}

/** Converts `ScheduleState` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScheduleStateSerializer = {
  parse(json: any, path = "$"): ScheduleState {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "alert_on_failure",
        "consecutive_failures",
        "cron",
        "last_error",
        "last_run_at",
        "last_status",
        "last_success_at",
        "next_run_at",
        "service_account_id",
        "suspended",
      ]),
      alertOnFailure: decodeBoolean(json["alert_on_failure"], path, "alert_on_failure"),
      consecutiveFailures: decodeInteger(
        json["consecutive_failures"],
        path,
        "consecutive_failures"
      ),
      cron: decodeString(json["cron"], path, "cron"),
      lastError:
        json["last_error"] != null
          ? decodeString(json["last_error"], path, "last_error")
          : json["last_error"],
      lastRunAt:
        json["last_run_at"] != null
          ? decodeDateTime(json["last_run_at"], path, "last_run_at")
          : json["last_run_at"],
      lastStatus:
        json["last_status"] != null
          ? ScheduledRunStatusSerializer.parse(
              json["last_status"],
              decodePath(path, "last_status")
            )
          : json["last_status"],
      lastSuccessAt:
        json["last_success_at"] != null
          ? decodeDateTime(json["last_success_at"], path, "last_success_at")
          : json["last_success_at"],
      nextRunAt:
        json["next_run_at"] != null
          ? decodeDateTime(json["next_run_at"], path, "next_run_at")
          : json["next_run_at"],
      serviceAccountId:
        json["service_account_id"] != null
          ? decodeString(json["service_account_id"], path, "service_account_id")
          : json["service_account_id"],
      suspended: decodeBoolean(json["suspended"], path, "suspended"),
    };
  },

  serialize(value: ScheduleState): any {
    return {
      ...extraProperties(value, [
        "alertOnFailure",
        "consecutiveFailures",
        "cron",
        "lastError",
        "lastRunAt",
        "lastStatus",
        "lastSuccessAt",
        "nextRunAt",
        "serviceAccountId",
        "suspended",
      ]),
      alert_on_failure: value.alertOnFailure,
      consecutive_failures: value.consecutiveFailures,
      cron: value.cron,
      last_error: value.lastError,
      last_run_at: value.lastRunAt,
      last_status:
        value.lastStatus != null
          ? ScheduledRunStatusSerializer.serialize(value.lastStatus)
          : value.lastStatus,
      last_success_at: value.lastSuccessAt,
      next_run_at: value.nextRunAt,
      service_account_id: value.serviceAccountId,
      suspended: value.suspended,
    };
  },
};
