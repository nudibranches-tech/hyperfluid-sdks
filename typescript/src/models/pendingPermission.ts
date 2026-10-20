// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * One opencode permission request that is CURRENTLY pending (awaiting a user
 * decision), normalized into the same `{ id, sessionId, action, resources }`
 * shape the frontend already derives from the live `permission.asked` event
 * stream. The list endpoint returns ALL pending requests across ALL sessions
 * of the workstation (parent + `task` sub-agents) so the browser can reconcile
 * prompts it never saw on the socket (reconnect, connection gap) and so a
 * prompt is never lost.
 */
export interface PendingPermission {
  /** The permission being requested (e.g. `bash`, `external_directory`). */
  action: string;
  /**
   * Opencode permission request id (`per_...`); reply via the existing
   * `.../permissions/{rid}/reply` route.
   */
  id: string;
  /**
   * Human-readable subjects of the request: the request's `patterns` when
   * present, else the single command / filepath from `metadata`, else empty.
   */
  resources: string[];
  /**
   * Opencode session id (`ses_...`) the request belongs to — parent or a
   * `task` sub-agent's child session.
   */
  sessionId: string;
}

/** Converts `PendingPermission` values from (`parse`) and to (`serialize`) their JSON form. */
export const PendingPermissionSerializer = {
  parse(json: any, path = "$"): PendingPermission {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["action", "id", "resources", "session_id"]),
      action: decodeString(json["action"], path, "action"),
      id: decodeString(json["id"], path, "id"),
      resources: decodeList(
        json["resources"],
        path,
        "resources",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      sessionId: decodeString(json["session_id"], path, "session_id"),
    };
  },

  serialize(value: PendingPermission): any {
    return {
      ...extraProperties(value, ["action", "id", "resources", "sessionId"]),
      action: value.action,
      id: value.id,
      resources: value.resources,
      session_id: value.sessionId,
    };
  },
};
