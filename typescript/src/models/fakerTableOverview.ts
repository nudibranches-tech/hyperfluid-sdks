// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  parse(json: any, path = "$"): FakerTableOverview {
    decodeObject(json, path);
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
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      dataContainerId: decodeString(json["data_container_id"], path, "data_container_id"),
      fields: decodeList(
        json["fields"],
        path,
        "fields",
        (item: any, p: string, i: number) =>
          FakerTableFieldsSerializer.parse(item, decodePath(p, i))
      ),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      rawSql:
        json["raw_sql"] != null
          ? decodeString(json["raw_sql"], path, "raw_sql")
          : json["raw_sql"],
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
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
