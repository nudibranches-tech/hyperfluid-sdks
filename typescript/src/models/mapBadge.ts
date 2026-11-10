// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  kind: WorkloadKind | (string & {});
  name: string;
  scanState: ScanState | (string & {});
  severityMax?: string | null | undefined;
}

/** Converts `MapBadge` values from (`parse`) and to (`serialize`) their JSON form. */
export const MapBadgeSerializer = {
  parse(json: any, path = "$"): MapBadge {
    decodeObject(json, path);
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
      critical: decodeInteger(json["critical"], path, "critical"),
      exposed: decodeBoolean(json["exposed"], path, "exposed"),
      fixable: decodeInteger(json["fixable"], path, "fixable"),
      fixableHigh: decodeInteger(json["fixable_high"], path, "fixable_high"),
      high: decodeInteger(json["high"], path, "high"),
      kind: WorkloadKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
      scanState: ScanStateSerializer.parse(
        json["scan_state"],
        decodePath(path, "scan_state")
      ),
      severityMax:
        json["severity_max"] != null
          ? decodeString(json["severity_max"], path, "severity_max")
          : json["severity_max"],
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
