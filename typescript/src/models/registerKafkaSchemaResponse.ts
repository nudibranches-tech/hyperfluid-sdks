// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/**
 * The global id the registry gave the schema (an existing id when the text was registered
 * before).
 */
export interface RegisterKafkaSchemaResponse {
  id: number;
}

/** Converts `RegisterKafkaSchemaResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RegisterKafkaSchemaResponseSerializer = {
  parse(json: any, path = "$"): RegisterKafkaSchemaResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id"]),
      id: decodeInteger(json["id"], path, "id"),
    };
  },

  serialize(value: RegisterKafkaSchemaResponse): any {
    return {
      ...extraProperties(value, ["id"]),
      id: value.id,
    };
  },
};
