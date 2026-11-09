// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type AgentDecisionUseDto,
  AgentDecisionUseDtoSerializer,
} from "./agentDecisionUseDto.js";
/**
 * Decision models the agent consults (decision-models.md section 6.2).
 *
 * `routing` is accepted on a routing agent only, `grounding` on an agent that can
 * retrieve content (`search` or `query`). A threshold left out is the runtime's
 * constant (routing 0.80, grounding 0.50) and is never filled in here.
 */
export interface AiAgentDecisionsDto {
  grounding?: AgentDecisionUseDto | null | undefined;
  routing?: AgentDecisionUseDto | null | undefined;
}

/** Converts `AiAgentDecisionsDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentDecisionsDtoSerializer = {
  parse(json: any, path = "$"): AiAgentDecisionsDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["grounding", "routing"]),
      grounding:
        json["grounding"] != null
          ? AgentDecisionUseDtoSerializer.parse(
              json["grounding"],
              decodePath(path, "grounding")
            )
          : json["grounding"],
      routing:
        json["routing"] != null
          ? AgentDecisionUseDtoSerializer.parse(
              json["routing"],
              decodePath(path, "routing")
            )
          : json["routing"],
    };
  },

  serialize(value: AiAgentDecisionsDto): any {
    return {
      ...extraProperties(value, ["grounding", "routing"]),
      grounding:
        value.grounding != null
          ? AgentDecisionUseDtoSerializer.serialize(value.grounding)
          : value.grounding,
      routing:
        value.routing != null
          ? AgentDecisionUseDtoSerializer.serialize(value.routing)
          : value.routing,
    };
  },
};
