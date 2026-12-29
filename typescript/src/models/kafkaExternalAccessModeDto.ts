// this file is @generated
import { decodeString } from "../decode.js";

export const KafkaExternalAccessModeDto = {
  Disabled: "disabled",
  Gateway: "gateway",
} as const;
export type KafkaExternalAccessModeDto =
  (typeof KafkaExternalAccessModeDto)[keyof typeof KafkaExternalAccessModeDto];

/** Converts `KafkaExternalAccessModeDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaExternalAccessModeDtoSerializer = {
  parse(json: any, path = "$"): KafkaExternalAccessModeDto {
    return decodeString(json, path) as KafkaExternalAccessModeDto;
  },

  serialize(value: KafkaExternalAccessModeDto | (string & {})): any {
    return value;
  },
};
