// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** An `application` Kafka client of a `grants`-mode cluster of the same harbor. */
export interface FlinkKafkaClientDto {
  clientId: string;
}

/** Converts `FlinkKafkaClientDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkKafkaClientDtoSerializer = {
  parse(json: any, path = "$"): FlinkKafkaClientDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["client_id"]),
      clientId: decodeString(json["client_id"], path, "client_id"),
    };
  },

  serialize(value: FlinkKafkaClientDto): any {
    return {
      ...extraProperties(value, ["clientId"]),
      client_id: value.clientId,
    };
  },
};
