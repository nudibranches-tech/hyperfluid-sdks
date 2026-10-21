// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type TestImagePullFailure,
  TestImagePullFailureSerializer,
} from "./testImagePullFailure.js";
/**
 * Result of an interactive image-pull credential test.
 *
 * The endpoint always returns `200 OK` on a completed test — `ok` discriminates
 * between a successful manifest probe and a structured registry-side failure.
 * Surfacing failures as part of a single response shape (rather than a 4xx with
 * a different body) keeps the generated OpenAPI client typed and lets the UI
 * branch on `reason` without piggy-backing on HTTP status codes.
 */
export interface TestImagePullResponse {
  failure?: TestImagePullFailure | null | undefined;
  /**
   * `true` when the registry returned a manifest, `false` for any
   * structured pull failure (auth, not found, tag not found, network, …).
   */
  ok: boolean;
  /**
   * Manifest digest reported by the registry, e.g. `sha256:…`. Present when
   * `ok` is `true`.
   */
  resolvedDigest?: string | null | undefined;
}

/** Converts `TestImagePullResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestImagePullResponseSerializer = {
  parse(json: any, path = "$"): TestImagePullResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["failure", "ok", "resolved_digest"]),
      failure:
        json["failure"] != null
          ? TestImagePullFailureSerializer.parse(
              json["failure"],
              decodePath(path, "failure")
            )
          : json["failure"],
      ok: decodeBoolean(json["ok"], path, "ok"),
      resolvedDigest:
        json["resolved_digest"] != null
          ? decodeString(json["resolved_digest"], path, "resolved_digest")
          : json["resolved_digest"],
    };
  },

  serialize(value: TestImagePullResponse): any {
    return {
      ...extraProperties(value, ["failure", "ok", "resolvedDigest"]),
      failure:
        value.failure != null
          ? TestImagePullFailureSerializer.serialize(value.failure)
          : value.failure,
      ok: value.ok,
      resolved_digest: value.resolvedDigest,
    };
  },
};
