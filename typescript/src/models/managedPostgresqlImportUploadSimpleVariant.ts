// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** One `PUT` of the whole file to `upload_url`. */
export interface ManagedPostgresqlImportUploadSimpleVariant {
  uploadType: "simple";
  uploadUrl: string;
}

/** Converts `ManagedPostgresqlImportUploadSimpleVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlImportUploadSimpleVariantSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlImportUploadSimpleVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["upload_type", "upload_url"]),
      uploadType:
        json["upload_type"] != null
          ? (decodeString(json["upload_type"], path, "upload_type") as "simple")
          : "simple",
      uploadUrl: decodeString(json["upload_url"], path, "upload_url"),
    };
  },

  serialize(value: ManagedPostgresqlImportUploadSimpleVariant): any {
    return {
      ...extraProperties(value, ["uploadType", "uploadUrl"]),
      upload_type: value.uploadType ?? "simple",
      upload_url: value.uploadUrl,
    };
  },
};
