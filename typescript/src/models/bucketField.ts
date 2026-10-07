// this file is @generated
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
export type BucketField = (typeof BucketField)[keyof typeof BucketField] | (string & {});

/** Converts `BucketField` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketFieldSerializer = {
  parse(json: any): BucketField {
    return json;
  },

  serialize(value: BucketField): any {
    return value;
  },
};
