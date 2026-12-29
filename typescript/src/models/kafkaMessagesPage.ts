// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeMap,
  decodeObject,
  decodePath,
} from "../decode.js";
import { type KafkaMessage, KafkaMessageSerializer } from "./kafkaMessage.js";

export interface KafkaMessagesPage {
  messages: KafkaMessage[];
  /** Per partition read: where the next read starts. */
  nextOffsets: { [key: string]: number };
  /** A cap or the 10 s read timeout stopped the read before the partitions were exhausted. */
  truncated: boolean;
}

/** Converts `KafkaMessagesPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaMessagesPageSerializer = {
  parse(json: any, path = "$"): KafkaMessagesPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["messages", "next_offsets", "truncated"]),
      messages: decodeList(
        json["messages"],
        path,
        "messages",
        (item: any, p: string, i: number) =>
          KafkaMessageSerializer.parse(item, decodePath(p, i))
      ),
      nextOffsets: decodeMap(
        json["next_offsets"],
        path,
        "next_offsets",
        (entry: any, p: string, key: string) => decodeInteger(entry, p, key)
      ),
      truncated: decodeBoolean(json["truncated"], path, "truncated"),
    };
  },

  serialize(value: KafkaMessagesPage): any {
    return {
      ...extraProperties(value, ["messages", "nextOffsets", "truncated"]),
      messages: value.messages.map((item: any) => KafkaMessageSerializer.serialize(item)),
      next_offsets: value.nextOffsets,
      truncated: value.truncated,
    };
  },
};
