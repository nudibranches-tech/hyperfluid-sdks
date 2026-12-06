// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeObject } from "../decode.js";
/** What the last test sent through a channel came to. */
export interface ChannelTestDto {
  at: Date;
  /** At least one target accepted the message. */
  delivered: boolean;
}

/** Converts `ChannelTestDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChannelTestDtoSerializer = {
  parse(json: any, path = "$"): ChannelTestDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["at", "delivered"]),
      at: decodeDateTime(json["at"], path, "at"),
      delivered: decodeBoolean(json["delivered"], path, "delivered"),
    };
  },

  serialize(value: ChannelTestDto): any {
    return {
      ...extraProperties(value, ["at", "delivered"]),
      at: value.at,
      delivered: value.delivered,
    };
  },
};
