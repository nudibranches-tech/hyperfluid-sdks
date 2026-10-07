// this file is @generated
import { extraProperties } from "../json.js";

export interface KafkaConsumerGroup {
  groupId: string;
  members: number;
  state: string;
  topics?: string[] | undefined;
}

/** Converts `KafkaConsumerGroup` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaConsumerGroupSerializer = {
  parse(json: any): KafkaConsumerGroup {
    return {
      ...extraProperties(json, ["group_id", "members", "state", "topics"]),
      groupId: json["group_id"],
      members: json["members"],
      state: json["state"],
      topics: json["topics"],
    };
  },

  serialize(value: KafkaConsumerGroup): any {
    return {
      ...extraProperties(value, ["groupId", "members", "state", "topics"]),
      group_id: value.groupId,
      members: value.members,
      state: value.state,
      topics: value.topics,
    };
  },
};
