// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What Hyperfluid does about encryption at rest on a zone's new buckets. It
 * says what the platform adds, never what the disks do.
 */
export const EncryptionAtRest = {
  PlatformSseS3: "platform_sse_s3",
  NotAddedByPlatform: "not_added_by_platform",
  ProviderManaged: "provider_managed",
} as const;
export type EncryptionAtRest = (typeof EncryptionAtRest)[keyof typeof EncryptionAtRest];

/** Converts `EncryptionAtRest` values from (`parse`) and to (`serialize`) their JSON form. */
export const EncryptionAtRestSerializer = {
  parse(json: any, path = "$"): EncryptionAtRest {
    return decodeString(json, path) as EncryptionAtRest;
  },

  serialize(value: EncryptionAtRest | (string & {})): any {
    return value;
  },
};
