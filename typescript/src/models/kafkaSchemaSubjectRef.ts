// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type KafkaSchemaCompatibilityLevel,
  KafkaSchemaCompatibilityLevelSerializer,
} from "./kafkaSchemaCompatibilityLevel.js";
import { type KafkaSchemaType, KafkaSchemaTypeSerializer } from "./kafkaSchemaType.js";
/** A subject with the facts the list shows: its latest version, language and compatibility. */
export interface KafkaSchemaSubjectRef {
  compatibility: KafkaSchemaCompatibilityLevel | (string & {});
  latestVersion: number;
  schemaType: KafkaSchemaType | (string & {});
  subject: string;
}

/** Converts `KafkaSchemaSubjectRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaSchemaSubjectRefSerializer = {
  parse(json: any, path = "$"): KafkaSchemaSubjectRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "compatibility",
        "latest_version",
        "schema_type",
        "subject",
      ]),
      compatibility: KafkaSchemaCompatibilityLevelSerializer.parse(
        json["compatibility"],
        decodePath(path, "compatibility")
      ),
      latestVersion: decodeInteger(json["latest_version"], path, "latest_version"),
      schemaType: KafkaSchemaTypeSerializer.parse(
        json["schema_type"],
        decodePath(path, "schema_type")
      ),
      subject: decodeString(json["subject"], path, "subject"),
    };
  },

  serialize(value: KafkaSchemaSubjectRef): any {
    return {
      ...extraProperties(value, [
        "compatibility",
        "latestVersion",
        "schemaType",
        "subject",
      ]),
      compatibility: KafkaSchemaCompatibilityLevelSerializer.serialize(
        value.compatibility
      ),
      latest_version: value.latestVersion,
      schema_type: KafkaSchemaTypeSerializer.serialize(value.schemaType),
      subject: value.subject,
    };
  },
};
