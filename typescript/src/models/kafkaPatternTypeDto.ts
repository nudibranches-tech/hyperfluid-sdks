// this file is @generated
import { decodeString } from "../decode.js";

export const KafkaPatternTypeDto = {
  Literal: "literal",
  Prefixed: "prefixed",
} as const;
export type KafkaPatternTypeDto =
  (typeof KafkaPatternTypeDto)[keyof typeof KafkaPatternTypeDto];

/** Converts `KafkaPatternTypeDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaPatternTypeDtoSerializer = {
  parse(json: any, path = "$"): KafkaPatternTypeDto {
    return decodeString(json, path) as KafkaPatternTypeDto;
  },

  serialize(value: KafkaPatternTypeDto | (string & {})): any {
    return value;
  },
};
