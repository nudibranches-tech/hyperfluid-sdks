// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type EventAgent, EventAgentSerializer } from "./eventAgent.js";
/**
 * One step in the activity of a Change. `kind` is the event's word (`created`, `edited`,
 * `run_finished`, `built`, `submitted`, `approved`, `apply_queued`, `applied`, `released`,
 * `pinned`, `signed_off`, `shipped`, `closed`…); the console puts it into words with `data`.
 */
export interface ChangeEventView {
  actorId?: string | null | undefined;
  /** `human`, `ai`, `forge` or `system`. */
  actorKind: string;
  agent?: (EventAgent | (string & {})) | null | undefined;
  at: Date;
  data: { [key: string]: unknown };
  kind: string;
  /** The person an AI or a system step acted for. */
  onBehalfOf?: string | null | undefined;
}

/** Converts `ChangeEventView` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChangeEventViewSerializer = {
  parse(json: any, path = "$"): ChangeEventView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor_id",
        "actor_kind",
        "agent",
        "at",
        "data",
        "kind",
        "on_behalf_of",
      ]),
      actorId:
        json["actor_id"] != null
          ? decodeString(json["actor_id"], path, "actor_id")
          : json["actor_id"],
      actorKind: decodeString(json["actor_kind"], path, "actor_kind"),
      agent:
        json["agent"] != null
          ? EventAgentSerializer.parse(json["agent"], decodePath(path, "agent"))
          : json["agent"],
      at: decodeDateTime(json["at"], path, "at"),
      data: decodeMap(json["data"], path, "data", (entry: any) => entry),
      kind: decodeString(json["kind"], path, "kind"),
      onBehalfOf:
        json["on_behalf_of"] != null
          ? decodeString(json["on_behalf_of"], path, "on_behalf_of")
          : json["on_behalf_of"],
    };
  },

  serialize(value: ChangeEventView): any {
    return {
      ...extraProperties(value, [
        "actorId",
        "actorKind",
        "agent",
        "at",
        "data",
        "kind",
        "onBehalfOf",
      ]),
      actor_id: value.actorId,
      actor_kind: value.actorKind,
      agent:
        value.agent != null ? EventAgentSerializer.serialize(value.agent) : value.agent,
      at: value.at,
      data: value.data,
      kind: value.kind,
      on_behalf_of: value.onBehalfOf,
    };
  },
};
