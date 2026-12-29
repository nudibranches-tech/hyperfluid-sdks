// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface KafkaConsumerGroupAssignment {
  partition: number;
  topic: string;
}

/** Converts `KafkaConsumerGroupAssignment` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaConsumerGroupAssignmentSerializer = {
  parse(json: any, path = "$"): KafkaConsumerGroupAssignment {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["partition", "topic"]),
      partition: decodeInteger(json["partition"], path, "partition"),
      topic: decodeString(json["topic"], path, "topic"),
    };
  },

  serialize(value: KafkaConsumerGroupAssignment): any {
    return {
      ...extraProperties(value, ["partition", "topic"]),
      partition: value.partition,
      topic: value.topic,
    };
  },
};
