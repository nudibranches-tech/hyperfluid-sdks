// this file is @generated
import { decodeString } from "../decode.js";
/** Extraction step type for the GDrive connector */
export const GDriveExtractionType = {
  Omnifeed: "omnifeed",
  Pdfeed: "pdfeed",
} as const;
export type GDriveExtractionType =
  (typeof GDriveExtractionType)[keyof typeof GDriveExtractionType];

/** Converts `GDriveExtractionType` values from (`parse`) and to (`serialize`) their JSON form. */
export const GDriveExtractionTypeSerializer = {
  parse(json: any, path = "$"): GDriveExtractionType {
    return decodeString(json, path) as GDriveExtractionType;
  },

  serialize(value: GDriveExtractionType | (string & {})): any {
    return value;
  },
};
