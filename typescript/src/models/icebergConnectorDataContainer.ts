// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface IcebergConnectorDataContainer {
  dataDockId: string;
  id: string;
  name: string;
  s3Bucket: string;
}

/** Converts `IcebergConnectorDataContainer` values from (`parse`) and to (`serialize`) their JSON form. */
export const IcebergConnectorDataContainerSerializer = {
  parse(json: any, path = "$"): IcebergConnectorDataContainer {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data_dock_id", "id", "name", "s3_bucket"]),
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      s3Bucket: decodeString(json["s3_bucket"], path, "s3_bucket"),
    };
  },

  serialize(value: IcebergConnectorDataContainer): any {
    return {
      ...extraProperties(value, ["dataDockId", "id", "name", "s3Bucket"]),
      data_dock_id: value.dataDockId,
      id: value.id,
      name: value.name,
      s3_bucket: value.s3Bucket,
    };
  },
};
