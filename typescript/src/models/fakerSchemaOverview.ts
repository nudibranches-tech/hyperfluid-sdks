// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ResourceSource, ResourceSourceSerializer } from "./resourceSource.js";

export interface FakerSchemaOverview {
  /** Annotations of the schema when `source = Crd`. Empty otherwise. */
  annotations?: { [key: string]: string } | undefined;
  createdAt: Date;
  dataContainerId: string;
  id: string;
  name: string;
  source?: (ResourceSource | (string & {})) | undefined;
  updatedAt: Date;
}

/** Converts `FakerSchemaOverview` values from (`parse`) and to (`serialize`) their JSON form. */
export const FakerSchemaOverviewSerializer = {
  parse(json: any, path = "$"): FakerSchemaOverview {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "annotations",
        "created_at",
        "data_container_id",
        "id",
        "name",
        "source",
        "updated_at",
      ]),
      annotations:
        json["annotations"] != null
          ? decodeMap(
              json["annotations"],
              path,
              "annotations",
              (entry: any, p: string, key: string) => decodeString(entry, p, key)
            )
          : undefined,
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      dataContainerId: decodeString(json["data_container_id"], path, "data_container_id"),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      source:
        json["source"] != null
          ? ResourceSourceSerializer.parse(json["source"], decodePath(path, "source"))
          : undefined,
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: FakerSchemaOverview): any {
    return {
      ...extraProperties(value, [
        "annotations",
        "createdAt",
        "dataContainerId",
        "id",
        "name",
        "source",
        "updatedAt",
      ]),
      annotations: value.annotations,
      created_at: value.createdAt,
      data_container_id: value.dataContainerId,
      id: value.id,
      name: value.name,
      source:
        value.source != null
          ? ResourceSourceSerializer.serialize(value.source)
          : undefined,
      updated_at: value.updatedAt,
    };
  },
};
