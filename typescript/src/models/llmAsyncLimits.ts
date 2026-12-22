// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/**
 * The limits the plane runs under, as the console config holds them. Read-only here: the
 * console shows them next to the live counts. `Default` is the fallback values only.
 */
export interface LlmAsyncLimits {
  maxBatchLines: number;
  maxCompletionWindowHours: number;
  maxFileBytes: number;
  maxQueuedItemsPerOrg: number;
  maxStoredBytesPerOrg: number;
  metadataRetentionDays: number;
  perOrgInFlight: number;
}

/** Converts `LlmAsyncLimits` values from (`parse`) and to (`serialize`) their JSON form. */
export const LlmAsyncLimitsSerializer = {
  parse(json: any, path = "$"): LlmAsyncLimits {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "max_batch_lines",
        "max_completion_window_hours",
        "max_file_bytes",
        "max_queued_items_per_org",
        "max_stored_bytes_per_org",
        "metadata_retention_days",
        "per_org_in_flight",
      ]),
      maxBatchLines: decodeInteger(json["max_batch_lines"], path, "max_batch_lines"),
      maxCompletionWindowHours: decodeInteger(
        json["max_completion_window_hours"],
        path,
        "max_completion_window_hours"
      ),
      maxFileBytes: decodeInteger(json["max_file_bytes"], path, "max_file_bytes"),
      maxQueuedItemsPerOrg: decodeInteger(
        json["max_queued_items_per_org"],
        path,
        "max_queued_items_per_org"
      ),
      maxStoredBytesPerOrg: decodeInteger(
        json["max_stored_bytes_per_org"],
        path,
        "max_stored_bytes_per_org"
      ),
      metadataRetentionDays: decodeInteger(
        json["metadata_retention_days"],
        path,
        "metadata_retention_days"
      ),
      perOrgInFlight: decodeInteger(json["per_org_in_flight"], path, "per_org_in_flight"),
    };
  },

  serialize(value: LlmAsyncLimits): any {
    return {
      ...extraProperties(value, [
        "maxBatchLines",
        "maxCompletionWindowHours",
        "maxFileBytes",
        "maxQueuedItemsPerOrg",
        "maxStoredBytesPerOrg",
        "metadataRetentionDays",
        "perOrgInFlight",
      ]),
      max_batch_lines: value.maxBatchLines,
      max_completion_window_hours: value.maxCompletionWindowHours,
      max_file_bytes: value.maxFileBytes,
      max_queued_items_per_org: value.maxQueuedItemsPerOrg,
      max_stored_bytes_per_org: value.maxStoredBytesPerOrg,
      metadata_retention_days: value.metadataRetentionDays,
      per_org_in_flight: value.perOrgInFlight,
    };
  },
};
