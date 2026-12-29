// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodeString } from "../decode.js";

export interface KafkaSchemaCompatibilityCheckResponse {
  isCompatible: boolean;
  messages: string[];
}

/** Converts `KafkaSchemaCompatibilityCheckResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaSchemaCompatibilityCheckResponseSerializer = {
  parse(json: any, path = "$"): KafkaSchemaCompatibilityCheckResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["is_compatible", "messages"]),
      isCompatible: decodeBoolean(json["is_compatible"], path, "is_compatible"),
      messages: decodeList(
        json["messages"],
        path,
        "messages",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: KafkaSchemaCompatibilityCheckResponse): any {
    return {
      ...extraProperties(value, ["isCompatible", "messages"]),
      is_compatible: value.isCompatible,
      messages: value.messages,
    };
  },
};
