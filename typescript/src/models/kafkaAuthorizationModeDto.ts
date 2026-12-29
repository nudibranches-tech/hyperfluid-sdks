// this file is @generated
import { decodeString } from "../decode.js";
/**
 * How clients are authorized on the cluster. `grants` is one-way: a cluster never goes back to
 * `legacy` (409 `KAFKA_AUTHORIZATION_DOWNGRADE`).
 */
export const KafkaAuthorizationModeDto = {
  Legacy: "legacy",
  Grants: "grants",
} as const;
export type KafkaAuthorizationModeDto =
  (typeof KafkaAuthorizationModeDto)[keyof typeof KafkaAuthorizationModeDto];

/** Converts `KafkaAuthorizationModeDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaAuthorizationModeDtoSerializer = {
  parse(json: any, path = "$"): KafkaAuthorizationModeDto {
    return decodeString(json, path) as KafkaAuthorizationModeDto;
  },

  serialize(value: KafkaAuthorizationModeDto | (string & {})): any {
    return value;
  },
};
