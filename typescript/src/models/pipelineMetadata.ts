// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** Pipeline metadata configuration (common to all pipeline types) */
export interface PipelineMetadata {
  /**
   * Whether the pipeline is enabled. A disabled pipeline is created
   * suspended and runs nothing until it is resumed.
   */
  enabled?: boolean | undefined;
  /**
   * The harbor the pipeline belongs to; the pipeline runs in that harbor's
   * namespace.
   */
  harborId: string;
  /**
   * Wall-clock budget for one run, in minutes (1..=1440).
   *
   * Omit it — the default — to let the run's budget follow its own cadence:
   * three times the schedule's interval, clamped into 15 minutes ..= 6 hours.
   * Set it for the run that genuinely needs longer than its cadence suggests,
   * such as a bulk ingest on a tight polling schedule.
   */
  maxDurationMinutes?: number | null | undefined;
  /** Pipeline name */
  name: string;
  /** Organization ID */
  organizationId: string;
  /** Organization slug (used for Keycloak realm) */
  organizationSlug: string;
  /**
   * Cron expression (5-field) or "one_off" for a one-time run.
   *
   * Omit it to get the pipeline type's own default cadence — every ten
   * minutes for most, every six hours for the context enricher — which is
   * the value each of them used to apply. Send `"one_off"` explicitly to ask
   * for a single run.
   */
  schedule?: string | null | undefined;
  /**
   * When true, spawn an immediate Job in addition to the CronJob on creation.
   * Only meaningful for scheduled (non-one_off), enabled pipelines.
   */
  triggerImmediateRun?: boolean | undefined;
}

/** Converts `PipelineMetadata` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineMetadataSerializer = {
  parse(json: any, path = "$"): PipelineMetadata {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "enabled",
        "harbor_id",
        "max_duration_minutes",
        "name",
        "organization_id",
        "organization_slug",
        "schedule",
        "trigger_immediate_run",
      ]),
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : undefined,
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      maxDurationMinutes:
        json["max_duration_minutes"] != null
          ? decodeInteger(json["max_duration_minutes"], path, "max_duration_minutes")
          : json["max_duration_minutes"],
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      organizationSlug: decodeString(
        json["organization_slug"],
        path,
        "organization_slug"
      ),
      schedule:
        json["schedule"] != null
          ? decodeString(json["schedule"], path, "schedule")
          : json["schedule"],
      triggerImmediateRun:
        json["trigger_immediate_run"] != null
          ? decodeBoolean(json["trigger_immediate_run"], path, "trigger_immediate_run")
          : undefined,
    };
  },

  serialize(value: PipelineMetadata): any {
    return {
      ...extraProperties(value, [
        "enabled",
        "harborId",
        "maxDurationMinutes",
        "name",
        "organizationId",
        "organizationSlug",
        "schedule",
        "triggerImmediateRun",
      ]),
      enabled: value.enabled,
      harbor_id: value.harborId,
      max_duration_minutes: value.maxDurationMinutes,
      name: value.name,
      organization_id: value.organizationId,
      organization_slug: value.organizationSlug,
      schedule: value.schedule,
      trigger_immediate_run: value.triggerImmediateRun,
    };
  },
};
