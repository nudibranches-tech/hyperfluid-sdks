// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type ImageSourceError, ImageSourceErrorSerializer } from "./imageSourceError.js";

export interface TestGitCredentialResponse {
  error?: ImageSourceError | null | undefined;
  ok: boolean;
  /** Repositories the token can read. */
  repositoryCount?: number | null | undefined;
  /** More repositories exist than were counted. */
  truncated: boolean;
}

/** Converts `TestGitCredentialResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestGitCredentialResponseSerializer = {
  parse(json: any, path = "$"): TestGitCredentialResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["error", "ok", "repository_count", "truncated"]),
      error:
        json["error"] != null
          ? ImageSourceErrorSerializer.parse(json["error"], decodePath(path, "error"))
          : json["error"],
      ok: decodeBoolean(json["ok"], path, "ok"),
      repositoryCount:
        json["repository_count"] != null
          ? decodeInteger(json["repository_count"], path, "repository_count")
          : json["repository_count"],
      truncated: decodeBoolean(json["truncated"], path, "truncated"),
    };
  },

  serialize(value: TestGitCredentialResponse): any {
    return {
      ...extraProperties(value, ["error", "ok", "repositoryCount", "truncated"]),
      error:
        value.error != null
          ? ImageSourceErrorSerializer.serialize(value.error)
          : value.error,
      ok: value.ok,
      repository_count: value.repositoryCount,
      truncated: value.truncated,
    };
  },
};
