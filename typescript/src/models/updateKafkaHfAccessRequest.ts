// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import { type KafkaGrantDto, KafkaGrantDtoSerializer } from "./kafkaGrantDto.js";
/** A field absent keeps its value. */
export interface UpdateKafkaHfAccessRequest {
  fullAccess?: boolean | null | undefined;
  grants?: KafkaGrantDto[] | null | undefined;
}

/** Converts `UpdateKafkaHfAccessRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateKafkaHfAccessRequestSerializer = {
  parse(json: any, path = "$"): UpdateKafkaHfAccessRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["full_access", "grants"]),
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
          : json["grants"],
    };
  },

  serialize(value: UpdateKafkaHfAccessRequest): any {
    return {
      ...extraProperties(value, ["fullAccess", "grants"]),
      full_access: value.fullAccess,
      grants:
        value.grants != null
          ? value.grants.map((item: any) => KafkaGrantDtoSerializer.serialize(item))
          : value.grants,
    };
  },
};
