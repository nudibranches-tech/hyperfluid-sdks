// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): ClassificationStatsResponse {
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
      aiClassifiedCount: json["ai_classified_count"],
      classifiedCount: json["classified_count"],
      confidentialCount: json["confidential_count"],
      financialCount: json["financial_count"],
      internalCount: json["internal_count"],
      legalCount: json["legal_count"],
      manualClassifiedCount: json["manual_classified_count"],
      pciCount: json["pci_count"],
      phiCount: json["phi_count"],
      piiCount: json["pii_count"],
      publicCount: json["public_count"],
      restrictedCount: json["restricted_count"],
      totalTables: json["total_tables"],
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
