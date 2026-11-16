// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for a Matrix re-login request on an AI agent. The actor is the
 * enclosing request's `oauth_id`.
 */
export interface AiAgentMatrixReloginRequestedLog {
  /** The agent's object name (`AiAgent` CR). */
  agent: string;
  aiAgentId: string;
  /**
   * The secrets the gateway is given again: the bot's password and its
   * recovery key.
   */
  secretIds: string[];
}

/** Converts `AiAgentMatrixReloginRequestedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentMatrixReloginRequestedLogSerializer = {
  parse(json: any, path = "$"): AiAgentMatrixReloginRequestedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["agent", "ai_agent_id", "secret_ids"]),
      agent: decodeString(json["agent"], path, "agent"),
      aiAgentId: decodeString(json["ai_agent_id"], path, "ai_agent_id"),
      secretIds: decodeList(
        json["secret_ids"],
        path,
        "secret_ids",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: AiAgentMatrixReloginRequestedLog): any {
    return {
      ...extraProperties(value, ["agent", "aiAgentId", "secretIds"]),
      agent: value.agent,
      ai_agent_id: value.aiAgentId,
      secret_ids: value.secretIds,
    };
  },
};
