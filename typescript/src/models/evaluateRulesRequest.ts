// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type EvaluateRulesRequestChangeVariant,
  EvaluateRulesRequestChangeVariantSerializer,
} from "./evaluateRulesRequestChangeVariant.js";
import {
  type EvaluateRulesRequestDraftVariant,
  EvaluateRulesRequestDraftVariantSerializer,
} from "./evaluateRulesRequestDraftVariant.js";

export interface EvaluateRulesRequestDraft extends EvaluateRulesRequestDraftVariant {
  from: "draft";
}
export interface EvaluateRulesRequestChange extends EvaluateRulesRequestChangeVariant {
  from: "change";
}

/** The version to evaluate: a draft of the creation flow (a version card), or a Change. */
export type EvaluateRulesRequest = EvaluateRulesRequestDraft | EvaluateRulesRequestChange;

/** Converts `EvaluateRulesRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const EvaluateRulesRequestSerializer = {
  parse(json: any, path = "$"): EvaluateRulesRequest {
    decodeObject(json, path);
    switch (json["from"]) {
      case "draft":
        return {
          ...EvaluateRulesRequestDraftVariantSerializer.parse(json, path),
          from: "draft",
        };
      case "change":
        return {
          ...EvaluateRulesRequestChangeVariantSerializer.parse(json, path),
          from: "change",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: EvaluateRulesRequest): any {
    switch (value.from) {
      case "draft":
        return {
          ...EvaluateRulesRequestDraftVariantSerializer.serialize(value),
          from: "draft",
        };
      case "change":
        return {
          ...EvaluateRulesRequestChangeVariantSerializer.serialize(value),
          from: "change",
        };
      default:
        return value;
    }
  },
};
