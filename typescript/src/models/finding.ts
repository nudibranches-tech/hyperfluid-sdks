// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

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
  parse(json: any, path = "$"): Finding {
    decodeObject(json, path);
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
      pkgName: decodeString(json["pkg_name"], path, "pkg_name"),
      primaryUrl:
        json["primary_url"] != null
          ? decodeString(json["primary_url"], path, "primary_url")
          : json["primary_url"],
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
