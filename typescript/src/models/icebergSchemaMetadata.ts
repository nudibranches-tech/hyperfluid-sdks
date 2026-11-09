// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type CrdStatusSnapshot,
  CrdStatusSnapshotSerializer,
} from "./crdStatusSnapshot.js";
import { type ResourceSource, ResourceSourceSerializer } from "./resourceSource.js";

export interface IcebergSchemaMetadata {
  /**
   * Annotations mirrored from the `TrinoSchema` CRD metadata when
   * `source = Crd`. Empty otherwise.
   */
  annotations?: { [key: string]: string } | undefined;
  cdcEnabled: boolean;
  createdAt: Date;
  creatorId: string;
  dataContainerId: string;
  description?: string | null | undefined;
  id: string;
  location: string;
  medallionTier: string;
  schemaName: string;
  source?: (ResourceSource | (string & {})) | undefined;
  status?: CrdStatusSnapshot | null | undefined;
  updatedAt: Date;
}

/** Converts `IcebergSchemaMetadata` values from (`parse`) and to (`serialize`) their JSON form. */
export const IcebergSchemaMetadataSerializer = {
  parse(json: any, path = "$"): IcebergSchemaMetadata {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "annotations",
        "cdc_enabled",
        "created_at",
        "creator_id",
        "data_container_id",
        "description",
        "id",
        "location",
        "medallion_tier",
        "schema_name",
        "source",
        "status",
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
      cdcEnabled: decodeBoolean(json["cdc_enabled"], path, "cdc_enabled"),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      creatorId: decodeString(json["creator_id"], path, "creator_id"),
      dataContainerId: decodeString(json["data_container_id"], path, "data_container_id"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      id: decodeString(json["id"], path, "id"),
      location: decodeString(json["location"], path, "location"),
      medallionTier: decodeString(json["medallion_tier"], path, "medallion_tier"),
      schemaName: decodeString(json["schema_name"], path, "schema_name"),
      source:
        json["source"] != null
          ? ResourceSourceSerializer.parse(json["source"], decodePath(path, "source"))
          : undefined,
      status:
        json["status"] != null
          ? CrdStatusSnapshotSerializer.parse(json["status"], decodePath(path, "status"))
          : json["status"],
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: IcebergSchemaMetadata): any {
    return {
      ...extraProperties(value, [
        "annotations",
        "cdcEnabled",
        "createdAt",
        "creatorId",
        "dataContainerId",
        "description",
        "id",
        "location",
        "medallionTier",
        "schemaName",
        "source",
        "status",
        "updatedAt",
      ]),
      annotations: value.annotations,
      cdc_enabled: value.cdcEnabled,
      created_at: value.createdAt,
      creator_id: value.creatorId,
      data_container_id: value.dataContainerId,
      description: value.description,
      id: value.id,
      location: value.location,
      medallion_tier: value.medallionTier,
      schema_name: value.schemaName,
      source:
        value.source != null
          ? ResourceSourceSerializer.serialize(value.source)
          : undefined,
      status:
        value.status != null
          ? CrdStatusSnapshotSerializer.serialize(value.status)
          : value.status,
      updated_at: value.updatedAt,
    };
  },
};
