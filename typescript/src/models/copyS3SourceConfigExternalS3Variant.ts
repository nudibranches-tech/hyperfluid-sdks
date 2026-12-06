// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import { type ExternalS3Bucket, ExternalS3BucketSerializer } from "./externalS3Bucket.js";
/**
 * A bucket on an S3-compatible server outside this environment, reached
 * with a key the caller stored as a `json` secret.
 */
export interface CopyS3SourceConfigExternalS3Variant extends ExternalS3Bucket {
  /** Optional prefix to filter source files (stripped during copy) */
  sourcePrefix?: string | null | undefined;
  type: "external_s3";
}

/** Converts `CopyS3SourceConfigExternalS3Variant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CopyS3SourceConfigExternalS3VariantSerializer = {
  parse(json: any, path = "$"): CopyS3SourceConfigExternalS3Variant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "source_prefix",
        "type",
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
      sourcePrefix:
        json["source_prefix"] != null
          ? decodeString(json["source_prefix"], path, "source_prefix")
          : json["source_prefix"],
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "external_s3")
          : "external_s3",
    };
  },

  serialize(value: CopyS3SourceConfigExternalS3Variant): any {
    return {
      ...extraProperties(value, [
        "sourcePrefix",
        "type",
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
      source_prefix: value.sourcePrefix,
      type: value.type ?? "external_s3",
    };
  },
};
