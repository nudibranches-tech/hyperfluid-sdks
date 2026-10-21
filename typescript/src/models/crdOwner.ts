// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type CrdOwnerGitopsVariant,
  CrdOwnerGitopsVariantSerializer,
} from "./crdOwnerGitopsVariant.js";
import {
  type CrdOwnerPipelineVariant,
  CrdOwnerPipelineVariantSerializer,
} from "./crdOwnerPipelineVariant.js";
import {
  type CrdOwnerUiVariant,
  CrdOwnerUiVariantSerializer,
} from "./crdOwnerUiVariant.js";
import {
  type CrdOwnerUnknownVariant,
  CrdOwnerUnknownVariantSerializer,
} from "./crdOwnerUnknownVariant.js";

export interface CrdOwnerUi extends CrdOwnerUiVariant {
  kind: "ui";
}
export interface CrdOwnerPipeline extends CrdOwnerPipelineVariant {
  kind: "pipeline";
}
export interface CrdOwnerGitops extends CrdOwnerGitopsVariant {
  kind: "gitops";
}
export interface CrdOwnerUnknown extends CrdOwnerUnknownVariant {
  kind: "unknown";
}

/**
 * Who "owns" a CRD from the console's point of view — derived purely
 * from metadata markers, never from the CRD's spec. Useful to explain to
 * the user what will happen when they delete it.
 */
export type CrdOwner = CrdOwnerUi | CrdOwnerPipeline | CrdOwnerGitops | CrdOwnerUnknown;

/** Converts `CrdOwner` values from (`parse`) and to (`serialize`) their JSON form. */
export const CrdOwnerSerializer = {
  parse(json: any, path = "$"): CrdOwner {
    decodeObject(json, path);
    switch (json["kind"]) {
      case "ui":
        return {
          ...CrdOwnerUiVariantSerializer.parse(json, path),
          kind: "ui",
        };
      case "pipeline":
        return {
          ...CrdOwnerPipelineVariantSerializer.parse(json, path),
          kind: "pipeline",
        };
      case "gitops":
        return {
          ...CrdOwnerGitopsVariantSerializer.parse(json, path),
          kind: "gitops",
        };
      case "unknown":
        return {
          ...CrdOwnerUnknownVariantSerializer.parse(json, path),
          kind: "unknown",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: CrdOwner): any {
    switch (value.kind) {
      case "ui":
        return {
          ...CrdOwnerUiVariantSerializer.serialize(value),
          kind: "ui",
        };
      case "pipeline":
        return {
          ...CrdOwnerPipelineVariantSerializer.serialize(value),
          kind: "pipeline",
        };
      case "gitops":
        return {
          ...CrdOwnerGitopsVariantSerializer.serialize(value),
          kind: "gitops",
        };
      case "unknown":
        return {
          ...CrdOwnerUnknownVariantSerializer.serialize(value),
          kind: "unknown",
        };
      default:
        return value;
    }
  },
};
