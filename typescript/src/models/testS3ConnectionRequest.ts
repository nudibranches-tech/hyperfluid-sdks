// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import { type ExternalS3Bucket, ExternalS3BucketSerializer } from "./externalS3Bucket.js";
/**
 * What a pipeline's `external_s3` block says, minus the prefix field, plus the
 * prefix the probe lists under.
 */
export interface TestS3ConnectionRequest extends ExternalS3Bucket {
  /** Prefix to list under. The probe asks for one key at most. */
  prefix?: string | null | undefined;
}

/** Converts `TestS3ConnectionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestS3ConnectionRequestSerializer = {
  parse(json: any, path = "$"): TestS3ConnectionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "prefix",
        "bucket_name",
        "credentials_secret",
        "endpoint",
        "path_style",
        "region",
      ]),
      ...pickProperties(ExternalS3BucketSerializer.parse(json, path), [
        "bucketName",
        "credentialsSecret",
        "endpoint",
        "pathStyle",
        "region",
      ]),
      prefix:
        json["prefix"] != null
          ? decodeString(json["prefix"], path, "prefix")
          : json["prefix"],
    };
  },

  serialize(value: TestS3ConnectionRequest): any {
    return {
      ...extraProperties(value, [
        "prefix",
        "bucketName",
        "credentialsSecret",
        "endpoint",
        "pathStyle",
        "region",
      ]),
      ...pickProperties(ExternalS3BucketSerializer.serialize(value), [
        "bucket_name",
        "credentials_secret",
        "endpoint",
        "path_style",
        "region",
      ]),
      prefix: value.prefix,
    };
  },
};
