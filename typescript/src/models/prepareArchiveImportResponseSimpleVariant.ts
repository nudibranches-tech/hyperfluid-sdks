// this file is @generated
import { extraProperties } from "../json.js";
/** Simple single PUT upload for files below the multipart threshold. */
export interface PrepareArchiveImportResponseSimpleVariant {
  filePath: string;
  uploadType: "simple";
  uploadUrl: string;
}

/** Converts `PrepareArchiveImportResponseSimpleVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const PrepareArchiveImportResponseSimpleVariantSerializer = {
  parse(json: any): PrepareArchiveImportResponseSimpleVariant {
    return {
      ...extraProperties(json, ["file_path", "upload_type", "upload_url"]),
      filePath: json["file_path"],
      uploadType: json["upload_type"] ?? "simple",
      uploadUrl: json["upload_url"],
    };
  },

  serialize(value: PrepareArchiveImportResponseSimpleVariant): any {
    return {
      ...extraProperties(value, ["filePath", "uploadType", "uploadUrl"]),
      file_path: value.filePath,
      upload_type: value.uploadType ?? "simple",
      upload_url: value.uploadUrl,
    };
  },
};
