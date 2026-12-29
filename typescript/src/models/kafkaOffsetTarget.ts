// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath } from "../decode.js";
import {
  type KafkaOffsetTargetKind,
  KafkaOffsetTargetKindSerializer,
} from "./kafkaOffsetTargetKind.js";
/**
 * `timestamp_ms` is required for `timestamp`, `offset` for `offset`; the other kinds take
 * neither.
 */
export interface KafkaOffsetTarget {
  kind: KafkaOffsetTargetKind;
  offset?: number | null | undefined;
  timestampMs?: number | null | undefined;
}

/** Converts `KafkaOffsetTarget` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaOffsetTargetSerializer = {
  parse(json: any, path = "$"): KafkaOffsetTarget {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "offset", "timestamp_ms"]),
      kind: KafkaOffsetTargetKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      offset:
        json["offset"] != null
          ? decodeInteger(json["offset"], path, "offset")
          : json["offset"],
      timestampMs:
        json["timestamp_ms"] != null
          ? decodeInteger(json["timestamp_ms"], path, "timestamp_ms")
          : json["timestamp_ms"],
    };
  },

  serialize(value: KafkaOffsetTarget): any {
    return {
      ...extraProperties(value, ["kind", "offset", "timestampMs"]),
      kind: KafkaOffsetTargetKindSerializer.serialize(value.kind),
      offset: value.offset,
      timestamp_ms: value.timestampMs,
    };
  },
};
