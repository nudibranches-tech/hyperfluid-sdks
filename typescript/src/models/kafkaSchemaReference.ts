// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** A schema this one is built on. */
export interface KafkaSchemaReference {
  name: string;
  subject: string;
  version: number;
}

/** Converts `KafkaSchemaReference` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaSchemaReferenceSerializer = {
  parse(json: any, path = "$"): KafkaSchemaReference {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "subject", "version"]),
      name: decodeString(json["name"], path, "name"),
      subject: decodeString(json["subject"], path, "subject"),
      version: decodeInteger(json["version"], path, "version"),
    };
  },

  serialize(value: KafkaSchemaReference): any {
    return {
      ...extraProperties(value, ["name", "subject", "version"]),
      name: value.name,
      subject: value.subject,
      version: value.version,
    };
  },
};
