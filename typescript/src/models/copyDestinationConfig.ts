// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type CopyDestinationConfigDataContainerVariant,
  CopyDestinationConfigDataContainerVariantSerializer,
} from "./copyDestinationConfigDataContainerVariant.js";
import {
  type CopyDestinationConfigExternalS3Variant,
  CopyDestinationConfigExternalS3VariantSerializer,
} from "./copyDestinationConfigExternalS3Variant.js";
import {
  type CopyDestinationConfigHarborBucketVariant,
  CopyDestinationConfigHarborBucketVariantSerializer,
} from "./copyDestinationConfigHarborBucketVariant.js";

export interface CopyDestinationConfigDataContainer
  extends CopyDestinationConfigDataContainerVariant {
  type: "data_container";
}
export interface CopyDestinationConfigHarborBucket
  extends CopyDestinationConfigHarborBucketVariant {
  type: "harbor_bucket";
}
export interface CopyDestinationConfigExternalS3
  extends CopyDestinationConfigExternalS3Variant {
  type: "external_s3";
}

/** Copy pipeline destination configuration (S3 bucket). */
export type CopyDestinationConfig =
  | CopyDestinationConfigDataContainer
  | CopyDestinationConfigHarborBucket
  | CopyDestinationConfigExternalS3;

/** Converts `CopyDestinationConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const CopyDestinationConfigSerializer = {
  parse(json: any, path = "$"): CopyDestinationConfig {
    decodeObject(json, path);
    switch (json["type"]) {
      case "data_container":
        return {
          ...CopyDestinationConfigDataContainerVariantSerializer.parse(json, path),
          type: "data_container",
        };
      case "harbor_bucket":
        return {
          ...CopyDestinationConfigHarborBucketVariantSerializer.parse(json, path),
          type: "harbor_bucket",
        };
      case "external_s3":
        return {
          ...CopyDestinationConfigExternalS3VariantSerializer.parse(json, path),
          type: "external_s3",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: CopyDestinationConfig): any {
    switch (value.type) {
      case "data_container":
        return {
          ...CopyDestinationConfigDataContainerVariantSerializer.serialize(value),
          type: "data_container",
        };
      case "harbor_bucket":
        return {
          ...CopyDestinationConfigHarborBucketVariantSerializer.serialize(value),
          type: "harbor_bucket",
        };
      case "external_s3":
        return {
          ...CopyDestinationConfigExternalS3VariantSerializer.serialize(value),
          type: "external_s3",
        };
      default:
        return value;
    }
  },
};
