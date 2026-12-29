// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface KafkaManagedTopicRef {
  phase: string;
  topicId: string;
}

/** Converts `KafkaManagedTopicRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaManagedTopicRefSerializer = {
  parse(json: any, path = "$"): KafkaManagedTopicRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["phase", "topic_id"]),
      phase: decodeString(json["phase"], path, "phase"),
      topicId: decodeString(json["topic_id"], path, "topic_id"),
    };
  },

  serialize(value: KafkaManagedTopicRef): any {
    return {
      ...extraProperties(value, ["phase", "topicId"]),
      phase: value.phase,
      topic_id: value.topicId,
    };
  },
};
