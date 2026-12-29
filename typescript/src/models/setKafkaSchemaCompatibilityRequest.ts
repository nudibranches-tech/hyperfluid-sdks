// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type KafkaSchemaCompatibilityLevel,
  KafkaSchemaCompatibilityLevelSerializer,
} from "./kafkaSchemaCompatibilityLevel.js";

export interface SetKafkaSchemaCompatibilityRequest {
  level: KafkaSchemaCompatibilityLevel;
}

/** Converts `SetKafkaSchemaCompatibilityRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetKafkaSchemaCompatibilityRequestSerializer = {
  parse(json: any, path = "$"): SetKafkaSchemaCompatibilityRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["level"]),
      level: KafkaSchemaCompatibilityLevelSerializer.parse(
        json["level"],
        decodePath(path, "level")
      ),
    };
  },

  serialize(value: SetKafkaSchemaCompatibilityRequest): any {
    return {
      ...extraProperties(value, ["level"]),
      level: KafkaSchemaCompatibilityLevelSerializer.serialize(value.level),
    };
  },
};
