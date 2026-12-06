// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import { type ExternalS3Bucket, ExternalS3BucketSerializer } from "./externalS3Bucket.js";
/**
 * A bucket on an S3-compatible server outside this environment, reached
 * with a key the caller stored as a `json` secret.
 */
export interface CopyDestinationConfigExternalS3Variant extends ExternalS3Bucket {
  /** Optional prefix path within the destination bucket */
  destinationPrefix?: string | null | undefined;
  type: "external_s3";
}

/** Converts `CopyDestinationConfigExternalS3Variant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CopyDestinationConfigExternalS3VariantSerializer = {
  parse(json: any, path = "$"): CopyDestinationConfigExternalS3Variant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "destination_prefix",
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
      destinationPrefix:
        json["destination_prefix"] != null
          ? decodeString(json["destination_prefix"], path, "destination_prefix")
          : json["destination_prefix"],
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "external_s3")
          : "external_s3",
    };
  },

  serialize(value: CopyDestinationConfigExternalS3Variant): any {
    return {
      ...extraProperties(value, [
        "destinationPrefix",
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
      destination_prefix: value.destinationPrefix,
      type: value.type ?? "external_s3",
    };
  },
};
