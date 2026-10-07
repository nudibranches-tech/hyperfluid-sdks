// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

export interface FakerSchemaOverview {
  createdAt: Date;
  dataContainerId: string;
  id: string;
  name: string;
  updatedAt: Date;
}

/** Converts `FakerSchemaOverview` values from (`parse`) and to (`serialize`) their JSON form. */
export const FakerSchemaOverviewSerializer = {
  parse(json: any): FakerSchemaOverview {
    return {
      ...extraProperties(json, [
        "created_at",
        "data_container_id",
        "id",
        "name",
        "updated_at",
      ]),
      createdAt: parseDateTime(json["created_at"]),
      dataContainerId: json["data_container_id"],
      id: json["id"],
      name: json["name"],
      updatedAt: parseDateTime(json["updated_at"]),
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
