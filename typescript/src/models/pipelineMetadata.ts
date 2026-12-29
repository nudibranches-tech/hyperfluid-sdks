// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
/** Pipeline metadata configuration (common to all pipeline types) */
export interface PipelineMetadata {
  egress?: WorkloadEgress | null | undefined;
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
  /** Wall-clock budget for one run, in minutes (1..=1440). */
  maxDurationMinutes?: number | null | undefined;
  /** Pipeline name */
  name: string;
  /** Organization ID */
  organizationId: string;
  /** Organization slug. */
  organizationSlug: string;
  /**
   * Cron expression (5-field), "one_off" for a one-time run, or "manual" for
   * a pipeline that only runs when a run is asked for.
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
        "egress",
        "enabled",
        "harbor_id",
        "max_duration_minutes",
        "name",
        "organization_id",
        "organization_slug",
        "schedule",
        "trigger_immediate_run",
      ]),
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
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
        "egress",
        "enabled",
        "harborId",
        "maxDurationMinutes",
        "name",
        "organizationId",
        "organizationSlug",
        "schedule",
        "triggerImmediateRun",
      ]),
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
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
