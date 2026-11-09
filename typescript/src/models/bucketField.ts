// this file is @generated
import { decodeString } from "../decode.js";
/** Which fact about a bucket an environment variable receives. */
export const BucketField = {
  Endpoint: "endpoint",
  EndpointHost: "endpointHost",
  UseTls: "useTls",
  Bucket: "bucket",
  AccessKeyId: "accessKeyId",
  SecretAccessKey: "secretAccessKey",
  Region: "region",
} as const;
export type BucketField = (typeof BucketField)[keyof typeof BucketField];

/** Converts `BucketField` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketFieldSerializer = {
  parse(json: any, path = "$"): BucketField {
    return decodeString(json, path) as BucketField;
  },

  serialize(value: BucketField | (string & {})): any {
    return value;
  },
};
