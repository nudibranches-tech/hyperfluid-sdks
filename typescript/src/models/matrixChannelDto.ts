// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The bot and room of a Matrix channel. */
export interface MatrixChannelDto {
  botId: string;
  /** The bot's display name, `None` for a bot that no longer exists. */
  botName?: string | null | undefined;
  /** The room id the alerts are posted to. */
  roomId: string;
  /** The alias the room was named by, when it was, for display. */
  roomLabel?: string | null | undefined;
}

/** Converts `MatrixChannelDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const MatrixChannelDtoSerializer = {
  parse(json: any, path = "$"): MatrixChannelDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bot_id", "bot_name", "room_id", "room_label"]),
      botId: decodeString(json["bot_id"], path, "bot_id"),
      botName:
        json["bot_name"] != null
          ? decodeString(json["bot_name"], path, "bot_name")
          : json["bot_name"],
      roomId: decodeString(json["room_id"], path, "room_id"),
      roomLabel:
        json["room_label"] != null
          ? decodeString(json["room_label"], path, "room_label")
          : json["room_label"],
    };
  },

  serialize(value: MatrixChannelDto): any {
    return {
      ...extraProperties(value, ["botId", "botName", "roomId", "roomLabel"]),
      bot_id: value.botId,
      bot_name: value.botName,
      room_id: value.roomId,
      room_label: value.roomLabel,
    };
  },
};
