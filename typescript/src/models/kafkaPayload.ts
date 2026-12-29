// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type KafkaPayloadEncoding,
  KafkaPayloadEncodingSerializer,
} from "./kafkaPayloadEncoding.js";
/** A key, a value or a header value, decoded. */
export interface KafkaPayload {
  encoding: KafkaPayloadEncoding | (string & {});
  /** For `json`, `avro`, `protobuf` and `json_schema`. */
  json?: { [key: string]: unknown } | null | undefined;
  /** The registry schema id of a registry-framed payload. */
  schemaId?: number | null | undefined;
  /** The size of the raw payload. */
  sizeBytes: number;
  /** For `utf8`, and the base64 text for `base64`. */
  text?: string | null | undefined;
}

/** Converts `KafkaPayload` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaPayloadSerializer = {
  parse(json: any, path = "$"): KafkaPayload {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["encoding", "json", "schema_id", "size_bytes", "text"]),
      encoding: KafkaPayloadEncodingSerializer.parse(
        json["encoding"],
        decodePath(path, "encoding")
      ),
      json:
        json["json"] != null
          ? decodeMap(json["json"], path, "json", (entry: any) => entry)
          : json["json"],
      schemaId:
        json["schema_id"] != null
          ? decodeInteger(json["schema_id"], path, "schema_id")
          : json["schema_id"],
      sizeBytes: decodeInteger(json["size_bytes"], path, "size_bytes"),
      text:
        json["text"] != null ? decodeString(json["text"], path, "text") : json["text"],
    };
  },

  serialize(value: KafkaPayload): any {
    return {
      ...extraProperties(value, ["encoding", "json", "schemaId", "sizeBytes", "text"]),
      encoding: KafkaPayloadEncodingSerializer.serialize(value.encoding),
      json: value.json,
      schema_id: value.schemaId,
      size_bytes: value.sizeBytes,
      text: value.text,
    };
  },
};
