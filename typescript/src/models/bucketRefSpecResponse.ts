// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type BucketField, BucketFieldSerializer } from "./bucketField.js";
/**
 * An env var whose value is one fact about an `HFBucket` of the harbor,
 * resolved by the platform (`valueFrom.bucket`). Listed apart from
 * `secret_refs` so the UI never renders it as a secret-manager entry with an
 * empty name.
 */
export interface BucketRefSpecResponse {
  /** Name of the bucket in the environment's organization. */
  bucketName: string;
  envVarName: string;
  field: BucketField | (string & {});
}

/** Converts `BucketRefSpecResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketRefSpecResponseSerializer = {
  parse(json: any, path = "$"): BucketRefSpecResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bucket_name", "env_var_name", "field"]),
      bucketName: decodeString(json["bucket_name"], path, "bucket_name"),
      envVarName: decodeString(json["env_var_name"], path, "env_var_name"),
      field: BucketFieldSerializer.parse(json["field"], decodePath(path, "field")),
    };
  },

  serialize(value: BucketRefSpecResponse): any {
    return {
      ...extraProperties(value, ["bucketName", "envVarName", "field"]),
      bucket_name: value.bucketName,
      env_var_name: value.envVarName,
      field: BucketFieldSerializer.serialize(value.field),
    };
  },
};
