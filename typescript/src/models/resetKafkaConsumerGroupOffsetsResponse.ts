// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type KafkaConsumerGroupOffsetChange,
  KafkaConsumerGroupOffsetChangeSerializer,
} from "./kafkaConsumerGroupOffsetChange.js";

export interface ResetKafkaConsumerGroupOffsetsResponse {
  dryRun: boolean;
  offsets: KafkaConsumerGroupOffsetChange[];
}

/** Converts `ResetKafkaConsumerGroupOffsetsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResetKafkaConsumerGroupOffsetsResponseSerializer = {
  parse(json: any, path = "$"): ResetKafkaConsumerGroupOffsetsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["dry_run", "offsets"]),
      dryRun: decodeBoolean(json["dry_run"], path, "dry_run"),
      offsets: decodeList(
        json["offsets"],
        path,
        "offsets",
        (item: any, p: string, i: number) =>
          KafkaConsumerGroupOffsetChangeSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ResetKafkaConsumerGroupOffsetsResponse): any {
    return {
      ...extraProperties(value, ["dryRun", "offsets"]),
      dry_run: value.dryRun,
      offsets: value.offsets.map((item: any) =>
        KafkaConsumerGroupOffsetChangeSerializer.serialize(item)
      ),
    };
  },
};
