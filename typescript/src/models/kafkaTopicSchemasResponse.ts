// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type KafkaSchemaSubjectRef,
  KafkaSchemaSubjectRefSerializer,
} from "./kafkaSchemaSubjectRef.js";
/**
 * The subjects TopicNameStrategy gives a topic: `<topic>-key` and `<topic>-value`, each
 * present only when the registry holds it.
 */
export interface KafkaTopicSchemasResponse {
  keySubject?: KafkaSchemaSubjectRef | null | undefined;
  valueSubject?: KafkaSchemaSubjectRef | null | undefined;
}

/** Converts `KafkaTopicSchemasResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaTopicSchemasResponseSerializer = {
  parse(json: any, path = "$"): KafkaTopicSchemasResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["key_subject", "value_subject"]),
      keySubject:
        json["key_subject"] != null
          ? KafkaSchemaSubjectRefSerializer.parse(
              json["key_subject"],
              decodePath(path, "key_subject")
            )
          : json["key_subject"],
      valueSubject:
        json["value_subject"] != null
          ? KafkaSchemaSubjectRefSerializer.parse(
              json["value_subject"],
              decodePath(path, "value_subject")
            )
          : json["value_subject"],
    };
  },

  serialize(value: KafkaTopicSchemasResponse): any {
    return {
      ...extraProperties(value, ["keySubject", "valueSubject"]),
      key_subject:
        value.keySubject != null
          ? KafkaSchemaSubjectRefSerializer.serialize(value.keySubject)
          : value.keySubject,
      value_subject:
        value.valueSubject != null
          ? KafkaSchemaSubjectRefSerializer.serialize(value.valueSubject)
          : value.valueSubject,
    };
  },
};
