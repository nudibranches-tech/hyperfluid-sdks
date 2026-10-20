// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Simple single PUT upload for files below the multipart threshold. */
export interface PrepareArchiveImportResponseSimpleVariant {
  filePath: string;
  uploadType: "simple";
  uploadUrl: string;
}

/** Converts `PrepareArchiveImportResponseSimpleVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const PrepareArchiveImportResponseSimpleVariantSerializer = {
  parse(json: any, path = "$"): PrepareArchiveImportResponseSimpleVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["file_path", "upload_type", "upload_url"]),
      filePath: decodeString(json["file_path"], path, "file_path"),
      uploadType:
        json["upload_type"] != null
          ? (decodeString(json["upload_type"], path, "upload_type") as "simple")
          : "simple",
      uploadUrl: decodeString(json["upload_url"], path, "upload_url"),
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
