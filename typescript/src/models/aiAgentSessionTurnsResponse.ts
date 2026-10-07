// this file is @generated
import { extraProperties } from "../json.js";
import {
  type AiAgentSessionTurn,
  AiAgentSessionTurnSerializer,
} from "./aiAgentSessionTurn.js";

export interface AiAgentSessionTurnsResponse {
  turns: AiAgentSessionTurn[];
}

/** Converts `AiAgentSessionTurnsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentSessionTurnsResponseSerializer = {
  parse(json: any): AiAgentSessionTurnsResponse {
    return {
      ...extraProperties(json, ["turns"]),
      turns: json["turns"].map((item: any) => AiAgentSessionTurnSerializer.parse(item)),
    };
  },

  serialize(value: AiAgentSessionTurnsResponse): any {
    return {
      ...extraProperties(value, ["turns"]),
      turns: value.turns.map((item: any) => AiAgentSessionTurnSerializer.serialize(item)),
    };
  },
};
