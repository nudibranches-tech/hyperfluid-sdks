// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** Response for classification statistics. */
export interface ClassificationStatsResponse {
  aiClassifiedCount: number;
  classifiedCount: number;
  confidentialCount: number;
  financialCount: number;
  internalCount: number;
  legalCount: number;
  manualClassifiedCount: number;
  pciCount: number;
  phiCount: number;
  piiCount: number;
  publicCount: number;
  restrictedCount: number;
  totalTables: number;
}

/** Converts `ClassificationStatsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ClassificationStatsResponseSerializer = {
  parse(json: any, path = "$"): ClassificationStatsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "ai_classified_count",
        "classified_count",
        "confidential_count",
        "financial_count",
        "internal_count",
        "legal_count",
        "manual_classified_count",
        "pci_count",
        "phi_count",
        "pii_count",
        "public_count",
        "restricted_count",
        "total_tables",
      ]),
      aiClassifiedCount: decodeInteger(
        json["ai_classified_count"],
        path,
        "ai_classified_count"
      ),
      classifiedCount: decodeInteger(json["classified_count"], path, "classified_count"),
      confidentialCount: decodeInteger(
        json["confidential_count"],
        path,
        "confidential_count"
      ),
      financialCount: decodeInteger(json["financial_count"], path, "financial_count"),
      internalCount: decodeInteger(json["internal_count"], path, "internal_count"),
      legalCount: decodeInteger(json["legal_count"], path, "legal_count"),
      manualClassifiedCount: decodeInteger(
        json["manual_classified_count"],
        path,
        "manual_classified_count"
      ),
      pciCount: decodeInteger(json["pci_count"], path, "pci_count"),
      phiCount: decodeInteger(json["phi_count"], path, "phi_count"),
      piiCount: decodeInteger(json["pii_count"], path, "pii_count"),
      publicCount: decodeInteger(json["public_count"], path, "public_count"),
      restrictedCount: decodeInteger(json["restricted_count"], path, "restricted_count"),
      totalTables: decodeInteger(json["total_tables"], path, "total_tables"),
    };
  },

  serialize(value: ClassificationStatsResponse): any {
    return {
      ...extraProperties(value, [
        "aiClassifiedCount",
        "classifiedCount",
        "confidentialCount",
        "financialCount",
        "internalCount",
        "legalCount",
        "manualClassifiedCount",
        "pciCount",
        "phiCount",
        "piiCount",
        "publicCount",
        "restrictedCount",
        "totalTables",
      ]),
      ai_classified_count: value.aiClassifiedCount,
      classified_count: value.classifiedCount,
      confidential_count: value.confidentialCount,
      financial_count: value.financialCount,
      internal_count: value.internalCount,
      legal_count: value.legalCount,
      manual_classified_count: value.manualClassifiedCount,
      pci_count: value.pciCount,
      phi_count: value.phiCount,
      pii_count: value.piiCount,
      public_count: value.publicCount,
      restricted_count: value.restrictedCount,
      total_tables: value.totalTables,
    };
  },
};
