// this file is @generated
import { decodeString } from "../decode.js";

export const KafkaResourceTypeDto = {
  Topic: "topic",
  Group: "group",
  TransactionalId: "transactional_id",
} as const;
export type KafkaResourceTypeDto =
  (typeof KafkaResourceTypeDto)[keyof typeof KafkaResourceTypeDto];

/** Converts `KafkaResourceTypeDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaResourceTypeDtoSerializer = {
  parse(json: any, path = "$"): KafkaResourceTypeDto {
    return decodeString(json, path) as KafkaResourceTypeDto;
  },

  serialize(value: KafkaResourceTypeDto | (string & {})): any {
    return value;
  },
};
