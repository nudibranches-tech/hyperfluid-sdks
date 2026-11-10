// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeNumber,
  decodeObject,
  decodeString,
} from "../decode.js";
/**
 * One compacted finding — the shape both `compact_findings` callers (the
 * console's `WorkloadVulnerability` DTO, and any future consumer) mirror.
 *
 * The scoring fields (ADR-0055 §1) are optional on the wire: rows written
 * before they existed, and scanners that do not report them, read back as
 * `None`/empty rather than failing to deserialize.
 */
export interface Finding {
  /**
   * Highest relevant CVSS base score (v4 or v3), see
   * [`crate::workload_security::scan_report`] for the source order.
   */
  cvssScore?: number | null | undefined;
  /** The vector that score came from, e.g. `CVSS:3.1/AV:N/AC:L/PR:N/…`. */
  cvssVector?: string | null | undefined;
  /** `CWE-<n>` identifiers, as the scanner reports them. */
  cweIds?: string[] | undefined;
  /**
   * Longer free text, kept short: the RCE classifier reads it when there is
   * no CWE (Grype).
   */
  description?: string | null | undefined;
  /** FIRST EPSS probability, when the scanner reports one (Grype). */
  epss?: number | null | undefined;
  fixedVersion?: string | null | undefined;
  /** `VulnerabilityID`, e.g. `CVE-2024-12345`. */
  id: string;
  installedVersion: string;
  /**
   * Known exploited, when the scanner itself says so (Grype). The console
   * also joins its own CISA KEV copy at evaluation time.
   */
  kev?: boolean | undefined;
  pkgName: string;
  primaryUrl?: string | null | undefined;
  publishedAt?: Date | null | undefined;
  /** Canonical UPPERCASE severity token. */
  severity: string;
  /**
   * The scanned `Target` (e.g. the layer or lockfile) this finding came
   * from — the enclosing `Results[]` entry's `Target`, not per-finding.
   */
  target: string;
  title?: string | null | undefined;
}

/** Converts `Finding` values from (`parse`) and to (`serialize`) their JSON form. */
export const FindingSerializer = {
  parse(json: any, path = "$"): Finding {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "cvss_score",
        "cvss_vector",
        "cwe_ids",
        "description",
        "epss",
        "fixed_version",
        "id",
        "installed_version",
        "kev",
        "pkg_name",
        "primary_url",
        "published_at",
        "severity",
        "target",
        "title",
      ]),
      cvssScore:
        json["cvss_score"] != null
          ? decodeNumber(json["cvss_score"], path, "cvss_score")
          : json["cvss_score"],
      cvssVector:
        json["cvss_vector"] != null
          ? decodeString(json["cvss_vector"], path, "cvss_vector")
          : json["cvss_vector"],
      cweIds:
        json["cwe_ids"] != null
          ? decodeList(
              json["cwe_ids"],
              path,
              "cwe_ids",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      epss:
        json["epss"] != null ? decodeNumber(json["epss"], path, "epss") : json["epss"],
      fixedVersion:
        json["fixed_version"] != null
          ? decodeString(json["fixed_version"], path, "fixed_version")
          : json["fixed_version"],
      id: decodeString(json["id"], path, "id"),
      installedVersion: decodeString(
        json["installed_version"],
        path,
        "installed_version"
      ),
      kev: json["kev"] != null ? decodeBoolean(json["kev"], path, "kev") : undefined,
      pkgName: decodeString(json["pkg_name"], path, "pkg_name"),
      primaryUrl:
        json["primary_url"] != null
          ? decodeString(json["primary_url"], path, "primary_url")
          : json["primary_url"],
      publishedAt:
        json["published_at"] != null
          ? decodeDateTime(json["published_at"], path, "published_at")
          : json["published_at"],
      severity: decodeString(json["severity"], path, "severity"),
      target: decodeString(json["target"], path, "target"),
      title:
        json["title"] != null
          ? decodeString(json["title"], path, "title")
          : json["title"],
    };
  },

  serialize(value: Finding): any {
    return {
      ...extraProperties(value, [
        "cvssScore",
        "cvssVector",
        "cweIds",
        "description",
        "epss",
        "fixedVersion",
        "id",
        "installedVersion",
        "kev",
        "pkgName",
        "primaryUrl",
        "publishedAt",
        "severity",
        "target",
        "title",
      ]),
      cvss_score: value.cvssScore,
      cvss_vector: value.cvssVector,
      cwe_ids: value.cweIds,
      description: value.description,
      epss: value.epss,
      fixed_version: value.fixedVersion,
      id: value.id,
      installed_version: value.installedVersion,
      kev: value.kev,
      pkg_name: value.pkgName,
      primary_url: value.primaryUrl,
      published_at: value.publishedAt,
      severity: value.severity,
      target: value.target,
      title: value.title,
    };
  },
};
