// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface KafkaConsumerGroupOffsetChange {
  current?: number | null | undefined;
  newOffset: number;
  partition: number;
  topic: string;
}

/** Converts `KafkaConsumerGroupOffsetChange` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaConsumerGroupOffsetChangeSerializer = {
  parse(json: any, path = "$"): KafkaConsumerGroupOffsetChange {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["current", "new_offset", "partition", "topic"]),
      current:
        json["current"] != null
          ? decodeInteger(json["current"], path, "current")
          : json["current"],
      newOffset: decodeInteger(json["new_offset"], path, "new_offset"),
      partition: decodeInteger(json["partition"], path, "partition"),
      topic: decodeString(json["topic"], path, "topic"),
    };
  },

  serialize(value: KafkaConsumerGroupOffsetChange): any {
    return {
      ...extraProperties(value, ["current", "newOffset", "partition", "topic"]),
      current: value.current,
      new_offset: value.newOffset,
      partition: value.partition,
      topic: value.topic,
    };
  },
};
