// this file is @generated
import { extraProperties } from "../json.js";
import {
  type AiAgentCapabilityResponse,
  AiAgentCapabilityResponseSerializer,
} from "./aiAgentCapabilityResponse.js";

export interface AiAgentCapabilitiesResponse {
  capabilities: AiAgentCapabilityResponse[];
}

/** Converts `AiAgentCapabilitiesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentCapabilitiesResponseSerializer = {
  parse(json: any): AiAgentCapabilitiesResponse {
    return {
      ...extraProperties(json, ["capabilities"]),
      capabilities: json["capabilities"].map((item: any) =>
        AiAgentCapabilityResponseSerializer.parse(item)
      ),
    };
  },

  serialize(value: AiAgentCapabilitiesResponse): any {
    return {
      ...extraProperties(value, ["capabilities"]),
      capabilities: value.capabilities.map((item: any) =>
        AiAgentCapabilityResponseSerializer.serialize(item)
      ),
    };
  },
};
