// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ArgocdProjectWarning,
  ArgocdProjectWarningSerializer,
} from "./argocdProjectWarning.js";

export interface ArgocdConnectionSummary {
  host: string;
  project: string;
  projectWarnings: ArgocdProjectWarning[];
  uiBaseUrl: string;
}

/** Converts `ArgocdConnectionSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdConnectionSummarySerializer = {
  parse(json: any, path = "$"): ArgocdConnectionSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["host", "project", "project_warnings", "ui_base_url"]),
      host: decodeString(json["host"], path, "host"),
      project: decodeString(json["project"], path, "project"),
      projectWarnings: decodeList(
        json["project_warnings"],
        path,
        "project_warnings",
        (item: any, p: string, i: number) =>
          ArgocdProjectWarningSerializer.parse(item, decodePath(p, i))
      ),
      uiBaseUrl: decodeString(json["ui_base_url"], path, "ui_base_url"),
    };
  },

  serialize(value: ArgocdConnectionSummary): any {
    return {
      ...extraProperties(value, ["host", "project", "projectWarnings", "uiBaseUrl"]),
      host: value.host,
      project: value.project,
      project_warnings: value.projectWarnings.map((item: any) =>
        ArgocdProjectWarningSerializer.serialize(item)
      ),
      ui_base_url: value.uiBaseUrl,
    };
  },
};
