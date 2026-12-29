// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ArchiveSelection, ArchiveSelectionSerializer } from "./archiveSelection.js";

export interface ArchiveExportRequest {
  /**
   * Staging bucket the exported archive is written to (same Harbor).
   * Absent: the environment's transit space.
   */
  destinationBucketName?: string | null | undefined;
  /** Defaults to `<bucket_name>.zip`. */
  destinationFileName?: string | null | undefined;
  /** Path within an explicit staging bucket. Refused with transit. */
  destinationFilePath?: string | null | undefined;
  /** Prefix filtering which objects are included in the archive. */
  prefix?: string | null | undefined;
  selection?: ArchiveSelection | null | undefined;
  /** Whether to strip the prefix from paths inside the archive. */
  stripPrefix?: boolean | null | undefined;
}

/** Converts `ArchiveExportRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchiveExportRequestSerializer = {
  parse(json: any, path = "$"): ArchiveExportRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "destination_bucket_name",
        "destination_file_name",
        "destination_file_path",
        "prefix",
        "selection",
        "strip_prefix",
      ]),
      destinationBucketName:
        json["destination_bucket_name"] != null
          ? decodeString(json["destination_bucket_name"], path, "destination_bucket_name")
          : json["destination_bucket_name"],
      destinationFileName:
        json["destination_file_name"] != null
          ? decodeString(json["destination_file_name"], path, "destination_file_name")
          : json["destination_file_name"],
      destinationFilePath:
        json["destination_file_path"] != null
          ? decodeString(json["destination_file_path"], path, "destination_file_path")
          : json["destination_file_path"],
      prefix:
        json["prefix"] != null
          ? decodeString(json["prefix"], path, "prefix")
          : json["prefix"],
      selection:
        json["selection"] != null
          ? ArchiveSelectionSerializer.parse(
              json["selection"],
              decodePath(path, "selection")
            )
          : json["selection"],
      stripPrefix:
        json["strip_prefix"] != null
          ? decodeBoolean(json["strip_prefix"], path, "strip_prefix")
          : json["strip_prefix"],
    };
  },

  serialize(value: ArchiveExportRequest): any {
    return {
      ...extraProperties(value, [
        "destinationBucketName",
        "destinationFileName",
        "destinationFilePath",
        "prefix",
        "selection",
        "stripPrefix",
      ]),
      destination_bucket_name: value.destinationBucketName,
      destination_file_name: value.destinationFileName,
      destination_file_path: value.destinationFilePath,
      prefix: value.prefix,
      selection:
        value.selection != null
          ? ArchiveSelectionSerializer.serialize(value.selection)
          : value.selection,
      strip_prefix: value.stripPrefix,
    };
  },
};
