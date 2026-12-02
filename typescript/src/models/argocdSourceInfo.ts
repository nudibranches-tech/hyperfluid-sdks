// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ArgocdSourceKind, ArgocdSourceKindSerializer } from "./argocdSourceKind.js";

export interface ArgocdSourceInfo {
  chart?: string | null | undefined;
  kind: ArgocdSourceKind | (string & {});
  multiSource: boolean;
  originalRevision?: string | null | undefined;
  path?: string | null | undefined;
  /** Without userinfo, query or fragment. */
  repoUrl: string;
  syncedRevision?: string | null | undefined;
  targetRevision: string;
}

/** Converts `ArgocdSourceInfo` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdSourceInfoSerializer = {
  parse(json: any, path = "$"): ArgocdSourceInfo {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "chart",
        "kind",
        "multi_source",
        "original_revision",
        "path",
        "repo_url",
        "synced_revision",
        "target_revision",
      ]),
      chart:
        json["chart"] != null
          ? decodeString(json["chart"], path, "chart")
          : json["chart"],
      kind: ArgocdSourceKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      multiSource: decodeBoolean(json["multi_source"], path, "multi_source"),
      originalRevision:
        json["original_revision"] != null
          ? decodeString(json["original_revision"], path, "original_revision")
          : json["original_revision"],
      path:
        json["path"] != null ? decodeString(json["path"], path, "path") : json["path"],
      repoUrl: decodeString(json["repo_url"], path, "repo_url"),
      syncedRevision:
        json["synced_revision"] != null
          ? decodeString(json["synced_revision"], path, "synced_revision")
          : json["synced_revision"],
      targetRevision: decodeString(json["target_revision"], path, "target_revision"),
    };
  },

  serialize(value: ArgocdSourceInfo): any {
    return {
      ...extraProperties(value, [
        "chart",
        "kind",
        "multiSource",
        "originalRevision",
        "path",
        "repoUrl",
        "syncedRevision",
        "targetRevision",
      ]),
      chart: value.chart,
      kind: ArgocdSourceKindSerializer.serialize(value.kind),
      multi_source: value.multiSource,
      original_revision: value.originalRevision,
      path: value.path,
      repo_url: value.repoUrl,
      synced_revision: value.syncedRevision,
      target_revision: value.targetRevision,
    };
  },
};
