// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeList,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ActivityChange, ActivityChangeSerializer } from "./activityChange.js";
import { type EnvironmentKind, EnvironmentKindSerializer } from "./environmentKind.js";
import { type EventAgent, EventAgentSerializer } from "./eventAgent.js";
import { type ReleaseRef, ReleaseRefSerializer } from "./releaseRef.js";
/** One row of the Activity. */
export interface ActivityEvent {
  /** Absent when nothing recorded who. */
  actorId?: string | null | undefined;
  /** `human`, `ai`, `forge` or `system`. */
  actorKind: string;
  agent?: (EventAgent | (string & {})) | null | undefined;
  at: Date;
  /**
   * The Changes the release carries, on a release's row: a Change's filter shows how it went
   * live.
   */
  carried: string[];
  change?: ActivityChange | null | undefined;
  /** What the kind needs to be put into words (a Change's event data as recorded). */
  data: { [key: string]: unknown };
  environment?: (EnvironmentKind | (string & {})) | null | undefined;
  fromRelease?: ReleaseRef | null | undefined;
  /**
   * A Change's event kind (`created`, `approved`, `applied`…), or one of the release's:
   * `release_cut`, `release_built`, `release_failed`, `pinned`, `returned`, `checks_run`,
   * `signed_off`.
   */
  kind: string;
  /** The person an AI or a system step acted for. */
  onBehalfOf?: string | null | undefined;
  release?: ReleaseRef | null | undefined;
}

/** Converts `ActivityEvent` values from (`parse`) and to (`serialize`) their JSON form. */
export const ActivityEventSerializer = {
  parse(json: any, path = "$"): ActivityEvent {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor_id",
        "actor_kind",
        "agent",
        "at",
        "carried",
        "change",
        "data",
        "environment",
        "from_release",
        "kind",
        "on_behalf_of",
        "release",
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
      carried: decodeList(
        json["carried"],
        path,
        "carried",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      change:
        json["change"] != null
          ? ActivityChangeSerializer.parse(json["change"], decodePath(path, "change"))
          : json["change"],
      data: decodeMap(json["data"], path, "data", (entry: any) => entry),
      environment:
        json["environment"] != null
          ? EnvironmentKindSerializer.parse(
              json["environment"],
              decodePath(path, "environment")
            )
          : json["environment"],
      fromRelease:
        json["from_release"] != null
          ? ReleaseRefSerializer.parse(
              json["from_release"],
              decodePath(path, "from_release")
            )
          : json["from_release"],
      kind: decodeString(json["kind"], path, "kind"),
      onBehalfOf:
        json["on_behalf_of"] != null
          ? decodeString(json["on_behalf_of"], path, "on_behalf_of")
          : json["on_behalf_of"],
      release:
        json["release"] != null
          ? ReleaseRefSerializer.parse(json["release"], decodePath(path, "release"))
          : json["release"],
    };
  },

  serialize(value: ActivityEvent): any {
    return {
      ...extraProperties(value, [
        "actorId",
        "actorKind",
        "agent",
        "at",
        "carried",
        "change",
        "data",
        "environment",
        "fromRelease",
        "kind",
        "onBehalfOf",
        "release",
      ]),
      actor_id: value.actorId,
      actor_kind: value.actorKind,
      agent:
        value.agent != null ? EventAgentSerializer.serialize(value.agent) : value.agent,
      at: value.at,
      carried: value.carried,
      change:
        value.change != null
          ? ActivityChangeSerializer.serialize(value.change)
          : value.change,
      data: value.data,
      environment:
        value.environment != null
          ? EnvironmentKindSerializer.serialize(value.environment)
          : value.environment,
      from_release:
        value.fromRelease != null
          ? ReleaseRefSerializer.serialize(value.fromRelease)
          : value.fromRelease,
      kind: value.kind,
      on_behalf_of: value.onBehalfOf,
      release:
        value.release != null
          ? ReleaseRefSerializer.serialize(value.release)
          : value.release,
    };
  },
};
