// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for a Matrix re-login request on an organization's alert bot
 * (ADR-0069). The actor is the enclosing request's `oauth_id`.
 */
export interface MatrixBotReloginRequestedLog {
  /** The bot's display name. */
  bot: string;
  botId: string;
  /**
   * The secrets the notifier is given again: the bot's password and its
   * recovery key.
   */
  secretIds: string[];
}

/** Converts `MatrixBotReloginRequestedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const MatrixBotReloginRequestedLogSerializer = {
  parse(json: any, path = "$"): MatrixBotReloginRequestedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bot", "bot_id", "secret_ids"]),
      bot: decodeString(json["bot"], path, "bot"),
      botId: decodeString(json["bot_id"], path, "bot_id"),
      secretIds: decodeList(
        json["secret_ids"],
        path,
        "secret_ids",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: MatrixBotReloginRequestedLog): any {
    return {
      ...extraProperties(value, ["bot", "botId", "secretIds"]),
      bot: value.bot,
      bot_id: value.botId,
      secret_ids: value.secretIds,
    };
  },
};
