// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface KafkaHeaderInput {
  key: string;
  value: string;
}

/** Converts `KafkaHeaderInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaHeaderInputSerializer = {
  parse(json: any, path = "$"): KafkaHeaderInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["key", "value"]),
      key: decodeString(json["key"], path, "key"),
      value: decodeString(json["value"], path, "value"),
    };
  },

  serialize(value: KafkaHeaderInput): any {
    return {
      ...extraProperties(value, ["key", "value"]),
      key: value.key,
      value: value.value,
    };
  },
};
