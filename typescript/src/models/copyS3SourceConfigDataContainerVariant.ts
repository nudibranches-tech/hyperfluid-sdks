// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Legacy path: resolve via DataContainerBucket UUID. */
export interface CopyS3SourceConfigDataContainerVariant {
  /** Data Container ID for the source S3 bucket (DataDock is resolved automatically) */
  dataContainerId: string;
  /** Optional prefix to filter source files (stripped during copy) */
  sourcePrefix?: string | null | undefined;
  type: "data_container";
}

/** Converts `CopyS3SourceConfigDataContainerVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CopyS3SourceConfigDataContainerVariantSerializer = {
  parse(json: any, path = "$"): CopyS3SourceConfigDataContainerVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data_container_id", "source_prefix", "type"]),
      dataContainerId: decodeString(json["data_container_id"], path, "data_container_id"),
      sourcePrefix:
        json["source_prefix"] != null
          ? decodeString(json["source_prefix"], path, "source_prefix")
          : json["source_prefix"],
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "data_container")
          : "data_container",
    };
  },

  serialize(value: CopyS3SourceConfigDataContainerVariant): any {
    return {
      ...extraProperties(value, ["dataContainerId", "sourcePrefix", "type"]),
      data_container_id: value.dataContainerId,
      source_prefix: value.sourcePrefix,
      type: value.type ?? "data_container",
    };
  },
};
