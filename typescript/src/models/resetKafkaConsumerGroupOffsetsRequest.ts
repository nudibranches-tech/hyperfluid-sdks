// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type KafkaOffsetResetTopic,
  KafkaOffsetResetTopicSerializer,
} from "./kafkaOffsetResetTopic.js";
import {
  type KafkaOffsetTarget,
  KafkaOffsetTargetSerializer,
} from "./kafkaOffsetTarget.js";

export interface ResetKafkaConsumerGroupOffsetsRequest {
  /** Required: a reset the caller forgot to flag is never run by default. */
  dryRun: boolean;
  target: KafkaOffsetTarget;
  topics: KafkaOffsetResetTopic[];
}

/** Converts `ResetKafkaConsumerGroupOffsetsRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResetKafkaConsumerGroupOffsetsRequestSerializer = {
  parse(json: any, path = "$"): ResetKafkaConsumerGroupOffsetsRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["dry_run", "target", "topics"]),
      dryRun: decodeBoolean(json["dry_run"], path, "dry_run"),
      target: KafkaOffsetTargetSerializer.parse(
        json["target"],
        decodePath(path, "target")
      ),
      topics: decodeList(
        json["topics"],
        path,
        "topics",
        (item: any, p: string, i: number) =>
          KafkaOffsetResetTopicSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ResetKafkaConsumerGroupOffsetsRequest): any {
    return {
      ...extraProperties(value, ["dryRun", "target", "topics"]),
      dry_run: value.dryRun,
      target: KafkaOffsetTargetSerializer.serialize(value.target),
      topics: value.topics.map((item: any) =>
        KafkaOffsetResetTopicSerializer.serialize(item)
      ),
    };
  },
};
