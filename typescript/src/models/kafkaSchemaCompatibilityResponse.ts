// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type KafkaSchemaCompatibilityLevel,
  KafkaSchemaCompatibilityLevelSerializer,
} from "./kafkaSchemaCompatibilityLevel.js";

export interface KafkaSchemaCompatibilityResponse {
  level: KafkaSchemaCompatibilityLevel | (string & {});
  subject: string;
}

/** Converts `KafkaSchemaCompatibilityResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaSchemaCompatibilityResponseSerializer = {
  parse(json: any, path = "$"): KafkaSchemaCompatibilityResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["level", "subject"]),
      level: KafkaSchemaCompatibilityLevelSerializer.parse(
        json["level"],
        decodePath(path, "level")
      ),
      subject: decodeString(json["subject"], path, "subject"),
    };
  },

  serialize(value: KafkaSchemaCompatibilityResponse): any {
    return {
      ...extraProperties(value, ["level", "subject"]),
      level: KafkaSchemaCompatibilityLevelSerializer.serialize(value.level),
      subject: value.subject,
    };
  },
};
