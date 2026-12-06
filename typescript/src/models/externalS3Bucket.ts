// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type SecretRef, SecretRefSerializer } from "./secretRef.js";
/**
 * A bucket on an S3-compatible server outside this environment.
 *
 * Shared by every bucket enum's `ExternalS3` variant and flattened into it, so
 * the wire shape is one flat object whose prefix field keeps the name its enum
 * already uses. The access key is never carried here: `credentials_secret`
 * names a `json` secret of the pipeline's own organization holding
 * `{"access_key_id": "...", "secret_access_key": "..."}`, which the operator
 * resolves at reconcile time.
 */
export interface ExternalS3Bucket {
  /** Bucket name on the external server. */
  bucketName: string;
  credentialsSecret: SecretRef;
  /**
   * Base URL of the S3 API, for example `https://s3.example.com`. `https`
   * only unless the console allows insecure endpoints; never a host inside
   * the cluster, a loopback or a link-local address.
   */
  endpoint: string;
  /**
   * Address the bucket as `endpoint/bucket` instead of `bucket.endpoint`.
   * Defaults to `true`.
   */
  pathStyle?: boolean | null | undefined;
  /** SigV4 signing region. Defaults to `us-east-1`. */
  region?: string | null | undefined;
}

/** Converts `ExternalS3Bucket` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExternalS3BucketSerializer = {
  parse(json: any, path = "$"): ExternalS3Bucket {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket_name",
        "credentials_secret",
        "endpoint",
        "path_style",
        "region",
      ]),
      bucketName: decodeString(json["bucket_name"], path, "bucket_name"),
      credentialsSecret: SecretRefSerializer.parse(
        json["credentials_secret"],
        decodePath(path, "credentials_secret")
      ),
      endpoint: decodeString(json["endpoint"], path, "endpoint"),
      pathStyle:
        json["path_style"] != null
          ? decodeBoolean(json["path_style"], path, "path_style")
          : json["path_style"],
      region:
        json["region"] != null
          ? decodeString(json["region"], path, "region")
          : json["region"],
    };
  },

  serialize(value: ExternalS3Bucket): any {
    return {
      ...extraProperties(value, [
        "bucketName",
        "credentialsSecret",
        "endpoint",
        "pathStyle",
        "region",
      ]),
      bucket_name: value.bucketName,
      credentials_secret: SecretRefSerializer.serialize(value.credentialsSecret),
      endpoint: value.endpoint,
      path_style: value.pathStyle,
      region: value.region,
    };
  },
};
