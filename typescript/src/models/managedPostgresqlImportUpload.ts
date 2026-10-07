// this file is @generated
import {
  type ManagedPostgresqlImportUploadMultipartVariant,
  ManagedPostgresqlImportUploadMultipartVariantSerializer,
} from "./managedPostgresqlImportUploadMultipartVariant.js";
import {
  type ManagedPostgresqlImportUploadSimpleVariant,
  ManagedPostgresqlImportUploadSimpleVariantSerializer,
} from "./managedPostgresqlImportUploadSimpleVariant.js";

export interface ManagedPostgresqlImportUploadSimple
  extends ManagedPostgresqlImportUploadSimpleVariant {
  uploadType: "simple";
}
export interface ManagedPostgresqlImportUploadMultipart
  extends ManagedPostgresqlImportUploadMultipartVariant {
  uploadType: "multipart";
}

/** How the browser uploads the file. */
export type ManagedPostgresqlImportUpload =
  | ManagedPostgresqlImportUploadSimple
  | ManagedPostgresqlImportUploadMultipart;

/** Converts `ManagedPostgresqlImportUpload` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlImportUploadSerializer = {
  parse(json: any): ManagedPostgresqlImportUpload {
    switch (json["upload_type"]) {
      case "simple":
        return {
          ...ManagedPostgresqlImportUploadSimpleVariantSerializer.parse(json),
          uploadType: "simple",
        };
      case "multipart":
        return {
          ...ManagedPostgresqlImportUploadMultipartVariantSerializer.parse(json),
          uploadType: "multipart",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: ManagedPostgresqlImportUpload): any {
    switch (value.uploadType) {
      case "simple":
        return {
          ...ManagedPostgresqlImportUploadSimpleVariantSerializer.serialize(value),
          upload_type: "simple",
        };
      case "multipart":
        return {
          ...ManagedPostgresqlImportUploadMultipartVariantSerializer.serialize(value),
          upload_type: "multipart",
        };
      default:
        return value;
    }
  },
};
