// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type CodeAlwaysAllowedDto,
  CodeAlwaysAllowedDtoSerializer,
} from "./codeAlwaysAllowedDto.js";
import {
  type CodeBlockedDestination,
  CodeBlockedDestinationSerializer,
} from "./codeBlockedDestination.js";
import {
  type CodeNetworkAccessDto,
  CodeNetworkAccessDtoSerializer,
} from "./codeNetworkAccessDto.js";
/** The sandbox's network: what its profile opens and what was refused. */
export interface CodeSessionNetwork {
  access: CodeNetworkAccessDto | (string & {});
  /** Internet hosts the policy allows, as the operator applied it. */
  allowed: string[];
  alwaysAllowed: (CodeAlwaysAllowedDto | (string & {}))[];
  /** Refused destinations over the last `window_secs`, most recent first. */
  blocked: CodeBlockedDestination[];
  /**
   * `false` when flow visibility (Cilium Hubble) is off or did not
   * answer: `blocked` is then empty without meaning nothing was refused.
   */
  blockedAvailable: boolean;
  /** The curated package registries are reachable. */
  packageManagers: boolean;
  windowSecs: number;
}

/** Converts `CodeSessionNetwork` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSessionNetworkSerializer = {
  parse(json: any, path = "$"): CodeSessionNetwork {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access",
        "allowed",
        "always_allowed",
        "blocked",
        "blocked_available",
        "package_managers",
        "window_secs",
      ]),
      access: CodeNetworkAccessDtoSerializer.parse(
        json["access"],
        decodePath(path, "access")
      ),
      allowed: decodeList(
        json["allowed"],
        path,
        "allowed",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      alwaysAllowed: decodeList(
        json["always_allowed"],
        path,
        "always_allowed",
        (item: any, p: string, i: number) =>
          CodeAlwaysAllowedDtoSerializer.parse(item, decodePath(p, i))
      ),
      blocked: decodeList(
        json["blocked"],
        path,
        "blocked",
        (item: any, p: string, i: number) =>
          CodeBlockedDestinationSerializer.parse(item, decodePath(p, i))
      ),
      blockedAvailable: decodeBoolean(
        json["blocked_available"],
        path,
        "blocked_available"
      ),
      packageManagers: decodeBoolean(json["package_managers"], path, "package_managers"),
      windowSecs: decodeInteger(json["window_secs"], path, "window_secs"),
    };
  },

  serialize(value: CodeSessionNetwork): any {
    return {
      ...extraProperties(value, [
        "access",
        "allowed",
        "alwaysAllowed",
        "blocked",
        "blockedAvailable",
        "packageManagers",
        "windowSecs",
      ]),
      access: CodeNetworkAccessDtoSerializer.serialize(value.access),
      allowed: value.allowed,
      always_allowed: value.alwaysAllowed.map((item: any) =>
        CodeAlwaysAllowedDtoSerializer.serialize(item)
      ),
      blocked: value.blocked.map((item: any) =>
        CodeBlockedDestinationSerializer.serialize(item)
      ),
      blocked_available: value.blockedAvailable,
      package_managers: value.packageManagers,
      window_secs: value.windowSecs,
    };
  },
};
