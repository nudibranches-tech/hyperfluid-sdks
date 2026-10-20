// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type PipelineFieldReferenceBucketVariant,
  PipelineFieldReferenceBucketVariantSerializer,
} from "./pipelineFieldReferenceBucketVariant.js";
import {
  type PipelineFieldReferenceCredentialVariant,
  PipelineFieldReferenceCredentialVariantSerializer,
} from "./pipelineFieldReferenceCredentialVariant.js";
import {
  type PipelineFieldReferenceSharedModelVariant,
  PipelineFieldReferenceSharedModelVariantSerializer,
} from "./pipelineFieldReferenceSharedModelVariant.js";
import {
  type PipelineFieldReferenceTableVariant,
  PipelineFieldReferenceTableVariantSerializer,
} from "./pipelineFieldReferenceTableVariant.js";

export interface PipelineFieldReferenceBucket
  extends PipelineFieldReferenceBucketVariant {
  kind: "bucket";
}
export interface PipelineFieldReferenceSharedModel
  extends PipelineFieldReferenceSharedModelVariant {
  kind: "shared_model";
}
export interface PipelineFieldReferenceTable extends PipelineFieldReferenceTableVariant {
  kind: "table";
}
export interface PipelineFieldReferenceCredential
  extends PipelineFieldReferenceCredentialVariant {
  kind: "credential";
}

/**
 * The Hyperfluid resource a detail field's value refers to, so the console can
 * link to it instead of printing a dead string.
 *
 * Resolved on this side rather than by sniffing the rendered value: the console
 * would otherwise have to re-derive from a display string (`s3://bucket/prefix`,
 * `catalog.schema.table`) what is known exactly here, and would follow the
 * wrong link the first time a rendering changed.
 *
 * Every variant carries what the console's route needs, already resolved — a
 * table names its data container by id, because that is what the catalog page
 * is addressed by, even though the executor spec only ever names its catalog.
 */
export type PipelineFieldReference =
  | PipelineFieldReferenceBucket
  | PipelineFieldReferenceSharedModel
  | PipelineFieldReferenceTable
  | PipelineFieldReferenceCredential;

/** Converts `PipelineFieldReference` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineFieldReferenceSerializer = {
  parse(json: any, path = "$"): PipelineFieldReference {
    decodeObject(json, path);
    switch (json["kind"]) {
      case "bucket":
        return {
          ...PipelineFieldReferenceBucketVariantSerializer.parse(json, path),
          kind: "bucket",
        };
      case "shared_model":
        return {
          ...PipelineFieldReferenceSharedModelVariantSerializer.parse(json, path),
          kind: "shared_model",
        };
      case "table":
        return {
          ...PipelineFieldReferenceTableVariantSerializer.parse(json, path),
          kind: "table",
        };
      case "credential":
        return {
          ...PipelineFieldReferenceCredentialVariantSerializer.parse(json, path),
          kind: "credential",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: PipelineFieldReference): any {
    switch (value.kind) {
      case "bucket":
        return {
          ...PipelineFieldReferenceBucketVariantSerializer.serialize(value),
          kind: "bucket",
        };
      case "shared_model":
        return {
          ...PipelineFieldReferenceSharedModelVariantSerializer.serialize(value),
          kind: "shared_model",
        };
      case "table":
        return {
          ...PipelineFieldReferenceTableVariantSerializer.serialize(value),
          kind: "table",
        };
      case "credential":
        return {
          ...PipelineFieldReferenceCredentialVariantSerializer.serialize(value),
          kind: "credential",
        };
      default:
        return value;
    }
  },
};
