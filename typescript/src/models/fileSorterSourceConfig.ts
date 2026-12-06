// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type FileSorterSourceConfigDataContainerVariant,
  FileSorterSourceConfigDataContainerVariantSerializer,
} from "./fileSorterSourceConfigDataContainerVariant.js";
import {
  type FileSorterSourceConfigExternalS3Variant,
  FileSorterSourceConfigExternalS3VariantSerializer,
} from "./fileSorterSourceConfigExternalS3Variant.js";
import {
  type FileSorterSourceConfigHarborBucketVariant,
  FileSorterSourceConfigHarborBucketVariantSerializer,
} from "./fileSorterSourceConfigHarborBucketVariant.js";

export interface FileSorterSourceConfigDataContainer
  extends FileSorterSourceConfigDataContainerVariant {
  type: "data_container";
}
export interface FileSorterSourceConfigHarborBucket
  extends FileSorterSourceConfigHarborBucketVariant {
  type: "harbor_bucket";
}
export interface FileSorterSourceConfigExternalS3
  extends FileSorterSourceConfigExternalS3Variant {
  type: "external_s3";
}

/**
 * FileSorter source configuration (S3 bucket for unsorted files).
 *
 * Two variants are accepted:
 *
 * * **`DataContainer`** (legacy) — a `DataContainerBucket` UUID from Postgres.
 *   The DataDock that owns the container is resolved automatically, and the
 *   shared-RGW path is attempted first with a fallback to the legacy per-DataDock
 *   Vault credentials.
 *
 * * **`HarborBucket`** (ADR-0008) — an `HFBucket` CRD name under a Harbor UUID.
 *   The bucket must exist and be Ready in the cluster. **No legacy fallback** —
 *   if the Harbor has no `HarborStorageBinding` pointing at a Ready `OrgStorage`,
 *   the request fails immediately with a clear error.
 */
export type FileSorterSourceConfig =
  | FileSorterSourceConfigDataContainer
  | FileSorterSourceConfigHarborBucket
  | FileSorterSourceConfigExternalS3;

/** Converts `FileSorterSourceConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileSorterSourceConfigSerializer = {
  parse(json: any, path = "$"): FileSorterSourceConfig {
    decodeObject(json, path);
    switch (json["type"]) {
      case "data_container":
        return {
          ...FileSorterSourceConfigDataContainerVariantSerializer.parse(json, path),
          type: "data_container",
        };
      case "harbor_bucket":
        return {
          ...FileSorterSourceConfigHarborBucketVariantSerializer.parse(json, path),
          type: "harbor_bucket",
        };
      case "external_s3":
        return {
          ...FileSorterSourceConfigExternalS3VariantSerializer.parse(json, path),
          type: "external_s3",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: FileSorterSourceConfig): any {
    switch (value.type) {
      case "data_container":
        return {
          ...FileSorterSourceConfigDataContainerVariantSerializer.serialize(value),
          type: "data_container",
        };
      case "harbor_bucket":
        return {
          ...FileSorterSourceConfigHarborBucketVariantSerializer.serialize(value),
          type: "harbor_bucket",
        };
      case "external_s3":
        return {
          ...FileSorterSourceConfigExternalS3VariantSerializer.serialize(value),
          type: "external_s3",
        };
      default:
        return value;
    }
  },
};
