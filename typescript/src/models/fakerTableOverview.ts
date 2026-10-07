// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type FakerTableFields, FakerTableFieldsSerializer } from "./fakerTableFields.js";

export interface FakerTableOverview {
  createdAt: Date;
  dataContainerId: string;
  fields: FakerTableFields[];
  id: string;
  name: string;
  rawSql?: string | null | undefined;
  updatedAt: Date;
}

/** Converts `FakerTableOverview` values from (`parse`) and to (`serialize`) their JSON form. */
export const FakerTableOverviewSerializer = {
  parse(json: any): FakerTableOverview {
    return {
      ...extraProperties(json, [
        "created_at",
        "data_container_id",
        "fields",
        "id",
        "name",
        "raw_sql",
        "updated_at",
      ]),
      createdAt: parseDateTime(json["created_at"]),
      dataContainerId: json["data_container_id"],
      fields: json["fields"].map((item: any) => FakerTableFieldsSerializer.parse(item)),
      id: json["id"],
      name: json["name"],
      rawSql: json["raw_sql"],
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: FakerTableOverview): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "dataContainerId",
        "fields",
        "id",
        "name",
        "rawSql",
        "updatedAt",
      ]),
      created_at: value.createdAt,
      data_container_id: value.dataContainerId,
      fields: value.fields.map((item: any) => FakerTableFieldsSerializer.serialize(item)),
      id: value.id,
      name: value.name,
      raw_sql: value.rawSql,
      updated_at: value.updatedAt,
    };
  },
};
