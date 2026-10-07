// this file is @generated
import { extraProperties } from "../json.js";

export interface ArchiveExportRequest {
  /** Staging bucket the exported archive is written to (same Harbor). */
  destinationBucketName: string;
  destinationFileName: string;
  destinationFilePath?: string | null | undefined;
  /** Prefix filtering which objects are included in the archive. */
  prefix?: string | null | undefined;
  /** Whether to strip the prefix from paths inside the archive. */
  stripPrefix?: boolean | null | undefined;
}

/** Converts `ArchiveExportRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchiveExportRequestSerializer = {
  parse(json: any): ArchiveExportRequest {
    return {
      ...extraProperties(json, [
        "destination_bucket_name",
        "destination_file_name",
        "destination_file_path",
        "prefix",
        "strip_prefix",
      ]),
      destinationBucketName: json["destination_bucket_name"],
      destinationFileName: json["destination_file_name"],
      destinationFilePath: json["destination_file_path"],
      prefix: json["prefix"],
      stripPrefix: json["strip_prefix"],
    };
  },

  serialize(value: ArchiveExportRequest): any {
    return {
      ...extraProperties(value, [
        "destinationBucketName",
        "destinationFileName",
        "destinationFilePath",
        "prefix",
        "stripPrefix",
      ]),
      destination_bucket_name: value.destinationBucketName,
      destination_file_name: value.destinationFileName,
      destination_file_path: value.destinationFilePath,
      prefix: value.prefix,
      strip_prefix: value.stripPrefix,
    };
  },
};
