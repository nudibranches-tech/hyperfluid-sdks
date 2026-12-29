// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject } from "../decode.js";

export interface KafkaSchemaVersionsResponse {
  versions: number[];
}

/** Converts `KafkaSchemaVersionsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaSchemaVersionsResponseSerializer = {
  parse(json: any, path = "$"): KafkaSchemaVersionsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["versions"]),
      versions: decodeList(
        json["versions"],
        path,
        "versions",
        (item: any, p: string, i: number) => decodeInteger(item, p, i)
      ),
    };
  },

  serialize(value: KafkaSchemaVersionsResponse): any {
    return {
      ...extraProperties(value, ["versions"]),
      versions: value.versions,
    };
  },
};
