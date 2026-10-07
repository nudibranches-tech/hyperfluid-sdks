// this file is @generated
import { extraProperties } from "../json.js";

export interface CreateIcebergDataContainerRequestBody {
  dataDockId: string;
  name: string;
  s3Bucket: string;
}

/** Converts `CreateIcebergDataContainerRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateIcebergDataContainerRequestBodySerializer = {
  parse(json: any): CreateIcebergDataContainerRequestBody {
    return {
      ...extraProperties(json, ["data_dock_id", "name", "s3_bucket"]),
      dataDockId: json["data_dock_id"],
      name: json["name"],
      s3Bucket: json["s3_bucket"],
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
