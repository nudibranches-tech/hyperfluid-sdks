// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type KafkaConfigEntry, KafkaConfigEntrySerializer } from "./kafkaConfigEntry.js";

export interface KafkaTopicConfigsResponse {
  configs: KafkaConfigEntry[];
}

/** Converts `KafkaTopicConfigsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaTopicConfigsResponseSerializer = {
  parse(json: any, path = "$"): KafkaTopicConfigsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["configs"]),
      configs: decodeList(
        json["configs"],
        path,
        "configs",
        (item: any, p: string, i: number) =>
          KafkaConfigEntrySerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: KafkaTopicConfigsResponse): any {
    return {
      ...extraProperties(value, ["configs"]),
      configs: value.configs.map((item: any) =>
        KafkaConfigEntrySerializer.serialize(item)
      ),
    };
  },
};
