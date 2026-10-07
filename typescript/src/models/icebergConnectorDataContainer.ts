// this file is @generated
import { extraProperties } from "../json.js";

export interface IcebergConnectorDataContainer {
  dataDockId: string;
  id: string;
  name: string;
  s3Bucket: string;
}

/** Converts `IcebergConnectorDataContainer` values from (`parse`) and to (`serialize`) their JSON form. */
export const IcebergConnectorDataContainerSerializer = {
  parse(json: any): IcebergConnectorDataContainer {
    return {
      ...extraProperties(json, ["data_dock_id", "id", "name", "s3_bucket"]),
      dataDockId: json["data_dock_id"],
      id: json["id"],
      name: json["name"],
      s3Bucket: json["s3_bucket"],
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
