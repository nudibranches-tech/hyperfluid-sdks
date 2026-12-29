// this file is @generated
import { decodeString } from "../decode.js";
/** Schema registry role of an application client. Absent: none. */
export const KafkaRegistryAccessDto = {
  Read: "read",
  Write: "write",
} as const;
export type KafkaRegistryAccessDto =
  (typeof KafkaRegistryAccessDto)[keyof typeof KafkaRegistryAccessDto];

/** Converts `KafkaRegistryAccessDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaRegistryAccessDtoSerializer = {
  parse(json: any, path = "$"): KafkaRegistryAccessDto {
    return decodeString(json, path) as KafkaRegistryAccessDto;
  },

  serialize(value: KafkaRegistryAccessDto | (string & {})): any {
    return value;
  },
};
