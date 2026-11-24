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
import {
  type BucketOptionUnavailable,
  BucketOptionUnavailableSerializer,
} from "./bucketOptionUnavailable.js";
import {
  type LifecycleRuleInput,
  LifecycleRuleInputSerializer,
} from "./lifecycleRuleInput.js";
/** A bucket's lifecycle rules, the platform's own abort rule hidden. */
export interface BucketLifecycleResponse {
  /** Whether the rules can be changed on this bucket. */
  available: boolean;
  /**
   * The backend does not hold `rules` yet: they are being applied, or
   * the storage refused them.
   */
  pending: boolean;
  /**
   * Hyperfluid aborts unfinished uploads after this many days on every
   * bucket; a user rule cannot ask for longer.
   */
  platformAbortIncompleteMultipartDays: number;
  /**
   * The rules asked for, when Hyperfluid manages the bucket's lifecycle:
   * held by the backend, still being applied, or refused (`pending` says
   * whether the backend holds them; the bucket's `config_applied` tells a
   * refusal). On a bucket whose rules were set outside Hyperfluid, the
   * rules the backend holds.
   */
  rules: LifecycleRuleInput[];
  /**
   * The storage classes a transition may name on the bucket's zone.
   * Empty: the zone offers no transition.
   */
  transitionClasses: string[];
  /**
   * The minimum object size a transition applies to, fixed by the
   * platform.
   */
  transitionMinimumObjectSize: string;
  unavailableReason?: (BucketOptionUnavailable | (string & {})) | null | undefined;
}

/** Converts `BucketLifecycleResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketLifecycleResponseSerializer = {
  parse(json: any, path = "$"): BucketLifecycleResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "available",
        "pending",
        "platform_abort_incomplete_multipart_days",
        "rules",
        "transition_classes",
        "transition_minimum_object_size",
        "unavailable_reason",
      ]),
      available: decodeBoolean(json["available"], path, "available"),
      pending: decodeBoolean(json["pending"], path, "pending"),
      platformAbortIncompleteMultipartDays: decodeInteger(
        json["platform_abort_incomplete_multipart_days"],
        path,
        "platform_abort_incomplete_multipart_days"
      ),
      rules: decodeList(json["rules"], path, "rules", (item: any, p: string, i: number) =>
        LifecycleRuleInputSerializer.parse(item, decodePath(p, i))
      ),
      transitionClasses: decodeList(
        json["transition_classes"],
        path,
        "transition_classes",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      transitionMinimumObjectSize: decodeString(
        json["transition_minimum_object_size"],
        path,
        "transition_minimum_object_size"
      ),
      unavailableReason:
        json["unavailable_reason"] != null
          ? BucketOptionUnavailableSerializer.parse(
              json["unavailable_reason"],
              decodePath(path, "unavailable_reason")
            )
          : json["unavailable_reason"],
    };
  },

  serialize(value: BucketLifecycleResponse): any {
    return {
      ...extraProperties(value, [
        "available",
        "pending",
        "platformAbortIncompleteMultipartDays",
        "rules",
        "transitionClasses",
        "transitionMinimumObjectSize",
        "unavailableReason",
      ]),
      available: value.available,
      pending: value.pending,
      platform_abort_incomplete_multipart_days:
        value.platformAbortIncompleteMultipartDays,
      rules: value.rules.map((item: any) => LifecycleRuleInputSerializer.serialize(item)),
      transition_classes: value.transitionClasses,
      transition_minimum_object_size: value.transitionMinimumObjectSize,
      unavailable_reason:
        value.unavailableReason != null
          ? BucketOptionUnavailableSerializer.serialize(value.unavailableReason)
          : value.unavailableReason,
    };
  },
};
