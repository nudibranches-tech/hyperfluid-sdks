// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type CodePermissionModeDto,
  CodePermissionModeDtoSerializer,
} from "./codePermissionModeDto.js";
import { type CodeSecretRefDto, CodeSecretRefDtoSerializer } from "./codeSecretRefDto.js";
/**
 * A fork carries the source's conversation and repository list, nothing
 * else: its workspace is a fresh one, each repository cloned on a new working
 * branch with the forker's own credentials, under the forker's own profile.
 */
export interface ForkCodeSessionRequest {
  agent?: string | null | undefined;
  /**
   * Your own credential per repository name. Required for each
   * credentialed repository of another member's session (theirs never
   * follows the fork) unless it is on the in-cluster forge; the owner's
   * fork keeps the source's.
   */
  credentials?: { [key: string]: CodeSecretRefDto } | undefined;
  effort?: string | null | undefined;
  model?: string | null | undefined;
  permissionMode?: CodePermissionModeDto | null | undefined;
  /**
   * Sandbox profile name, one the caller may use; absent = the built-in
   * Default, never the source's.
   */
  profile?: string | null | undefined;
  /** Optional first prompt of the fork, queued until it is ready. */
  prompt?: string | null | undefined;
}

/** Converts `ForkCodeSessionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ForkCodeSessionRequestSerializer = {
  parse(json: any, path = "$"): ForkCodeSessionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "agent",
        "credentials",
        "effort",
        "model",
        "permission_mode",
        "profile",
        "prompt",
      ]),
      agent:
        json["agent"] != null
          ? decodeString(json["agent"], path, "agent")
          : json["agent"],
      credentials:
        json["credentials"] != null
          ? decodeMap(
              json["credentials"],
              path,
              "credentials",
              (entry: any, p: string, key: string) =>
                CodeSecretRefDtoSerializer.parse(entry, decodePath(p, key))
            )
          : undefined,
      effort:
        json["effort"] != null
          ? decodeString(json["effort"], path, "effort")
          : json["effort"],
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      permissionMode:
        json["permission_mode"] != null
          ? CodePermissionModeDtoSerializer.parse(
              json["permission_mode"],
              decodePath(path, "permission_mode")
            )
          : json["permission_mode"],
      profile:
        json["profile"] != null
          ? decodeString(json["profile"], path, "profile")
          : json["profile"],
      prompt:
        json["prompt"] != null
          ? decodeString(json["prompt"], path, "prompt")
          : json["prompt"],
    };
  },

  serialize(value: ForkCodeSessionRequest): any {
    return {
      ...extraProperties(value, [
        "agent",
        "credentials",
        "effort",
        "model",
        "permissionMode",
        "profile",
        "prompt",
      ]),
      agent: value.agent,
      credentials:
        value.credentials != null
          ? Object.fromEntries(
              Object.entries(value.credentials).map(([key, entry]) => [
                key,
                CodeSecretRefDtoSerializer.serialize(entry),
              ])
            )
          : undefined,
      effort: value.effort,
      model: value.model,
      permission_mode:
        value.permissionMode != null
          ? CodePermissionModeDtoSerializer.serialize(value.permissionMode)
          : value.permissionMode,
      profile: value.profile,
      prompt: value.prompt,
    };
  },
};
