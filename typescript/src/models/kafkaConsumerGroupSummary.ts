// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodeString } from "../decode.js";

export interface KafkaConsumerGroupSummary {
  groupId: string;
  members: number;
  state: string;
  /** The topics the members are assigned. */
  topics: string[];
  /**
   * The sum of the lag of the partitions the group has committed, over the topics it is
   * assigned or has committed on. Absent when it has committed none.
   */
  totalLag?: number | null | undefined;
}

/** Converts `KafkaConsumerGroupSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaConsumerGroupSummarySerializer = {
  parse(json: any, path = "$"): KafkaConsumerGroupSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["group_id", "members", "state", "topics", "total_lag"]),
      groupId: decodeString(json["group_id"], path, "group_id"),
      members: decodeInteger(json["members"], path, "members"),
      state: decodeString(json["state"], path, "state"),
      topics: decodeList(
        json["topics"],
        path,
        "topics",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      totalLag:
        json["total_lag"] != null
          ? decodeInteger(json["total_lag"], path, "total_lag")
          : json["total_lag"],
    };
  },

  serialize(value: KafkaConsumerGroupSummary): any {
    return {
      ...extraProperties(value, ["groupId", "members", "state", "topics", "totalLag"]),
      group_id: value.groupId,
      members: value.members,
      state: value.state,
      topics: value.topics,
      total_lag: value.totalLag,
    };
  },
};
