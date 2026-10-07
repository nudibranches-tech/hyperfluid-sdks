// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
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
  source?: ResourceSource | undefined;
  status?: CrdStatusSnapshot | null | undefined;
  updatedAt: Date;
}

/** Converts `IcebergSchemaMetadata` values from (`parse`) and to (`serialize`) their JSON form. */
export const IcebergSchemaMetadataSerializer = {
  parse(json: any): IcebergSchemaMetadata {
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
      annotations: json["annotations"],
      cdcEnabled: json["cdc_enabled"],
      createdAt: parseDateTime(json["created_at"]),
      creatorId: json["creator_id"],
      dataContainerId: json["data_container_id"],
      description: json["description"],
      id: json["id"],
      location: json["location"],
      medallionTier: json["medallion_tier"],
      schemaName: json["schema_name"],
      source:
        json["source"] != null
          ? ResourceSourceSerializer.parse(json["source"])
          : undefined,
      status:
        json["status"] != null
          ? CrdStatusSnapshotSerializer.parse(json["status"])
          : json["status"],
      updatedAt: parseDateTime(json["updated_at"]),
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
