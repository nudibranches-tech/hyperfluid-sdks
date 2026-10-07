// this file is @generated
import { extraProperties } from "../json.js";
/**
 * One signal's effective thresholds. `*_is_override` tells the UI whether it
 * is showing a platform default or the org's own value, so "reset to default"
 * can be offered only when it means something.
 */
export interface SignalThresholdsDto {
  criticalIsOverride: boolean;
  criticalPct: number;
  /**
   * `pvc_disk` | `bucket_quota`. `cfs_throttling` never appears here — its
   * threshold is fixed platform-wide (see `AlertSignal::is_overridable`).
   */
  signal: string;
  warningIsOverride: boolean;
  warningPct: number;
}

/** Converts `SignalThresholdsDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const SignalThresholdsDtoSerializer = {
  parse(json: any): SignalThresholdsDto {
    return {
      ...extraProperties(json, [
        "critical_is_override",
        "critical_pct",
        "signal",
        "warning_is_override",
        "warning_pct",
      ]),
      criticalIsOverride: json["critical_is_override"],
      criticalPct: json["critical_pct"],
      signal: json["signal"],
      warningIsOverride: json["warning_is_override"],
      warningPct: json["warning_pct"],
    };
  },

  serialize(value: SignalThresholdsDto): any {
    return {
      ...extraProperties(value, [
        "criticalIsOverride",
        "criticalPct",
        "signal",
        "warningIsOverride",
        "warningPct",
      ]),
      critical_is_override: value.criticalIsOverride,
      critical_pct: value.criticalPct,
      signal: value.signal,
      warning_is_override: value.warningIsOverride,
      warning_pct: value.warningPct,
    };
  },
};
