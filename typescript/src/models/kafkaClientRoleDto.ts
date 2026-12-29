// this file is @generated
import { decodeString } from "../decode.js";
/** The role of a Kafka client (snake_case on the wire). */
export const KafkaClientRoleDto = {
  Application: "application",
  Console: "console",
  Ops: "ops",
  Registry: "registry",
  Connect: "connect",
  Mirror: "mirror",
} as const;
export type KafkaClientRoleDto =
  (typeof KafkaClientRoleDto)[keyof typeof KafkaClientRoleDto];

/** Converts `KafkaClientRoleDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaClientRoleDtoSerializer = {
  parse(json: any, path = "$"): KafkaClientRoleDto {
    return decodeString(json, path) as KafkaClientRoleDto;
  },

  serialize(value: KafkaClientRoleDto | (string & {})): any {
    return value;
  },
};
