// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type KafkaConsumerGroupAssignment,
  KafkaConsumerGroupAssignmentSerializer,
} from "./kafkaConsumerGroupAssignment.js";

export interface KafkaConsumerGroupMember {
  assignments: KafkaConsumerGroupAssignment[];
  clientId: string;
  host: string;
  memberId: string;
}

/** Converts `KafkaConsumerGroupMember` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaConsumerGroupMemberSerializer = {
  parse(json: any, path = "$"): KafkaConsumerGroupMember {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["assignments", "client_id", "host", "member_id"]),
      assignments: decodeList(
        json["assignments"],
        path,
        "assignments",
        (item: any, p: string, i: number) =>
          KafkaConsumerGroupAssignmentSerializer.parse(item, decodePath(p, i))
      ),
      clientId: decodeString(json["client_id"], path, "client_id"),
      host: decodeString(json["host"], path, "host"),
      memberId: decodeString(json["member_id"], path, "member_id"),
    };
  },

  serialize(value: KafkaConsumerGroupMember): any {
    return {
      ...extraProperties(value, ["assignments", "clientId", "host", "memberId"]),
      assignments: value.assignments.map((item: any) =>
        KafkaConsumerGroupAssignmentSerializer.serialize(item)
      ),
      client_id: value.clientId,
      host: value.host,
      member_id: value.memberId,
    };
  },
};
