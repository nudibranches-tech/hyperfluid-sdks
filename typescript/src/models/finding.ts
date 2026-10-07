// this file is @generated
import { extraProperties } from "../json.js";

export interface Finding {
  fixedVersion?: string | null | undefined;
  id: string;
  installedVersion: string;
  pkgName: string;
  primaryUrl?: string | null | undefined;
  severity: string;
  target: string;
  title?: string | null | undefined;
}

/** Converts `Finding` values from (`parse`) and to (`serialize`) their JSON form. */
export const FindingSerializer = {
  parse(json: any): Finding {
    return {
      ...extraProperties(json, [
        "fixed_version",
        "id",
        "installed_version",
        "pkg_name",
        "primary_url",
        "severity",
        "target",
        "title",
      ]),
      fixedVersion: json["fixed_version"],
      id: json["id"],
      installedVersion: json["installed_version"],
      pkgName: json["pkg_name"],
      primaryUrl: json["primary_url"],
      severity: json["severity"],
      target: json["target"],
      title: json["title"],
    };
  },

  serialize(value: Finding): any {
    return {
      ...extraProperties(value, [
        "fixedVersion",
        "id",
        "installedVersion",
        "pkgName",
        "primaryUrl",
        "severity",
        "target",
        "title",
      ]),
      fixed_version: value.fixedVersion,
      id: value.id,
      installed_version: value.installedVersion,
      pkg_name: value.pkgName,
      primary_url: value.primaryUrl,
      severity: value.severity,
      target: value.target,
      title: value.title,
    };
  },
};
