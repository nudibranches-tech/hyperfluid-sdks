// this file is @generated
import { decodeString } from "../decode.js";
/** What the sandbox reaches whatever its profile says. */
export const CodeAlwaysAllowedDto = {
  AiGateway: "ai_gateway",
  PlatformApi: "platform_api",
  GitHost: "git_host",
} as const;
export type CodeAlwaysAllowedDto =
  (typeof CodeAlwaysAllowedDto)[keyof typeof CodeAlwaysAllowedDto];

/** Converts `CodeAlwaysAllowedDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeAlwaysAllowedDtoSerializer = {
  parse(json: any, path = "$"): CodeAlwaysAllowedDto {
    return decodeString(json, path) as CodeAlwaysAllowedDto;
  },

  serialize(value: CodeAlwaysAllowedDto | (string & {})): any {
    return value;
  },
};
