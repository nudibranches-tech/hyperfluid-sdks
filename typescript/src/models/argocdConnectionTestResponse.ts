// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ArgocdErrorCode, ArgocdErrorCodeSerializer } from "./argocdErrorCode.js";
import {
  type ArgocdProjectWarning,
  ArgocdProjectWarningSerializer,
} from "./argocdProjectWarning.js";
import {
  type ArgocdVersionWarning,
  ArgocdVersionWarningSerializer,
} from "./argocdVersionWarning.js";

export interface ArgocdConnectionTestResponse {
  argoVersion?: string | null | undefined;
  error?: (ArgocdErrorCode | (string & {})) | null | undefined;
  ok: boolean;
  projectWarnings: ArgocdProjectWarning[];
  trackingMethod?: string | null | undefined;
  versionWarning?: (ArgocdVersionWarning | (string & {})) | null | undefined;
  visibleApplications: number;
}

/** Converts `ArgocdConnectionTestResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdConnectionTestResponseSerializer = {
  parse(json: any, path = "$"): ArgocdConnectionTestResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "argo_version",
        "error",
        "ok",
        "project_warnings",
        "tracking_method",
        "version_warning",
        "visible_applications",
      ]),
      argoVersion:
        json["argo_version"] != null
          ? decodeString(json["argo_version"], path, "argo_version")
          : json["argo_version"],
      error:
        json["error"] != null
          ? ArgocdErrorCodeSerializer.parse(json["error"], decodePath(path, "error"))
          : json["error"],
      ok: decodeBoolean(json["ok"], path, "ok"),
      projectWarnings: decodeList(
        json["project_warnings"],
        path,
        "project_warnings",
        (item: any, p: string, i: number) =>
          ArgocdProjectWarningSerializer.parse(item, decodePath(p, i))
      ),
      trackingMethod:
        json["tracking_method"] != null
          ? decodeString(json["tracking_method"], path, "tracking_method")
          : json["tracking_method"],
      versionWarning:
        json["version_warning"] != null
          ? ArgocdVersionWarningSerializer.parse(
              json["version_warning"],
              decodePath(path, "version_warning")
            )
          : json["version_warning"],
      visibleApplications: decodeInteger(
        json["visible_applications"],
        path,
        "visible_applications"
      ),
    };
  },

  serialize(value: ArgocdConnectionTestResponse): any {
    return {
      ...extraProperties(value, [
        "argoVersion",
        "error",
        "ok",
        "projectWarnings",
        "trackingMethod",
        "versionWarning",
        "visibleApplications",
      ]),
      argo_version: value.argoVersion,
      error:
        value.error != null
          ? ArgocdErrorCodeSerializer.serialize(value.error)
          : value.error,
      ok: value.ok,
      project_warnings: value.projectWarnings.map((item: any) =>
        ArgocdProjectWarningSerializer.serialize(item)
      ),
      tracking_method: value.trackingMethod,
      version_warning:
        value.versionWarning != null
          ? ArgocdVersionWarningSerializer.serialize(value.versionWarning)
          : value.versionWarning,
      visible_applications: value.visibleApplications,
    };
  },
};
