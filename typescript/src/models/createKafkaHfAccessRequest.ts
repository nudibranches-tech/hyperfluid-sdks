// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type KafkaGrantDto, KafkaGrantDtoSerializer } from "./kafkaGrantDto.js";

export interface CreateKafkaHfAccessRequest {
  /** An application client of this Kafka service. */
  clientId: string;
  /** Every operation on every non-reserved topic, group and transactional id. */
  fullAccess?: boolean | null | undefined;
  /** Up to 100 grants. Platform-internal topics and groups are refused. */
  grants?: KafkaGrantDto[] | undefined;
  /** A DNS label of at most 63 characters that does not start with `sys-`. */
  name: string;
}

/** Converts `CreateKafkaHfAccessRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateKafkaHfAccessRequestSerializer = {
  parse(json: any, path = "$"): CreateKafkaHfAccessRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["client_id", "full_access", "grants", "name"]),
      clientId: decodeString(json["client_id"], path, "client_id"),
      fullAccess:
        json["full_access"] != null
          ? decodeBoolean(json["full_access"], path, "full_access")
          : json["full_access"],
      grants:
        json["grants"] != null
          ? decodeList(
              json["grants"],
              path,
              "grants",
              (item: any, p: string, i: number) =>
                KafkaGrantDtoSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: CreateKafkaHfAccessRequest): any {
    return {
      ...extraProperties(value, ["clientId", "fullAccess", "grants", "name"]),
      client_id: value.clientId,
      full_access: value.fullAccess,
      grants:
        value.grants != null
          ? value.grants.map((item: any) => KafkaGrantDtoSerializer.serialize(item))
          : undefined,
      name: value.name,
    };
  },
};
