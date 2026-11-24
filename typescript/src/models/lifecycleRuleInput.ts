// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AbortIncompleteMultipartUploadInput,
  AbortIncompleteMultipartUploadInputSerializer,
} from "./abortIncompleteMultipartUploadInput.js";
import {
  type LifecycleExpirationInput,
  LifecycleExpirationInputSerializer,
} from "./lifecycleExpirationInput.js";
import {
  type LifecycleFilterInput,
  LifecycleFilterInputSerializer,
} from "./lifecycleFilterInput.js";
import {
  type LifecycleRuleStatusInput,
  LifecycleRuleStatusInputSerializer,
} from "./lifecycleRuleStatusInput.js";
import {
  type LifecycleTransitionInput,
  LifecycleTransitionInputSerializer,
} from "./lifecycleTransitionInput.js";
import {
  type NoncurrentVersionExpirationInput,
  NoncurrentVersionExpirationInputSerializer,
} from "./noncurrentVersionExpirationInput.js";
import {
  type NoncurrentVersionTransitionInput,
  NoncurrentVersionTransitionInputSerializer,
} from "./noncurrentVersionTransitionInput.js";
/**
 * One lifecycle rule. Without an `id`, the console gives it one that
 * depends only on the rule.
 */
export interface LifecycleRuleInput {
  abortIncompleteMultipartUpload?: AbortIncompleteMultipartUploadInput | null | undefined;
  expiration?: LifecycleExpirationInput | null | undefined;
  filter?: LifecycleFilterInput | null | undefined;
  id?: string | null | undefined;
  noncurrentVersionExpiration?: NoncurrentVersionExpirationInput | null | undefined;
  noncurrentVersionTransitions?: NoncurrentVersionTransitionInput[] | undefined;
  status: LifecycleRuleStatusInput;
  transitions?: LifecycleTransitionInput[] | undefined;
}

/** Converts `LifecycleRuleInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const LifecycleRuleInputSerializer = {
  parse(json: any, path = "$"): LifecycleRuleInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "abort_incomplete_multipart_upload",
        "expiration",
        "filter",
        "id",
        "noncurrent_version_expiration",
        "noncurrent_version_transitions",
        "status",
        "transitions",
      ]),
      abortIncompleteMultipartUpload:
        json["abort_incomplete_multipart_upload"] != null
          ? AbortIncompleteMultipartUploadInputSerializer.parse(
              json["abort_incomplete_multipart_upload"],
              decodePath(path, "abort_incomplete_multipart_upload")
            )
          : json["abort_incomplete_multipart_upload"],
      expiration:
        json["expiration"] != null
          ? LifecycleExpirationInputSerializer.parse(
              json["expiration"],
              decodePath(path, "expiration")
            )
          : json["expiration"],
      filter:
        json["filter"] != null
          ? LifecycleFilterInputSerializer.parse(
              json["filter"],
              decodePath(path, "filter")
            )
          : json["filter"],
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      noncurrentVersionExpiration:
        json["noncurrent_version_expiration"] != null
          ? NoncurrentVersionExpirationInputSerializer.parse(
              json["noncurrent_version_expiration"],
              decodePath(path, "noncurrent_version_expiration")
            )
          : json["noncurrent_version_expiration"],
      noncurrentVersionTransitions:
        json["noncurrent_version_transitions"] != null
          ? decodeList(
              json["noncurrent_version_transitions"],
              path,
              "noncurrent_version_transitions",
              (item: any, p: string, i: number) =>
                NoncurrentVersionTransitionInputSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      status: LifecycleRuleStatusInputSerializer.parse(
        json["status"],
        decodePath(path, "status")
      ),
      transitions:
        json["transitions"] != null
          ? decodeList(
              json["transitions"],
              path,
              "transitions",
              (item: any, p: string, i: number) =>
                LifecycleTransitionInputSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
    };
  },

  serialize(value: LifecycleRuleInput): any {
    return {
      ...extraProperties(value, [
        "abortIncompleteMultipartUpload",
        "expiration",
        "filter",
        "id",
        "noncurrentVersionExpiration",
        "noncurrentVersionTransitions",
        "status",
        "transitions",
      ]),
      abort_incomplete_multipart_upload:
        value.abortIncompleteMultipartUpload != null
          ? AbortIncompleteMultipartUploadInputSerializer.serialize(
              value.abortIncompleteMultipartUpload
            )
          : value.abortIncompleteMultipartUpload,
      expiration:
        value.expiration != null
          ? LifecycleExpirationInputSerializer.serialize(value.expiration)
          : value.expiration,
      filter:
        value.filter != null
          ? LifecycleFilterInputSerializer.serialize(value.filter)
          : value.filter,
      id: value.id,
      noncurrent_version_expiration:
        value.noncurrentVersionExpiration != null
          ? NoncurrentVersionExpirationInputSerializer.serialize(
              value.noncurrentVersionExpiration
            )
          : value.noncurrentVersionExpiration,
      noncurrent_version_transitions:
        value.noncurrentVersionTransitions != null
          ? value.noncurrentVersionTransitions.map((item: any) =>
              NoncurrentVersionTransitionInputSerializer.serialize(item)
            )
          : undefined,
      status: LifecycleRuleStatusInputSerializer.serialize(value.status),
      transitions:
        value.transitions != null
          ? value.transitions.map((item: any) =>
              LifecycleTransitionInputSerializer.serialize(item)
            )
          : undefined,
    };
  },
};
