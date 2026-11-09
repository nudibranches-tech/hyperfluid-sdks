// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeNumber,
  decodeObject,
  decodePath,
} from "../decode.js";
import { type RiskClass, RiskClassSerializer } from "./riskClass.js";
import { type Severity, SeveritySerializer } from "./severity.js";
/** Which findings count. A finding counts when it passes every filter set. */
export interface FindingFilter {
  /** The finding has at least one of these classes. */
  classesAny?: RiskClass[] | undefined;
  /** Only findings a fixed version exists for. */
  fixableOnly?: boolean | undefined;
  /** Only known-exploited (CISA KEV) findings. */
  kevOnly?: boolean | undefined;
  /** CVSS base score at least this (0–10). */
  minCvss?: number | null | undefined;
  /** EPSS probability at least this (0–1). */
  minEpss?: number | null | undefined;
  minSeverity?: Severity | null | undefined;
  /** Only findings published more than this many days ago (the fix SLA). */
  olderThanDays?: number | null | undefined;
}

/** Converts `FindingFilter` values from (`parse`) and to (`serialize`) their JSON form. */
export const FindingFilterSerializer = {
  parse(json: any, path = "$"): FindingFilter {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "classes_any",
        "fixable_only",
        "kev_only",
        "min_cvss",
        "min_epss",
        "min_severity",
        "older_than_days",
      ]),
      classesAny:
        json["classes_any"] != null
          ? decodeList(
              json["classes_any"],
              path,
              "classes_any",
              (item: any, p: string, i: number) =>
                RiskClassSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      fixableOnly:
        json["fixable_only"] != null
          ? decodeBoolean(json["fixable_only"], path, "fixable_only")
          : undefined,
      kevOnly:
        json["kev_only"] != null
          ? decodeBoolean(json["kev_only"], path, "kev_only")
          : undefined,
      minCvss:
        json["min_cvss"] != null
          ? decodeNumber(json["min_cvss"], path, "min_cvss")
          : json["min_cvss"],
      minEpss:
        json["min_epss"] != null
          ? decodeNumber(json["min_epss"], path, "min_epss")
          : json["min_epss"],
      minSeverity:
        json["min_severity"] != null
          ? SeveritySerializer.parse(
              json["min_severity"],
              decodePath(path, "min_severity")
            )
          : json["min_severity"],
      olderThanDays:
        json["older_than_days"] != null
          ? decodeInteger(json["older_than_days"], path, "older_than_days")
          : json["older_than_days"],
    };
  },

  serialize(value: FindingFilter): any {
    return {
      ...extraProperties(value, [
        "classesAny",
        "fixableOnly",
        "kevOnly",
        "minCvss",
        "minEpss",
        "minSeverity",
        "olderThanDays",
      ]),
      classes_any:
        value.classesAny != null
          ? value.classesAny.map((item: any) => RiskClassSerializer.serialize(item))
          : undefined,
      fixable_only: value.fixableOnly,
      kev_only: value.kevOnly,
      min_cvss: value.minCvss,
      min_epss: value.minEpss,
      min_severity:
        value.minSeverity != null
          ? SeveritySerializer.serialize(value.minSeverity)
          : value.minSeverity,
      older_than_days: value.olderThanDays,
    };
  },
};
