// this file is @generated
import { decodeString } from "../decode.js";

export const KafkaOperationDto = {
  Read: "read",
  Write: "write",
  Create: "create",
  Delete: "delete",
  Alter: "alter",
  Describe: "describe",
  DescribeConfigs: "describe_configs",
  AlterConfigs: "alter_configs",
} as const;
export type KafkaOperationDto =
  (typeof KafkaOperationDto)[keyof typeof KafkaOperationDto];

/** Converts `KafkaOperationDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaOperationDtoSerializer = {
  parse(json: any, path = "$"): KafkaOperationDto {
    return decodeString(json, path) as KafkaOperationDto;
  },

  serialize(value: KafkaOperationDto | (string & {})): any {
    return value;
  },
};
