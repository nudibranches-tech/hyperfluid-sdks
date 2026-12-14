// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** An app of a place as the page shows it: what is stored, and what its live read says. */
export interface PlaceAppView {
  /** A `job` app: the runs going right now. */
  activeRuns?: number | null | undefined;
  appSlug: string;
  containerAppId?: string | null | undefined;
  endpoint?: string | null | undefined;
  /** `web`, `service` or `job`. */
  kind: string;
  /** A `job` app: when it last started a run (RFC 3339); absent before the first. */
  lastRunAt?: string | null | undefined;
  /** A `job` app: when a run last succeeded (RFC 3339); absent until one has. */
  lastSuccessAt?: string | null | undefined;
  /**
   * The app of a part the pinned release no longer has: it still runs, Yggdrasil never
   * deletes it, a person removes it.
   */
  orphaned: boolean;
  part: string;
  /** A `job` app: when it runs (its cron expression, read in UTC), as read from the app. */
  schedule?: string | null | undefined;
  /**
   * `ready`, `starting`, `missing`, `unreadable`; absent when the app was not read. A `job`
   * app is `ready` once its CronJob is in place (suspended or not), whatever its last run did.
   */
  status?: string | null | undefined;
  /**
   * A `job` app: no run starts on its own (every Preview's job is suspended: draft code never
   * runs on a schedule by itself).
   */
  suspended?: boolean | null | undefined;
}

/** Converts `PlaceAppView` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlaceAppViewSerializer = {
  parse(json: any, path = "$"): PlaceAppView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "active_runs",
        "app_slug",
        "container_app_id",
        "endpoint",
        "kind",
        "last_run_at",
        "last_success_at",
        "orphaned",
        "part",
        "schedule",
        "status",
        "suspended",
      ]),
      activeRuns:
        json["active_runs"] != null
          ? decodeInteger(json["active_runs"], path, "active_runs")
          : json["active_runs"],
      appSlug: decodeString(json["app_slug"], path, "app_slug"),
      containerAppId:
        json["container_app_id"] != null
          ? decodeString(json["container_app_id"], path, "container_app_id")
          : json["container_app_id"],
      endpoint:
        json["endpoint"] != null
          ? decodeString(json["endpoint"], path, "endpoint")
          : json["endpoint"],
      kind: decodeString(json["kind"], path, "kind"),
      lastRunAt:
        json["last_run_at"] != null
          ? decodeString(json["last_run_at"], path, "last_run_at")
          : json["last_run_at"],
      lastSuccessAt:
        json["last_success_at"] != null
          ? decodeString(json["last_success_at"], path, "last_success_at")
          : json["last_success_at"],
      orphaned: decodeBoolean(json["orphaned"], path, "orphaned"),
      part: decodeString(json["part"], path, "part"),
      schedule:
        json["schedule"] != null
          ? decodeString(json["schedule"], path, "schedule")
          : json["schedule"],
      status:
        json["status"] != null
          ? decodeString(json["status"], path, "status")
          : json["status"],
      suspended:
        json["suspended"] != null
          ? decodeBoolean(json["suspended"], path, "suspended")
          : json["suspended"],
    };
  },

  serialize(value: PlaceAppView): any {
    return {
      ...extraProperties(value, [
        "activeRuns",
        "appSlug",
        "containerAppId",
        "endpoint",
        "kind",
        "lastRunAt",
        "lastSuccessAt",
        "orphaned",
        "part",
        "schedule",
        "status",
        "suspended",
      ]),
      active_runs: value.activeRuns,
      app_slug: value.appSlug,
      container_app_id: value.containerAppId,
      endpoint: value.endpoint,
      kind: value.kind,
      last_run_at: value.lastRunAt,
      last_success_at: value.lastSuccessAt,
      orphaned: value.orphaned,
      part: value.part,
      schedule: value.schedule,
      status: value.status,
      suspended: value.suspended,
    };
  },
};
