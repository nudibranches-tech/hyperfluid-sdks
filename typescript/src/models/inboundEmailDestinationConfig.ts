// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type InboundEmailDestinationConfigDataContainerVariant,
  InboundEmailDestinationConfigDataContainerVariantSerializer,
} from "./inboundEmailDestinationConfigDataContainerVariant.js";
import {
  type InboundEmailDestinationConfigExternalS3Variant,
  InboundEmailDestinationConfigExternalS3VariantSerializer,
} from "./inboundEmailDestinationConfigExternalS3Variant.js";
import {
  type InboundEmailDestinationConfigHarborBucketVariant,
  InboundEmailDestinationConfigHarborBucketVariantSerializer,
} from "./inboundEmailDestinationConfigHarborBucketVariant.js";

export interface InboundEmailDestinationConfigDataContainer
  extends InboundEmailDestinationConfigDataContainerVariant {
  type: "data_container";
}
export interface InboundEmailDestinationConfigHarborBucket
  extends InboundEmailDestinationConfigHarborBucketVariant {
  type: "harbor_bucket";
}
export interface InboundEmailDestinationConfigExternalS3
  extends InboundEmailDestinationConfigExternalS3Variant {
  type: "external_s3";
}

/**
 * S3 destination for an inbound email pipeline.
 *
 * Two variants are accepted:
 *
 * * **`DataContainer`** (legacy) — a `DataContainerBucket` UUID from Postgres.
 *
 * * **`HarborBucket`** (ADR-0008) — an `HFBucket` CRD name under a Harbor UUID.
 *   The bucket must exist and be Ready. No legacy fallback.
 */
export type InboundEmailDestinationConfig =
  | InboundEmailDestinationConfigDataContainer
  | InboundEmailDestinationConfigHarborBucket
  | InboundEmailDestinationConfigExternalS3;

/** Converts `InboundEmailDestinationConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const InboundEmailDestinationConfigSerializer = {
  parse(json: any, path = "$"): InboundEmailDestinationConfig {
    decodeObject(json, path);
    switch (json["type"]) {
      case "data_container":
        return {
          ...InboundEmailDestinationConfigDataContainerVariantSerializer.parse(
            json,
            path
          ),
          type: "data_container",
        };
      case "harbor_bucket":
        return {
          ...InboundEmailDestinationConfigHarborBucketVariantSerializer.parse(json, path),
          type: "harbor_bucket",
        };
      case "external_s3":
        return {
          ...InboundEmailDestinationConfigExternalS3VariantSerializer.parse(json, path),
          type: "external_s3",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: InboundEmailDestinationConfig): any {
    switch (value.type) {
      case "data_container":
        return {
          ...InboundEmailDestinationConfigDataContainerVariantSerializer.serialize(value),
          type: "data_container",
        };
      case "harbor_bucket":
        return {
          ...InboundEmailDestinationConfigHarborBucketVariantSerializer.serialize(value),
          type: "harbor_bucket",
        };
      case "external_s3":
        return {
          ...InboundEmailDestinationConfigExternalS3VariantSerializer.serialize(value),
          type: "external_s3",
        };
      default:
        return value;
    }
  },
};
