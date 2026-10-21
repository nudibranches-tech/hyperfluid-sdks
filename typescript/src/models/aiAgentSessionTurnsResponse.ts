// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type AiAgentSessionTurn,
  AiAgentSessionTurnSerializer,
} from "./aiAgentSessionTurn.js";

export interface AiAgentSessionTurnsResponse {
  turns: AiAgentSessionTurn[];
}

/** Converts `AiAgentSessionTurnsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentSessionTurnsResponseSerializer = {
  parse(json: any, path = "$"): AiAgentSessionTurnsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["turns"]),
      turns: decodeList(json["turns"], path, "turns", (item: any, p: string, i: number) =>
        AiAgentSessionTurnSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: AiAgentSessionTurnsResponse): any {
    return {
      ...extraProperties(value, ["turns"]),
      turns: value.turns.map((item: any) => AiAgentSessionTurnSerializer.serialize(item)),
    };
  },
};
