// this file is @generated
import { extraProperties } from "../json.js";
/**
 * The pipeline's own health, independent of any single scan's outcome — see
 * [`crate::hf_console::domain::workload_security::risk::pipeline_health`].
 */
export interface ScanPipelineHealth {
  /**
   * The pipeline cannot be trusted at all right now (stale inventory, no
   * successful scan far past the interval while digests exist, or a
   * dangerously outdated vulnerability database) — the UI should show a
   * blocking banner, not just a warning badge.
   */
  broken: boolean;
  /**
   * Degraded but still trustworthy (elevated failure rate, or a backed-up
   * queue) — worth a warning, not a blocking banner.
   */
  degraded: boolean;
  /**
   * `true` when `workload_security.enabled = false` (chart/config) — the
   * feature was deliberately switched off, so `broken`/`degraded` are
   * always `false` here too (a disabled feature is not a pipeline
   * failure, and the chart-gated vmalert rules key on `broken`/
   * `degraded`, so a disabled deployment must not spuriously page).
   */
  disabled: boolean;
  failed: number;
  inflight: number;
  inventoryAgeSeconds?: number | null | undefined;
  oldestSuccessAgeSeconds?: number | null | undefined;
  reasons: string[];
  trivyDbAgeHours?: number | null | undefined;
}

/** Converts `ScanPipelineHealth` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScanPipelineHealthSerializer = {
  parse(json: any): ScanPipelineHealth {
    return {
      ...extraProperties(json, [
        "broken",
        "degraded",
        "disabled",
        "failed",
        "inflight",
        "inventory_age_seconds",
        "oldest_success_age_seconds",
        "reasons",
        "trivy_db_age_hours",
      ]),
      broken: json["broken"],
      degraded: json["degraded"],
      disabled: json["disabled"],
      failed: json["failed"],
      inflight: json["inflight"],
      inventoryAgeSeconds: json["inventory_age_seconds"],
      oldestSuccessAgeSeconds: json["oldest_success_age_seconds"],
      reasons: json["reasons"],
      trivyDbAgeHours: json["trivy_db_age_hours"],
    };
  },

  serialize(value: ScanPipelineHealth): any {
    return {
      ...extraProperties(value, [
        "broken",
        "degraded",
        "disabled",
        "failed",
        "inflight",
        "inventoryAgeSeconds",
        "oldestSuccessAgeSeconds",
        "reasons",
        "trivyDbAgeHours",
      ]),
      broken: value.broken,
      degraded: value.degraded,
      disabled: value.disabled,
      failed: value.failed,
      inflight: value.inflight,
      inventory_age_seconds: value.inventoryAgeSeconds,
      oldest_success_age_seconds: value.oldestSuccessAgeSeconds,
      reasons: value.reasons,
      trivy_db_age_hours: value.trivyDbAgeHours,
    };
  },
};
