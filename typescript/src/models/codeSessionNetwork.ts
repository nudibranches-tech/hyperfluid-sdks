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
  type WorkloadEgressStatus,
  WorkloadEgressStatusSerializer,
} from "./workloadEgressStatus.js";
/**
 * The sandbox's network: the egress lists its profile attaches, what the
 * platform resolved for them, and what was refused.
 */
export interface CodeSessionNetwork {
  alwaysAllowed: (CodeAlwaysAllowedDto | (string & {}))[];
  /** Refused destinations over the last `window_secs`, most recent first. */
  blocked: CodeBlockedDestination[];
  /**
   * `false` when flow visibility is off or did not answer: `blocked` is then empty without
   * meaning nothing was refused.
   */
  blockedAvailable: boolean;
  egress?: WorkloadEgressStatus | null | undefined;
  /** The egress lists of the environment the session's profile attaches. */
  lists: string[];
  windowSecs: number;
}

/** Converts `CodeSessionNetwork` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSessionNetworkSerializer = {
  parse(json: any, path = "$"): CodeSessionNetwork {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "always_allowed",
        "blocked",
        "blocked_available",
        "egress",
        "lists",
        "window_secs",
      ]),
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
      egress:
        json["egress"] != null
          ? WorkloadEgressStatusSerializer.parse(
              json["egress"],
              decodePath(path, "egress")
            )
          : json["egress"],
      lists: decodeList(json["lists"], path, "lists", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      windowSecs: decodeInteger(json["window_secs"], path, "window_secs"),
    };
  },

  serialize(value: CodeSessionNetwork): any {
    return {
      ...extraProperties(value, [
        "alwaysAllowed",
        "blocked",
        "blockedAvailable",
        "egress",
        "lists",
        "windowSecs",
      ]),
      always_allowed: value.alwaysAllowed.map((item: any) =>
        CodeAlwaysAllowedDtoSerializer.serialize(item)
      ),
      blocked: value.blocked.map((item: any) =>
        CodeBlockedDestinationSerializer.serialize(item)
      ),
      blocked_available: value.blockedAvailable,
      egress:
        value.egress != null
          ? WorkloadEgressStatusSerializer.serialize(value.egress)
          : value.egress,
      lists: value.lists,
      window_secs: value.windowSecs,
    };
  },
};
