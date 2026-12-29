// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type KafkaConsumerGroupMember,
  KafkaConsumerGroupMemberSerializer,
} from "./kafkaConsumerGroupMember.js";
import {
  type KafkaConsumerGroupOffset,
  KafkaConsumerGroupOffsetSerializer,
} from "./kafkaConsumerGroupOffset.js";

export interface KafkaConsumerGroupDetail {
  groupId: string;
  members: KafkaConsumerGroupMember[];
  offsets: KafkaConsumerGroupOffset[];
  protocol: string;
  state: string;
}

/** Converts `KafkaConsumerGroupDetail` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaConsumerGroupDetailSerializer = {
  parse(json: any, path = "$"): KafkaConsumerGroupDetail {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["group_id", "members", "offsets", "protocol", "state"]),
      groupId: decodeString(json["group_id"], path, "group_id"),
      members: decodeList(
        json["members"],
        path,
        "members",
        (item: any, p: string, i: number) =>
          KafkaConsumerGroupMemberSerializer.parse(item, decodePath(p, i))
      ),
      offsets: decodeList(
        json["offsets"],
        path,
        "offsets",
        (item: any, p: string, i: number) =>
          KafkaConsumerGroupOffsetSerializer.parse(item, decodePath(p, i))
      ),
      protocol: decodeString(json["protocol"], path, "protocol"),
      state: decodeString(json["state"], path, "state"),
    };
  },

  serialize(value: KafkaConsumerGroupDetail): any {
    return {
      ...extraProperties(value, ["groupId", "members", "offsets", "protocol", "state"]),
      group_id: value.groupId,
      members: value.members.map((item: any) =>
        KafkaConsumerGroupMemberSerializer.serialize(item)
      ),
      offsets: value.offsets.map((item: any) =>
        KafkaConsumerGroupOffsetSerializer.serialize(item)
      ),
      protocol: value.protocol,
      state: value.state,
    };
  },
};
