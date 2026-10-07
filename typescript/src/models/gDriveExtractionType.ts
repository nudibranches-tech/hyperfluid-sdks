// this file is @generated
/** Extraction step type for the GDrive connector */
export const GDriveExtractionType = {
  Omnifeed: "omnifeed",
  Pdfeed: "pdfeed",
} as const;
export type GDriveExtractionType =
  | (typeof GDriveExtractionType)[keyof typeof GDriveExtractionType]
  | (string & {});

/** Converts `GDriveExtractionType` values from (`parse`) and to (`serialize`) their JSON form. */
export const GDriveExtractionTypeSerializer = {
  parse(json: any): GDriveExtractionType {
    return json;
  },

  serialize(value: GDriveExtractionType): any {
    return value;
  },
};
