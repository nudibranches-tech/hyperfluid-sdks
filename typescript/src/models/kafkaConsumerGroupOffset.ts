// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface KafkaConsumerGroupOffset {
  committedOffset?: number | null | undefined;
  endOffset: number;
  /** `end_offset - committed_offset`, never negative; absent without a commit. */
  lag?: number | null | undefined;
  partition: number;
  topic: string;
}

/** Converts `KafkaConsumerGroupOffset` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaConsumerGroupOffsetSerializer = {
  parse(json: any, path = "$"): KafkaConsumerGroupOffset {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "committed_offset",
        "end_offset",
        "lag",
        "partition",
        "topic",
      ]),
      committedOffset:
        json["committed_offset"] != null
          ? decodeInteger(json["committed_offset"], path, "committed_offset")
          : json["committed_offset"],
      endOffset: decodeInteger(json["end_offset"], path, "end_offset"),
      lag: json["lag"] != null ? decodeInteger(json["lag"], path, "lag") : json["lag"],
      partition: decodeInteger(json["partition"], path, "partition"),
      topic: decodeString(json["topic"], path, "topic"),
    };
  },

  serialize(value: KafkaConsumerGroupOffset): any {
    return {
      ...extraProperties(value, [
        "committedOffset",
        "endOffset",
        "lag",
        "partition",
        "topic",
      ]),
      committed_offset: value.committedOffset,
      end_offset: value.endOffset,
      lag: value.lag,
      partition: value.partition,
      topic: value.topic,
    };
  },
};
