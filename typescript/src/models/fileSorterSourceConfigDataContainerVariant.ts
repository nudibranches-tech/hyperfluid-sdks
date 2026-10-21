// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Legacy path: resolve via DataContainerBucket UUID. */
export interface FileSorterSourceConfigDataContainerVariant {
  /** Data Container ID for the source bucket (DataDock is resolved automatically) */
  dataContainerId: string;
  /** Optional folder prefix within the bucket */
  folderPrefix?: string | null | undefined;
  type: "data_container";
}

/** Converts `FileSorterSourceConfigDataContainerVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileSorterSourceConfigDataContainerVariantSerializer = {
  parse(json: any, path = "$"): FileSorterSourceConfigDataContainerVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data_container_id", "folder_prefix", "type"]),
      dataContainerId: decodeString(json["data_container_id"], path, "data_container_id"),
      folderPrefix:
        json["folder_prefix"] != null
          ? decodeString(json["folder_prefix"], path, "folder_prefix")
          : json["folder_prefix"],
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "data_container")
          : "data_container",
    };
  },

  serialize(value: FileSorterSourceConfigDataContainerVariant): any {
    return {
      ...extraProperties(value, ["dataContainerId", "folderPrefix", "type"]),
      data_container_id: value.dataContainerId,
      folder_prefix: value.folderPrefix,
      type: value.type ?? "data_container",
    };
  },
};
