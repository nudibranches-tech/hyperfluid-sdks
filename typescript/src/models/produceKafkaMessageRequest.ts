// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type KafkaHeaderInput, KafkaHeaderInputSerializer } from "./kafkaHeaderInput.js";
import {
  type KafkaValueEncoding,
  KafkaValueEncodingSerializer,
} from "./kafkaValueEncoding.js";

export interface ProduceKafkaMessageRequest {
  headers?: KafkaHeaderInput[] | undefined;
  /** Produced as UTF-8. */
  key?: string | null | undefined;
  /** Absent: the broker's partitioner picks. */
  partition?: number | null | undefined;
  /** At most 1 MiB once decoded. */
  value: string;
  valueEncoding: KafkaValueEncoding;
}

/** Converts `ProduceKafkaMessageRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProduceKafkaMessageRequestSerializer = {
  parse(json: any, path = "$"): ProduceKafkaMessageRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "headers",
        "key",
        "partition",
        "value",
        "value_encoding",
      ]),
      headers:
        json["headers"] != null
          ? decodeList(
              json["headers"],
              path,
              "headers",
              (item: any, p: string, i: number) =>
                KafkaHeaderInputSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      key: json["key"] != null ? decodeString(json["key"], path, "key") : json["key"],
      partition:
        json["partition"] != null
          ? decodeInteger(json["partition"], path, "partition")
          : json["partition"],
      value: decodeString(json["value"], path, "value"),
      valueEncoding: KafkaValueEncodingSerializer.parse(
        json["value_encoding"],
        decodePath(path, "value_encoding")
      ),
    };
  },

  serialize(value: ProduceKafkaMessageRequest): any {
    return {
      ...extraProperties(value, [
        "headers",
        "key",
        "partition",
        "value",
        "valueEncoding",
      ]),
      headers:
        value.headers != null
          ? value.headers.map((item: any) => KafkaHeaderInputSerializer.serialize(item))
          : undefined,
      key: value.key,
      partition: value.partition,
      value: value.value,
      value_encoding: KafkaValueEncodingSerializer.serialize(value.valueEncoding),
    };
  },
};
