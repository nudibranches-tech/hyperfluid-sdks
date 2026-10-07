// this file is @generated
import { extraProperties } from "../json.js";
import {
  type TestImagePullFailureReason,
  TestImagePullFailureReasonSerializer,
} from "./testImagePullFailureReason.js";

export interface TestImagePullFailure {
  /** Stable identifier the frontend can branch on. */
  code: string;
  /** Human-readable detail, mostly for surfacing in the UI. */
  message: string;
  reason: TestImagePullFailureReason;
  /** Registry host the request was made against. */
  registry: string;
  /** Repository portion of the reference. */
  repository: string;
  /** Tag (or digest) portion of the reference. */
  tag: string;
}

/** Converts `TestImagePullFailure` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestImagePullFailureSerializer = {
  parse(json: any): TestImagePullFailure {
    return {
      ...extraProperties(json, [
        "code",
        "message",
        "reason",
        "registry",
        "repository",
        "tag",
      ]),
      code: json["code"],
      message: json["message"],
      reason: TestImagePullFailureReasonSerializer.parse(json["reason"]),
      registry: json["registry"],
      repository: json["repository"],
      tag: json["tag"],
    };
  },

  serialize(value: TestImagePullFailure): any {
    return {
      ...extraProperties(value, [
        "code",
        "message",
        "reason",
        "registry",
        "repository",
        "tag",
      ]),
      code: value.code,
      message: value.message,
      reason: TestImagePullFailureReasonSerializer.serialize(value.reason),
      registry: value.registry,
      repository: value.repository,
      tag: value.tag,
    };
  },
};
