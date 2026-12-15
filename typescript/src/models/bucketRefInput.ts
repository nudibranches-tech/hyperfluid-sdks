// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type BucketField, BucketFieldSerializer } from "./bucketField.js";
/**
 * An env var whose value is one fact about an `HFBucket` of the app's
 * organization, resolved by the operator at reconcile time
 * (`valueFrom: {type: Bucket}`). The bucket must exist in the organization and
 * the caller must hold the bucket permissions the reference amounts to
 * (`bucket:read`, plus object read/write for the credential fields).
 */
export interface BucketRefInput {
  /** `HFBucket` CR name in the organization namespace. */
  bucketName: string;
  /** Environment variable name (`[A-Za-z_][A-Za-z0-9_]*`). */
  envVarName: string;
  field: BucketField;
}

/** Converts `BucketRefInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketRefInputSerializer = {
  parse(json: any, path = "$"): BucketRefInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bucket_name", "env_var_name", "field"]),
      bucketName: decodeString(json["bucket_name"], path, "bucket_name"),
      envVarName: decodeString(json["env_var_name"], path, "env_var_name"),
      field: BucketFieldSerializer.parse(json["field"], decodePath(path, "field")),
    };
  },

  serialize(value: BucketRefInput): any {
    return {
      ...extraProperties(value, ["bucketName", "envVarName", "field"]),
      bucket_name: value.bucketName,
      env_var_name: value.envVarName,
      field: BucketFieldSerializer.serialize(value.field),
    };
  },
};
