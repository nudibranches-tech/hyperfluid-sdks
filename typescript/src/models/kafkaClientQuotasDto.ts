// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface KafkaClientQuotasDto {
  /** Bytes per second a client may consume. */
  consumerByteRate?: number | null | undefined;
  /** Bytes per second a client may produce. */
  producerByteRate?: number | null | undefined;
  /** Share of the broker request handling time, in percent (1 to 1000). */
  requestPercentage?: number | null | undefined;
}

/** Converts `KafkaClientQuotasDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaClientQuotasDtoSerializer = {
  parse(json: any, path = "$"): KafkaClientQuotasDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "consumer_byte_rate",
        "producer_byte_rate",
        "request_percentage",
      ]),
      consumerByteRate:
        json["consumer_byte_rate"] != null
          ? decodeInteger(json["consumer_byte_rate"], path, "consumer_byte_rate")
          : json["consumer_byte_rate"],
      producerByteRate:
        json["producer_byte_rate"] != null
          ? decodeInteger(json["producer_byte_rate"], path, "producer_byte_rate")
          : json["producer_byte_rate"],
      requestPercentage:
        json["request_percentage"] != null
          ? decodeInteger(json["request_percentage"], path, "request_percentage")
          : json["request_percentage"],
    };
  },

  serialize(value: KafkaClientQuotasDto): any {
    return {
      ...extraProperties(value, [
        "consumerByteRate",
        "producerByteRate",
        "requestPercentage",
      ]),
      consumer_byte_rate: value.consumerByteRate,
      producer_byte_rate: value.producerByteRate,
      request_percentage: value.requestPercentage,
    };
  },
};
