// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type PrepareArchiveImportResponseMultipartVariant,
  PrepareArchiveImportResponseMultipartVariantSerializer,
} from "./prepareArchiveImportResponseMultipartVariant.js";
import {
  type PrepareArchiveImportResponseSimpleVariant,
  PrepareArchiveImportResponseSimpleVariantSerializer,
} from "./prepareArchiveImportResponseSimpleVariant.js";

export interface PrepareArchiveImportResponseSimple
  extends PrepareArchiveImportResponseSimpleVariant {
  uploadType: "simple";
}
export interface PrepareArchiveImportResponseMultipart
  extends PrepareArchiveImportResponseMultipartVariant {
  uploadType: "multipart";
}

export type PrepareArchiveImportResponse =
  | PrepareArchiveImportResponseSimple
  | PrepareArchiveImportResponseMultipart;

/** Converts `PrepareArchiveImportResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const PrepareArchiveImportResponseSerializer = {
  parse(json: any, path = "$"): PrepareArchiveImportResponse {
    decodeObject(json, path);
    switch (json["upload_type"]) {
      case "simple":
        return {
          ...PrepareArchiveImportResponseSimpleVariantSerializer.parse(json, path),
          uploadType: "simple",
        };
      case "multipart":
        return {
          ...PrepareArchiveImportResponseMultipartVariantSerializer.parse(json, path),
          uploadType: "multipart",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: PrepareArchiveImportResponse): any {
    switch (value.uploadType) {
      case "simple":
        return {
          ...PrepareArchiveImportResponseSimpleVariantSerializer.serialize(value),
          upload_type: "simple",
        };
      case "multipart":
        return {
          ...PrepareArchiveImportResponseMultipartVariantSerializer.serialize(value),
          upload_type: "multipart",
        };
      default:
        return value;
    }
  },
};
