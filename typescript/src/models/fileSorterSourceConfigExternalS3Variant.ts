// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import { type ExternalS3Bucket, ExternalS3BucketSerializer } from "./externalS3Bucket.js";
/**
 * A bucket on an S3-compatible server outside this environment, reached
 * with a key the caller stored as a `json` secret.
 */
export interface FileSorterSourceConfigExternalS3Variant extends ExternalS3Bucket {
  /** Optional folder prefix within the bucket */
  folderPrefix?: string | null | undefined;
  type: "external_s3";
}

/** Converts `FileSorterSourceConfigExternalS3Variant` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileSorterSourceConfigExternalS3VariantSerializer = {
  parse(json: any, path = "$"): FileSorterSourceConfigExternalS3Variant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "folder_prefix",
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
      folderPrefix:
        json["folder_prefix"] != null
          ? decodeString(json["folder_prefix"], path, "folder_prefix")
          : json["folder_prefix"],
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "external_s3")
          : "external_s3",
    };
  },

  serialize(value: FileSorterSourceConfigExternalS3Variant): any {
    return {
      ...extraProperties(value, [
        "folderPrefix",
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
      folder_prefix: value.folderPrefix,
      type: value.type ?? "external_s3",
    };
  },
};
