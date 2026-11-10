// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AiAgentMailModeDto,
  AiAgentMailModeDtoSerializer,
} from "./aiAgentMailModeDto.js";
import {
  type AiAgentMailboxPhaseDto,
  AiAgentMailboxPhaseDtoSerializer,
} from "./aiAgentMailboxPhaseDto.js";
/**
 * Mail runtime state (PRD-006 FR7): mode, resolved address, and — managed
 * mode only — a phase/message mirroring the owned `MailAccount`. Read-only,
 * sourced verbatim from `AiAgent.status.mail` (the console never talks to
 * Stalwart, ADR-0027 §2).
 */
export interface AiAgentMailStatusDto {
  /**
   * The address the agent is reachable at. `None` in managed mode until
   * the mailbox is provisioned.
   */
  address?: string | null | undefined;
  message?: string | null | undefined;
  mode: AiAgentMailModeDto | (string & {});
  phase?: (AiAgentMailboxPhaseDto | (string & {})) | null | undefined;
}

/** Converts `AiAgentMailStatusDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentMailStatusDtoSerializer = {
  parse(json: any, path = "$"): AiAgentMailStatusDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["address", "message", "mode", "phase"]),
      address:
        json["address"] != null
          ? decodeString(json["address"], path, "address")
          : json["address"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      mode: AiAgentMailModeDtoSerializer.parse(json["mode"], decodePath(path, "mode")),
      phase:
        json["phase"] != null
          ? AiAgentMailboxPhaseDtoSerializer.parse(
              json["phase"],
              decodePath(path, "phase")
            )
          : json["phase"],
    };
  },

  serialize(value: AiAgentMailStatusDto): any {
    return {
      ...extraProperties(value, ["address", "message", "mode", "phase"]),
      address: value.address,
      message: value.message,
      mode: AiAgentMailModeDtoSerializer.serialize(value.mode),
      phase:
        value.phase != null
          ? AiAgentMailboxPhaseDtoSerializer.serialize(value.phase)
          : value.phase,
    };
  },
};
