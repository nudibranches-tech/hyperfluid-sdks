// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): CopyS3SourceConfigDataContainerVariant {
    return {
      ...extraProperties(json, ["data_container_id", "source_prefix", "type"]),
      dataContainerId: json["data_container_id"],
      sourcePrefix: json["source_prefix"],
      type: json["type"] ?? "data_container",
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
