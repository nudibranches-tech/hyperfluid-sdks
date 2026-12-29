// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Simple single PUT upload for files below the multipart threshold. */
export interface PrepareArchiveImportResponseSimpleVariant {
  /** The explicit staging bucket; absent for a transit upload. */
  bucket?: string | null | undefined;
  filePath: string;
  /** The transit upload reservation `archive-import` names. */
  uploadOperationId?: string | null | undefined;
  uploadType: "simple";
  uploadUrl: string;
}

/** Converts `PrepareArchiveImportResponseSimpleVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const PrepareArchiveImportResponseSimpleVariantSerializer = {
  parse(json: any, path = "$"): PrepareArchiveImportResponseSimpleVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket",
        "file_path",
        "upload_operation_id",
        "upload_type",
        "upload_url",
      ]),
      bucket:
        json["bucket"] != null
          ? decodeString(json["bucket"], path, "bucket")
          : json["bucket"],
      filePath: decodeString(json["file_path"], path, "file_path"),
      uploadOperationId:
        json["upload_operation_id"] != null
          ? decodeString(json["upload_operation_id"], path, "upload_operation_id")
          : json["upload_operation_id"],
      uploadType:
        json["upload_type"] != null
          ? (decodeString(json["upload_type"], path, "upload_type") as "simple")
          : "simple",
      uploadUrl: decodeString(json["upload_url"], path, "upload_url"),
    };
  },

  serialize(value: PrepareArchiveImportResponseSimpleVariant): any {
    return {
      ...extraProperties(value, [
        "bucket",
        "filePath",
        "uploadOperationId",
        "uploadType",
        "uploadUrl",
      ]),
      bucket: value.bucket,
      file_path: value.filePath,
      upload_operation_id: value.uploadOperationId,
      upload_type: value.uploadType ?? "simple",
      upload_url: value.uploadUrl,
    };
  },
};
