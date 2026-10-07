// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): AiAgentStatusResponse {
    return {
      ...extraProperties(json, ["mail", "message", "phase"]),
      mail:
        json["mail"] != null
          ? AiAgentMailStatusDtoSerializer.parse(json["mail"])
          : json["mail"],
      message: json["message"],
      phase: json["phase"],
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
