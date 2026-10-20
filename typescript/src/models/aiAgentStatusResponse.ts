// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AiAgentMailStatusDto,
  AiAgentMailStatusDtoSerializer,
} from "./aiAgentMailStatusDto.js";

export interface AiAgentStatusResponse {
  mail?: AiAgentMailStatusDto | null | undefined;
  /** Human-readable detail for the current phase. */
  message?: string | null | undefined;
  /**
   * Operator-reported phase: Pending, Provisioning, AwaitingServiceAccount,
   * AwaitingRuntime, Running, Failed, Terminating.
   */
  phase: string;
}

/** Converts `AiAgentStatusResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentStatusResponseSerializer = {
  parse(json: any, path = "$"): AiAgentStatusResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["mail", "message", "phase"]),
      mail:
        json["mail"] != null
          ? AiAgentMailStatusDtoSerializer.parse(json["mail"], decodePath(path, "mail"))
          : json["mail"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      phase: decodeString(json["phase"], path, "phase"),
    };
  },

  serialize(value: AiAgentStatusResponse): any {
    return {
      ...extraProperties(value, ["mail", "message", "phase"]),
      mail:
        value.mail != null
          ? AiAgentMailStatusDtoSerializer.serialize(value.mail)
          : value.mail,
      message: value.message,
      phase: value.phase,
    };
  },
};
