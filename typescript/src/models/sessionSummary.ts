// this file is @generated
import { extraProperties } from "../json.js";
import { type SessionWorkspace, SessionWorkspaceSerializer } from "./sessionWorkspace.js";
/**
 * A session row for the chat session rail. `title` is whatever opencode
 * stored at create time — for our sessions that is the agent preset name
 * (e.g. "Code Helper"), so the rail reads as a list of named conversations
 * instead of opaque ids.
 */
export interface SessionSummary {
  /** ISO-8601 created timestamp from opencode's `time.created` (epoch ms). */
  createdAt: string;
  directory?: string | null | undefined;
  /** Opencode session id (`ses_...`). */
  id: string;
  /**
   * Parent session id when this is a `task` sub-agent's child session
   * (opencode's `parentID`). Lets the frontend scope prompts to a session's
   * family and keep child sessions out of the rail.
   */
  parentId?: string | null | undefined;
  /** Human title set at create time; empty if opencode had none. */
  title: string;
  workspace?: SessionWorkspace | null | undefined;
}

/** Converts `SessionSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const SessionSummarySerializer = {
  parse(json: any): SessionSummary {
    return {
      ...extraProperties(json, [
        "created_at",
        "directory",
        "id",
        "parent_id",
        "title",
        "workspace",
      ]),
      createdAt: json["created_at"],
      directory: json["directory"],
      id: json["id"],
      parentId: json["parent_id"],
      title: json["title"],
      workspace:
        json["workspace"] != null
          ? SessionWorkspaceSerializer.parse(json["workspace"])
          : json["workspace"],
    };
  },

  serialize(value: SessionSummary): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "directory",
        "id",
        "parentId",
        "title",
        "workspace",
      ]),
      created_at: value.createdAt,
      directory: value.directory,
      id: value.id,
      parent_id: value.parentId,
      title: value.title,
      workspace:
        value.workspace != null
          ? SessionWorkspaceSerializer.serialize(value.workspace)
          : value.workspace,
    };
  },
};
