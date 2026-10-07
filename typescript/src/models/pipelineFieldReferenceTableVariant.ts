// this file is @generated
import { extraProperties } from "../json.js";
/** One Iceberg table, in the data container its catalog belongs to. */
export interface PipelineFieldReferenceTableVariant {
  dataContainerId: string;
  kind: "table";
  schema: string;
  table: string;
}

/** Converts `PipelineFieldReferenceTableVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineFieldReferenceTableVariantSerializer = {
  parse(json: any): PipelineFieldReferenceTableVariant {
    return {
      ...extraProperties(json, ["data_container_id", "kind", "schema", "table"]),
      dataContainerId: json["data_container_id"],
      kind: json["kind"] ?? "table",
      schema: json["schema"],
      table: json["table"],
    };
  },

  serialize(value: PipelineFieldReferenceTableVariant): any {
    return {
      ...extraProperties(value, ["dataContainerId", "kind", "schema", "table"]),
      data_container_id: value.dataContainerId,
      kind: value.kind ?? "table",
      schema: value.schema,
      table: value.table,
    };
  },
};
