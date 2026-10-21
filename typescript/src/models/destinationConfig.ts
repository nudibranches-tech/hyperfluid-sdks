// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Configuration for a FileRouter destination
 * Allows routing to different Data Docks with specific prefixes
 */
export interface DestinationConfig {
  /** UUID of the bucket Data Container within the destination data dock */
  bucketId: string;
  /** UUID of the destination Data Dock (S3) */
  dataDockId: string;
  /** Prefix path within the destination bucket (e.g., "invoices/processed/") */
  prefix: string;
}

/** Converts `DestinationConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const DestinationConfigSerializer = {
  parse(json: any, path = "$"): DestinationConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bucket_id", "data_dock_id", "prefix"]),
      bucketId: decodeString(json["bucket_id"], path, "bucket_id"),
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      prefix: decodeString(json["prefix"], path, "prefix"),
    };
  },

  serialize(value: DestinationConfig): any {
    return {
      ...extraProperties(value, ["bucketId", "dataDockId", "prefix"]),
      bucket_id: value.bucketId,
      data_dock_id: value.dataDockId,
      prefix: value.prefix,
    };
  },
};
