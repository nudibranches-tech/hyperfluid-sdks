// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type KafkaSchemaReference,
  KafkaSchemaReferenceSerializer,
} from "./kafkaSchemaReference.js";
import { type KafkaSchemaType, KafkaSchemaTypeSerializer } from "./kafkaSchemaType.js";

export interface KafkaSchemaResponse {
  id: number;
  references: KafkaSchemaReference[];
  schema: string;
  schemaType: KafkaSchemaType | (string & {});
  subject: string;
  version: number;
}

/** Converts `KafkaSchemaResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaSchemaResponseSerializer = {
  parse(json: any, path = "$"): KafkaSchemaResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "id",
        "references",
        "schema",
        "schema_type",
        "subject",
        "version",
      ]),
      id: decodeInteger(json["id"], path, "id"),
      references: decodeList(
        json["references"],
        path,
        "references",
        (item: any, p: string, i: number) =>
          KafkaSchemaReferenceSerializer.parse(item, decodePath(p, i))
      ),
      schema: decodeString(json["schema"], path, "schema"),
      schemaType: KafkaSchemaTypeSerializer.parse(
        json["schema_type"],
        decodePath(path, "schema_type")
      ),
      subject: decodeString(json["subject"], path, "subject"),
      version: decodeInteger(json["version"], path, "version"),
    };
  },

  serialize(value: KafkaSchemaResponse): any {
    return {
      ...extraProperties(value, [
        "id",
        "references",
        "schema",
        "schemaType",
        "subject",
        "version",
      ]),
      id: value.id,
      references: value.references.map((item: any) =>
        KafkaSchemaReferenceSerializer.serialize(item)
      ),
      schema: value.schema,
      schema_type: KafkaSchemaTypeSerializer.serialize(value.schemaType),
      subject: value.subject,
      version: value.version,
    };
  },
};
