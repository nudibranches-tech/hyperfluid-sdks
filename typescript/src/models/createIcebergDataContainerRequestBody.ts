// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CreateIcebergDataContainerRequestBody {
  dataDockId: string;
  /**
   * Becomes the `metadata.name` of the `TrinoCatalog` CR and the Trino
   * catalog name: lowercase letters, digits and `-`, starting and ending
   * with a letter or digit (e.g. `open-data-catalog`).
   */
  name: string;
  s3Bucket: string;
}

/** Converts `CreateIcebergDataContainerRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateIcebergDataContainerRequestBodySerializer = {
  parse(json: any, path = "$"): CreateIcebergDataContainerRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data_dock_id", "name", "s3_bucket"]),
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      name: decodeString(json["name"], path, "name"),
      s3Bucket: decodeString(json["s3_bucket"], path, "s3_bucket"),
    };
  },

  serialize(value: CreateIcebergDataContainerRequestBody): any {
    return {
      ...extraProperties(value, ["dataDockId", "name", "s3Bucket"]),
      data_dock_id: value.dataDockId,
      name: value.name,
      s3_bucket: value.s3Bucket,
    };
  },
};
