// this file is @generated
import { extraProperties } from "../json.js";

export interface PrepareArchiveImportRequest {
  /** Staging bucket the archive object is uploaded to (same Harbor). */
  destinationBucketName: string;
  /** The name of the archive file. */
  destinationFileName: string;
  /** Optional path prefix within the staging bucket. */
  destinationFilePath?: string | null | undefined;
  /** The size of the file in bytes — determines the upload strategy. */
  fileSize: number;
}

/** Converts `PrepareArchiveImportRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PrepareArchiveImportRequestSerializer = {
  parse(json: any): PrepareArchiveImportRequest {
    return {
      ...extraProperties(json, [
        "destination_bucket_name",
        "destination_file_name",
        "destination_file_path",
        "file_size",
      ]),
      destinationBucketName: json["destination_bucket_name"],
      destinationFileName: json["destination_file_name"],
      destinationFilePath: json["destination_file_path"],
      fileSize: json["file_size"],
    };
  },

  serialize(value: PrepareArchiveImportRequest): any {
    return {
      ...extraProperties(value, [
        "destinationBucketName",
        "destinationFileName",
        "destinationFilePath",
        "fileSize",
      ]),
      destination_bucket_name: value.destinationBucketName,
      destination_file_name: value.destinationFileName,
      destination_file_path: value.destinationFilePath,
      file_size: value.fileSize,
    };
  },
};
