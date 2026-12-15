// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type PreviewState, PreviewStateSerializer } from "./previewState.js";
/** The running Preview of a Change: its own app, built from one Build, seeded with sample data. */
export interface PreviewView {
  /** The app's name: `<slug>-c<n>`. */
  appSlug: string;
  buildId?: string | null | undefined;
  /** The commit the Build behind it built. */
  commitSha?: string | null | undefined;
  /** What went wrong, with the app's last events, when it failed. */
  error?: string | null | undefined;
  lastBuildAt: Date;
  state: PreviewState | (string & {});
  url?: string | null | undefined;
}

/** Converts `PreviewView` values from (`parse`) and to (`serialize`) their JSON form. */
export const PreviewViewSerializer = {
  parse(json: any, path = "$"): PreviewView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "app_slug",
        "build_id",
        "commit_sha",
        "error",
        "last_build_at",
        "state",
        "url",
      ]),
      appSlug: decodeString(json["app_slug"], path, "app_slug"),
      buildId:
        json["build_id"] != null
          ? decodeString(json["build_id"], path, "build_id")
          : json["build_id"],
      commitSha:
        json["commit_sha"] != null
          ? decodeString(json["commit_sha"], path, "commit_sha")
          : json["commit_sha"],
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      lastBuildAt: decodeDateTime(json["last_build_at"], path, "last_build_at"),
      state: PreviewStateSerializer.parse(json["state"], decodePath(path, "state")),
      url: json["url"] != null ? decodeString(json["url"], path, "url") : json["url"],
    };
  },

  serialize(value: PreviewView): any {
    return {
      ...extraProperties(value, [
        "appSlug",
        "buildId",
        "commitSha",
        "error",
        "lastBuildAt",
        "state",
        "url",
      ]),
      app_slug: value.appSlug,
      build_id: value.buildId,
      commit_sha: value.commitSha,
      error: value.error,
      last_build_at: value.lastBuildAt,
      state: PreviewStateSerializer.serialize(value.state),
      url: value.url,
    };
  },
};
