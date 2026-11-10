// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type VerdictEvidenceCatalogueSweepVariant,
  VerdictEvidenceCatalogueSweepVariantSerializer,
} from "./verdictEvidenceCatalogueSweepVariant.js";
import {
  type VerdictEvidenceLoopingAgentVariant,
  VerdictEvidenceLoopingAgentVariantSerializer,
} from "./verdictEvidenceLoopingAgentVariant.js";

export interface VerdictEvidenceLoopingAgent extends VerdictEvidenceLoopingAgentVariant {
  rule: "looping_agent";
}
export interface VerdictEvidenceCatalogueSweep
  extends VerdictEvidenceCatalogueSweepVariant {
  rule: "catalogue_sweep";
}

/**
 * What a detector saw. Counts, the window and query fingerprint hashes only:
 * never SQL text and never table names.
 */
export type VerdictEvidence = VerdictEvidenceLoopingAgent | VerdictEvidenceCatalogueSweep;

/** Converts `VerdictEvidence` values from (`parse`) and to (`serialize`) their JSON form. */
export const VerdictEvidenceSerializer = {
  parse(json: any, path = "$"): VerdictEvidence {
    decodeObject(json, path);
    switch (json["rule"]) {
      case "looping_agent":
        return {
          ...VerdictEvidenceLoopingAgentVariantSerializer.parse(json, path),
          rule: "looping_agent",
        };
      case "catalogue_sweep":
        return {
          ...VerdictEvidenceCatalogueSweepVariantSerializer.parse(json, path),
          rule: "catalogue_sweep",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: VerdictEvidence): any {
    switch (value.rule) {
      case "looping_agent":
        return {
          ...VerdictEvidenceLoopingAgentVariantSerializer.serialize(value),
          rule: "looping_agent",
        };
      case "catalogue_sweep":
        return {
          ...VerdictEvidenceCatalogueSweepVariantSerializer.serialize(value),
          rule: "catalogue_sweep",
        };
      default:
        return value;
    }
  },
};
