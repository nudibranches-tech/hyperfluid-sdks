// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodeString } from "../decode.js";
/** A topic to reset. Without `partitions`, every partition of the topic. */
export interface KafkaOffsetResetTopic {
  partitions?: number[] | null | undefined;
  topic: string;
}

/** Converts `KafkaOffsetResetTopic` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaOffsetResetTopicSerializer = {
  parse(json: any, path = "$"): KafkaOffsetResetTopic {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["partitions", "topic"]),
      partitions:
        json["partitions"] != null
          ? decodeList(
              json["partitions"],
              path,
              "partitions",
              (item: any, p: string, i: number) => decodeInteger(item, p, i)
            )
          : json["partitions"],
      topic: decodeString(json["topic"], path, "topic"),
    };
  },

  serialize(value: KafkaOffsetResetTopic): any {
    return {
      ...extraProperties(value, ["partitions", "topic"]),
      partitions: value.partitions,
      topic: value.topic,
    };
  },
};
