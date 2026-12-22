// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type LlmAsyncLimits, LlmAsyncLimitsSerializer } from "./llmAsyncLimits.js";
/** What an organization holds in the plane, against its limits. */
export interface LlmAsyncUsageView {
  /** Jobs in a non-terminal state. */
  activeJobs: number;
  limits: LlmAsyncLimits;
  /** Items `pending` or `running`. */
  queuedItems: number;
  queuedItemsLimit: number;
  /**
   * The retention rule's built-in value in hours (the organization's own rule applies to
   * jobs finishing after it changed).
   */
  retentionHoursDefault: number;
  /** Ciphertext and reserved bytes of its files and jobs not yet purged. */
  storedBytes: number;
  storedBytesLimit: number;
}

/** Converts `LlmAsyncUsageView` values from (`parse`) and to (`serialize`) their JSON form. */
export const LlmAsyncUsageViewSerializer = {
  parse(json: any, path = "$"): LlmAsyncUsageView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "active_jobs",
        "limits",
        "queued_items",
        "queued_items_limit",
        "retention_hours_default",
        "stored_bytes",
        "stored_bytes_limit",
      ]),
      activeJobs: decodeInteger(json["active_jobs"], path, "active_jobs"),
      limits: LlmAsyncLimitsSerializer.parse(json["limits"], decodePath(path, "limits")),
      queuedItems: decodeInteger(json["queued_items"], path, "queued_items"),
      queuedItemsLimit: decodeInteger(
        json["queued_items_limit"],
        path,
        "queued_items_limit"
      ),
      retentionHoursDefault: decodeInteger(
        json["retention_hours_default"],
        path,
        "retention_hours_default"
      ),
      storedBytes: decodeInteger(json["stored_bytes"], path, "stored_bytes"),
      storedBytesLimit: decodeInteger(
        json["stored_bytes_limit"],
        path,
        "stored_bytes_limit"
      ),
    };
  },

  serialize(value: LlmAsyncUsageView): any {
    return {
      ...extraProperties(value, [
        "activeJobs",
        "limits",
        "queuedItems",
        "queuedItemsLimit",
        "retentionHoursDefault",
        "storedBytes",
        "storedBytesLimit",
      ]),
      active_jobs: value.activeJobs,
      limits: LlmAsyncLimitsSerializer.serialize(value.limits),
      queued_items: value.queuedItems,
      queued_items_limit: value.queuedItemsLimit,
      retention_hours_default: value.retentionHoursDefault,
      stored_bytes: value.storedBytes,
      stored_bytes_limit: value.storedBytesLimit,
    };
  },
};
