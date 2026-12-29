// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type KafkaSchemaReference,
  KafkaSchemaReferenceSerializer,
} from "./kafkaSchemaReference.js";
import { type KafkaSchemaType, KafkaSchemaTypeSerializer } from "./kafkaSchemaType.js";
/** The body of a dry check: the same shape as a registration. */
export interface CheckKafkaSchemaCompatibilityRequest {
  references?: KafkaSchemaReference[] | undefined;
  schema: string;
  schemaType: KafkaSchemaType;
}

/** Converts `CheckKafkaSchemaCompatibilityRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CheckKafkaSchemaCompatibilityRequestSerializer = {
  parse(json: any, path = "$"): CheckKafkaSchemaCompatibilityRequest {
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

  serialize(value: CheckKafkaSchemaCompatibilityRequest): any {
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
