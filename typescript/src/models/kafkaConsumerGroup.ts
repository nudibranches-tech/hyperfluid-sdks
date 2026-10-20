// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodeString } from "../decode.js";

export interface KafkaConsumerGroup {
  groupId: string;
  members: number;
  state: string;
  topics?: string[] | undefined;
}

/** Converts `KafkaConsumerGroup` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaConsumerGroupSerializer = {
  parse(json: any, path = "$"): KafkaConsumerGroup {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["group_id", "members", "state", "topics"]),
      groupId: decodeString(json["group_id"], path, "group_id"),
      members: decodeInteger(json["members"], path, "members"),
      state: decodeString(json["state"], path, "state"),
      topics:
        json["topics"] != null
          ? decodeList(
              json["topics"],
              path,
              "topics",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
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
