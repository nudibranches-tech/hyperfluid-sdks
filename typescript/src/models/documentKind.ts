// this file is @generated
import { decodeString } from "../decode.js";
/** `red_team_run_documents.kind`. */
export const DocumentKind = {
  Report: "report",
  FindingsDetail: "findings_detail",
  NeedsValidation: "needs_validation",
  Architecture: "architecture",
  FindingsRaw: "findings_raw",
  CoverageLedgerRaw: "coverage_ledger_raw",
  RunMetadataRaw: "run_metadata_raw",
} as const;
export type DocumentKind = (typeof DocumentKind)[keyof typeof DocumentKind];

/** Converts `DocumentKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const DocumentKindSerializer = {
  parse(json: any, path = "$"): DocumentKind {
    return decodeString(json, path) as DocumentKind;
  },

  serialize(value: DocumentKind | (string & {})): any {
    return value;
  },
};
