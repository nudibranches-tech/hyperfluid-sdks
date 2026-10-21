// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";

export interface FakerSchemaOverview {
  createdAt: Date;
  dataContainerId: string;
  id: string;
  name: string;
  updatedAt: Date;
}

/** Converts `FakerSchemaOverview` values from (`parse`) and to (`serialize`) their JSON form. */
export const FakerSchemaOverviewSerializer = {
  parse(json: any, path = "$"): FakerSchemaOverview {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "data_container_id",
        "id",
        "name",
        "updated_at",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      dataContainerId: decodeString(json["data_container_id"], path, "data_container_id"),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: FakerSchemaOverview): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "dataContainerId",
        "id",
        "name",
        "updatedAt",
      ]),
      created_at: value.createdAt,
      data_container_id: value.dataContainerId,
      id: value.id,
      name: value.name,
      updated_at: value.updatedAt,
    };
  },
};
