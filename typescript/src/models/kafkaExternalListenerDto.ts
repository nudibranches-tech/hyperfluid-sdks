// this file is @generated
import { decodeString } from "../decode.js";
/** Which external listener the platform currently renders for the cluster. */
export const KafkaExternalListenerDto = {
  None: "none",
  LegacyNodePort: "legacy_node_port",
  Gateway: "gateway",
} as const;
export type KafkaExternalListenerDto =
  (typeof KafkaExternalListenerDto)[keyof typeof KafkaExternalListenerDto];

/** Converts `KafkaExternalListenerDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaExternalListenerDtoSerializer = {
  parse(json: any, path = "$"): KafkaExternalListenerDto {
    return decodeString(json, path) as KafkaExternalListenerDto;
  },

  serialize(value: KafkaExternalListenerDto | (string & {})): any {
    return value;
  },
};
