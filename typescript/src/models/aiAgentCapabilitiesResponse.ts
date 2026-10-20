// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type AiAgentCapabilityResponse,
  AiAgentCapabilityResponseSerializer,
} from "./aiAgentCapabilityResponse.js";

export interface AiAgentCapabilitiesResponse {
  capabilities: AiAgentCapabilityResponse[];
}

/** Converts `AiAgentCapabilitiesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentCapabilitiesResponseSerializer = {
  parse(json: any, path = "$"): AiAgentCapabilitiesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["capabilities"]),
      capabilities: decodeList(
        json["capabilities"],
        path,
        "capabilities",
        (item: any, p: string, i: number) =>
          AiAgentCapabilityResponseSerializer.parse(item, decodePath(p, i))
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
