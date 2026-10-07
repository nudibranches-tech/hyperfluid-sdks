// this file is @generated
import { extraProperties } from "../json.js";
import { type ScanState, ScanStateSerializer } from "./scanState.js";
import { type WorkloadKind, WorkloadKindSerializer } from "./workloadKind.js";

export interface MapBadge {
  critical: number;
  exposed: boolean;
  fixable: number;
  /**
   * `FixableCounts.high` — fixable findings that are specifically
   * HIGH-severity, mirroring how `high` above is "high-severity,
   * fixable or not" and `fixable` above is "fixable, any severity". Lets
   * the map badge show "N fixable highs" without deriving it client-side.
   */
  fixableHigh: number;
  high: number;
  kind: WorkloadKind;
  name: string;
  scanState: ScanState;
  severityMax?: string | null | undefined;
}

/** Converts `MapBadge` values from (`parse`) and to (`serialize`) their JSON form. */
export const MapBadgeSerializer = {
  parse(json: any): MapBadge {
    return {
      ...extraProperties(json, [
        "critical",
        "exposed",
        "fixable",
        "fixable_high",
        "high",
        "kind",
        "name",
        "scan_state",
        "severity_max",
      ]),
      critical: json["critical"],
      exposed: json["exposed"],
      fixable: json["fixable"],
      fixableHigh: json["fixable_high"],
      high: json["high"],
      kind: WorkloadKindSerializer.parse(json["kind"]),
      name: json["name"],
      scanState: ScanStateSerializer.parse(json["scan_state"]),
      severityMax: json["severity_max"],
    };
  },

  serialize(value: MapBadge): any {
    return {
      ...extraProperties(value, [
        "critical",
        "exposed",
        "fixable",
        "fixableHigh",
        "high",
        "kind",
        "name",
        "scanState",
        "severityMax",
      ]),
      critical: value.critical,
      exposed: value.exposed,
      fixable: value.fixable,
      fixable_high: value.fixableHigh,
      high: value.high,
      kind: WorkloadKindSerializer.serialize(value.kind),
      name: value.name,
      scan_state: ScanStateSerializer.serialize(value.scanState),
      severity_max: value.severityMax,
    };
  },
};
