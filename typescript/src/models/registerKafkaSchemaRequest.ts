// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type KafkaSchemaReference,
  KafkaSchemaReferenceSerializer,
} from "./kafkaSchemaReference.js";
import { type KafkaSchemaType, KafkaSchemaTypeSerializer } from "./kafkaSchemaType.js";

export interface RegisterKafkaSchemaRequest {
  references?: KafkaSchemaReference[] | undefined;
  schema: string;
  schemaType: KafkaSchemaType;
}

/** Converts `RegisterKafkaSchemaRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const RegisterKafkaSchemaRequestSerializer = {
  parse(json: any, path = "$"): RegisterKafkaSchemaRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["references", "schema", "schema_type"]),
      references:
        json["references"] != null
          ? decodeList(
              json["references"],
              path,
              "references",
              (item: any, p: string, i: number) =>
                KafkaSchemaReferenceSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      schema: decodeString(json["schema"], path, "schema"),
      schemaType: KafkaSchemaTypeSerializer.parse(
        json["schema_type"],
        decodePath(path, "schema_type")
      ),
    };
  },

  serialize(value: RegisterKafkaSchemaRequest): any {
    return {
      ...extraProperties(value, ["references", "schema", "schemaType"]),
      references:
        value.references != null
          ? value.references.map((item: any) =>
              KafkaSchemaReferenceSerializer.serialize(item)
            )
          : undefined,
      schema: value.schema,
      schema_type: KafkaSchemaTypeSerializer.serialize(value.schemaType),
    };
  },
};
