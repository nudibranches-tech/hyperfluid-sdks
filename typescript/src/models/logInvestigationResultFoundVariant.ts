// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type Evidence, EvidenceSerializer } from "./evidence.js";
import {
  type InvestigationConfidence,
  InvestigationConfidenceSerializer,
} from "./investigationConfidence.js";
import { type SuggestedFix, SuggestedFixSerializer } from "./suggestedFix.js";

export interface LogInvestigationResultFoundVariant {
  /** At most 1200 characters, plain text. */
  cause: string;
  confidence: InvestigationConfidence | (string & {});
  /** 1 to 8 entries. */
  evidence: Evidence[];
  /** 0 to 4 entries. */
  fixes: SuggestedFix[];
  outcome: "found";
}

/** Converts `LogInvestigationResultFoundVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogInvestigationResultFoundVariantSerializer = {
  parse(json: any, path = "$"): LogInvestigationResultFoundVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cause", "confidence", "evidence", "fixes", "outcome"]),
      cause: decodeString(json["cause"], path, "cause"),
      confidence: InvestigationConfidenceSerializer.parse(
        json["confidence"],
        decodePath(path, "confidence")
      ),
      evidence: decodeList(
        json["evidence"],
        path,
        "evidence",
        (item: any, p: string, i: number) =>
          EvidenceSerializer.parse(item, decodePath(p, i))
      ),
      fixes: decodeList(json["fixes"], path, "fixes", (item: any, p: string, i: number) =>
        SuggestedFixSerializer.parse(item, decodePath(p, i))
      ),
      outcome:
        json["outcome"] != null
          ? (decodeString(json["outcome"], path, "outcome") as "found")
          : "found",
    };
  },

  serialize(value: LogInvestigationResultFoundVariant): any {
    return {
      ...extraProperties(value, ["cause", "confidence", "evidence", "fixes", "outcome"]),
      cause: value.cause,
      confidence: InvestigationConfidenceSerializer.serialize(value.confidence),
      evidence: value.evidence.map((item: any) => EvidenceSerializer.serialize(item)),
      fixes: value.fixes.map((item: any) => SuggestedFixSerializer.serialize(item)),
      outcome: value.outcome ?? "found",
    };
  },
};
