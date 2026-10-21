// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** FileSorter destination configuration (S3 bucket for sorted files) */
export interface FileSorterDestinationConfig {
  /** Base prefix for sorted files */
  basePrefix?: string | null | undefined;
  /** Data Container ID for the destination bucket (null = use source bucket) */
  dataContainerId?: string | null | undefined;
}

/** Converts `FileSorterDestinationConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileSorterDestinationConfigSerializer = {
  parse(json: any, path = "$"): FileSorterDestinationConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["base_prefix", "data_container_id"]),
      basePrefix:
        json["base_prefix"] != null
          ? decodeString(json["base_prefix"], path, "base_prefix")
          : json["base_prefix"],
      dataContainerId:
        json["data_container_id"] != null
          ? decodeString(json["data_container_id"], path, "data_container_id")
          : json["data_container_id"],
    };
  },

  serialize(value: FileSorterDestinationConfig): any {
    return {
      ...extraProperties(value, ["basePrefix", "dataContainerId"]),
      base_prefix: value.basePrefix,
      data_container_id: value.dataContainerId,
    };
  },
};
