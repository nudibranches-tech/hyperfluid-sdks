// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject } from "../decode.js";
/** Request body for PATCH /organizations/{org_id}/pipelines/{pipeline_id} */
export interface UpdatePipelineRequest {
  /**
   * Wall-clock budget for one run, in minutes (1..=1440), or `null` to hand
   * the budget back to the schedule — three times its interval, clamped into
   * 15 minutes ..= 6 hours.
   *
   * Applied as stated rather than as a patch, like `suspend` beside it: this
   * is the value the pipeline should end up with. An omitted field therefore
   * means "automatic", which is what every pipeline had before the column
   * existed, so a caller written against the older shape is unaffected.
   */
  maxDurationMinutes?: number | null | undefined;
  /** When true the underlying CronJob is suspended (no new runs will be scheduled). */
  suspend: boolean;
}

/** Converts `UpdatePipelineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdatePipelineRequestSerializer = {
  parse(json: any, path = "$"): UpdatePipelineRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["max_duration_minutes", "suspend"]),
      maxDurationMinutes:
        json["max_duration_minutes"] != null
          ? decodeInteger(json["max_duration_minutes"], path, "max_duration_minutes")
          : json["max_duration_minutes"],
      suspend: decodeBoolean(json["suspend"], path, "suspend"),
    };
  },

  serialize(value: UpdatePipelineRequest): any {
    return {
      ...extraProperties(value, ["maxDurationMinutes", "suspend"]),
      max_duration_minutes: value.maxDurationMinutes,
      suspend: value.suspend,
    };
  },
};
