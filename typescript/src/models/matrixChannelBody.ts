// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * The bot and room a Matrix channel write names. `room` is a room id (`!…`) or an alias
 * (`#…`): an alias is resolved through the bot, and only the id is stored.
 */
export interface MatrixChannelBody {
  botId: string;
  room: string;
}

/** Converts `MatrixChannelBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const MatrixChannelBodySerializer = {
  parse(json: any, path = "$"): MatrixChannelBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bot_id", "room"]),
      botId: decodeString(json["bot_id"], path, "bot_id"),
      room: decodeString(json["room"], path, "room"),
    };
  },

  serialize(value: MatrixChannelBody): any {
    return {
      ...extraProperties(value, ["botId", "room"]),
      bot_id: value.botId,
      room: value.room,
    };
  },
};
