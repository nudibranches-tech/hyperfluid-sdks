// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type EncryptionAtRest, EncryptionAtRestSerializer } from "./encryptionAtRest.js";
import {
  type OptionAvailability,
  OptionAvailabilitySerializer,
} from "./optionAvailability.js";
/**
 * What the create page may offer on a bucket of one zone, decided by the
 * same gates as the REST create and the bucket doors.
 */
export interface ZoneBucketOptions {
  encryptionAtRest: EncryptionAtRest | (string & {});
  lifecycle: OptionAvailability;
  /**
   * Transition targets the zone offers: its reported storage classes minus
   * `STANDARD`. Empty: the editor hides transitions.
   */
  lifecycleTransitionClasses: string[];
  objectLock: OptionAvailability;
  tags: OptionAvailability;
  versioning: OptionAvailability;
}

/** Converts `ZoneBucketOptions` values from (`parse`) and to (`serialize`) their JSON form. */
export const ZoneBucketOptionsSerializer = {
  parse(json: any, path = "$"): ZoneBucketOptions {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "encryption_at_rest",
        "lifecycle",
        "lifecycle_transition_classes",
        "object_lock",
        "tags",
        "versioning",
      ]),
      encryptionAtRest: EncryptionAtRestSerializer.parse(
        json["encryption_at_rest"],
        decodePath(path, "encryption_at_rest")
      ),
      lifecycle: OptionAvailabilitySerializer.parse(
        json["lifecycle"],
        decodePath(path, "lifecycle")
      ),
      lifecycleTransitionClasses: decodeList(
        json["lifecycle_transition_classes"],
        path,
        "lifecycle_transition_classes",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      objectLock: OptionAvailabilitySerializer.parse(
        json["object_lock"],
        decodePath(path, "object_lock")
      ),
      tags: OptionAvailabilitySerializer.parse(json["tags"], decodePath(path, "tags")),
      versioning: OptionAvailabilitySerializer.parse(
        json["versioning"],
        decodePath(path, "versioning")
      ),
    };
  },

  serialize(value: ZoneBucketOptions): any {
    return {
      ...extraProperties(value, [
        "encryptionAtRest",
        "lifecycle",
        "lifecycleTransitionClasses",
        "objectLock",
        "tags",
        "versioning",
      ]),
      encryption_at_rest: EncryptionAtRestSerializer.serialize(value.encryptionAtRest),
      lifecycle: OptionAvailabilitySerializer.serialize(value.lifecycle),
      lifecycle_transition_classes: value.lifecycleTransitionClasses,
      object_lock: OptionAvailabilitySerializer.serialize(value.objectLock),
      tags: OptionAvailabilitySerializer.serialize(value.tags),
      versioning: OptionAvailabilitySerializer.serialize(value.versioning),
    };
  },
};
