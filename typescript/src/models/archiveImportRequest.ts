// this file is @generated
import { extraProperties } from "../json.js";
import { type DedupingStrategy, DedupingStrategySerializer } from "./dedupingStrategy.js";

export interface ArchiveImportRequest {
  dedupingStrategy?: DedupingStrategy | null | undefined;
  /** Staging bucket the archive was uploaded to (from prepare). */
  destinationBucketName: string;
  /** Full path to the uploaded archive (from the prepare response). */
  filePath: string;
  /** Optional prefix files are extracted under in the target bucket. */
  prefix?: string | null | undefined;
}

/** Converts `ArchiveImportRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchiveImportRequestSerializer = {
  parse(json: any): ArchiveImportRequest {
    return {
      ...extraProperties(json, [
        "deduping_strategy",
        "destination_bucket_name",
        "file_path",
        "prefix",
      ]),
      dedupingStrategy:
        json["deduping_strategy"] != null
          ? DedupingStrategySerializer.parse(json["deduping_strategy"])
          : json["deduping_strategy"],
      destinationBucketName: json["destination_bucket_name"],
      filePath: json["file_path"],
      prefix: json["prefix"],
    };
  },

  serialize(value: ArchiveImportRequest): any {
    return {
      ...extraProperties(value, [
        "dedupingStrategy",
        "destinationBucketName",
        "filePath",
        "prefix",
      ]),
      deduping_strategy:
        value.dedupingStrategy != null
          ? DedupingStrategySerializer.serialize(value.dedupingStrategy)
          : value.dedupingStrategy,
      destination_bucket_name: value.destinationBucketName,
      file_path: value.filePath,
      prefix: value.prefix,
    };
  },
};
