// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type CopyS3SourceConfigDataContainerVariant,
  CopyS3SourceConfigDataContainerVariantSerializer,
} from "./copyS3SourceConfigDataContainerVariant.js";
import {
  type CopyS3SourceConfigExternalS3Variant,
  CopyS3SourceConfigExternalS3VariantSerializer,
} from "./copyS3SourceConfigExternalS3Variant.js";
import {
  type CopyS3SourceConfigHarborBucketVariant,
  CopyS3SourceConfigHarborBucketVariantSerializer,
} from "./copyS3SourceConfigHarborBucketVariant.js";

export interface CopyS3SourceConfigDataContainer
  extends CopyS3SourceConfigDataContainerVariant {
  type: "data_container";
}
export interface CopyS3SourceConfigHarborBucket
  extends CopyS3SourceConfigHarborBucketVariant {
  type: "harbor_bucket";
}
export interface CopyS3SourceConfigExternalS3
  extends CopyS3SourceConfigExternalS3Variant {
  type: "external_s3";
}

/**
 * S3 source configuration for S3-to-S3 copy.
 *
 * Two variants are accepted:
 *
 * * **`DataContainer`** (legacy) — a `DataContainerBucket` UUID from Postgres.
 *   Behaves identically to `FileSorterSourceConfig::DataContainer`.
 *
 * * **`HarborBucket`** (ADR-0008) — an `HFBucket` CRD name under a Harbor UUID.
 *   The bucket must exist and be Ready. No legacy fallback.
 */
export type CopyS3SourceConfig =
  | CopyS3SourceConfigDataContainer
  | CopyS3SourceConfigHarborBucket
  | CopyS3SourceConfigExternalS3;

/** Converts `CopyS3SourceConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const CopyS3SourceConfigSerializer = {
  parse(json: any, path = "$"): CopyS3SourceConfig {
    decodeObject(json, path);
    switch (json["type"]) {
      case "data_container":
        return {
          ...CopyS3SourceConfigDataContainerVariantSerializer.parse(json, path),
          type: "data_container",
        };
      case "harbor_bucket":
        return {
          ...CopyS3SourceConfigHarborBucketVariantSerializer.parse(json, path),
          type: "harbor_bucket",
        };
      case "external_s3":
        return {
          ...CopyS3SourceConfigExternalS3VariantSerializer.parse(json, path),
          type: "external_s3",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: CopyS3SourceConfig): any {
    switch (value.type) {
      case "data_container":
        return {
          ...CopyS3SourceConfigDataContainerVariantSerializer.serialize(value),
          type: "data_container",
        };
      case "harbor_bucket":
        return {
          ...CopyS3SourceConfigHarborBucketVariantSerializer.serialize(value),
          type: "harbor_bucket",
        };
      case "external_s3":
        return {
          ...CopyS3SourceConfigExternalS3VariantSerializer.serialize(value),
          type: "external_s3",
        };
      default:
        return value;
    }
  },
};
