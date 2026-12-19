// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type CodeAccessAskStateDto,
  CodeAccessAskStateDtoSerializer,
} from "./codeAccessAskStateDto.js";
/** One permission a session's agent asked its owner for, and what became of it. */
export interface CodeAccessAsk {
  /**
   * On a decision's answer: the agent could not be told of it, the owner
   * should write to it.
   */
  agentNotTold?: boolean | null | undefined;
  createdAt: Date;
  decidedAt?: Date | null | undefined;
  /** The owner's note to the agent. */
  decisionNote?: string | null | undefined;
  /**
   * On a granted ask, the scopes granted, the one asked for or narrower
   * ones; empty is organization-wide. The access lasts until the session is
   * deleted.
   */
  grantedScopes?: string[] | null | undefined;
  /** Shared by the permissions the agent asked for together. */
  groupId: string;
  id: string;
  /**
   * On a pending ask listed by the session's owner who may decide it:
   * whether they hold the permission on the scope asked for, so they can
   * give it as asked.
   */
  ownerCanGrant?: boolean | null | undefined;
  /** The permission key (`container_app:read`). */
  permission: string;
  reason: string;
  /**
   * The queued message that resumes the agent with its group's decisions,
   * until delivered: the agent acknowledges it once it read them itself.
   */
  resumeId?: string | null | undefined;
  /** The scope asked for; absent is organization-wide. */
  scope?: string | null | undefined;
  sessionId: string;
  state: CodeAccessAskStateDto | (string & {});
}

/** Converts `CodeAccessAsk` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeAccessAskSerializer = {
  parse(json: any, path = "$"): CodeAccessAsk {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "agent_not_told",
        "created_at",
        "decided_at",
        "decision_note",
        "granted_scopes",
        "group_id",
        "id",
        "owner_can_grant",
        "permission",
        "reason",
        "resume_id",
        "scope",
        "session_id",
        "state",
      ]),
      agentNotTold:
        json["agent_not_told"] != null
          ? decodeBoolean(json["agent_not_told"], path, "agent_not_told")
          : json["agent_not_told"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      decidedAt:
        json["decided_at"] != null
          ? decodeDateTime(json["decided_at"], path, "decided_at")
          : json["decided_at"],
      decisionNote:
        json["decision_note"] != null
          ? decodeString(json["decision_note"], path, "decision_note")
          : json["decision_note"],
      grantedScopes:
        json["granted_scopes"] != null
          ? decodeList(
              json["granted_scopes"],
              path,
              "granted_scopes",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["granted_scopes"],
      groupId: decodeString(json["group_id"], path, "group_id"),
      id: decodeString(json["id"], path, "id"),
      ownerCanGrant:
        json["owner_can_grant"] != null
          ? decodeBoolean(json["owner_can_grant"], path, "owner_can_grant")
          : json["owner_can_grant"],
      permission: decodeString(json["permission"], path, "permission"),
      reason: decodeString(json["reason"], path, "reason"),
      resumeId:
        json["resume_id"] != null
          ? decodeString(json["resume_id"], path, "resume_id")
          : json["resume_id"],
      scope:
        json["scope"] != null
          ? decodeString(json["scope"], path, "scope")
          : json["scope"],
      sessionId: decodeString(json["session_id"], path, "session_id"),
      state: CodeAccessAskStateDtoSerializer.parse(
        json["state"],
        decodePath(path, "state")
      ),
    };
  },

  serialize(value: CodeAccessAsk): any {
    return {
      ...extraProperties(value, [
        "agentNotTold",
        "createdAt",
        "decidedAt",
        "decisionNote",
        "grantedScopes",
        "groupId",
        "id",
        "ownerCanGrant",
        "permission",
        "reason",
        "resumeId",
        "scope",
        "sessionId",
        "state",
      ]),
      agent_not_told: value.agentNotTold,
      created_at: value.createdAt,
      decided_at: value.decidedAt,
      decision_note: value.decisionNote,
      granted_scopes: value.grantedScopes,
      group_id: value.groupId,
      id: value.id,
      owner_can_grant: value.ownerCanGrant,
      permission: value.permission,
      reason: value.reason,
      resume_id: value.resumeId,
      scope: value.scope,
      session_id: value.sessionId,
      state: CodeAccessAskStateDtoSerializer.serialize(value.state),
    };
  },
};
