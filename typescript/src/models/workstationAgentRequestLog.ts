// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AgentRequestKind, AgentRequestKindSerializer } from "./agentRequestKind.js";
/**
 * Audit payload for a request made of the agent inside a dev workstation.
 *
 * The prompt is stored verbatim. Unlike terminal input there is no echo to
 * correlate and no password prompt to protect against: this text was typed
 * into a chat box and sent to a third-party model, so recording it discloses
 * nothing to the organization that the model provider was not already given.
 */
export interface WorkstationAgentRequestLog {
  /** opencode agent/mode the turn ran under (`build`, `plan`…). */
  agent?: string | null | undefined;
  /**
   * Images attached to the turn. The count is audit signal; the bytes are
   * never recorded, since a screenshot store is not what was asked for and
   * would dwarf everything else in the table.
   */
  attachmentCount: number;
  /** What the user asked, truncated to [`MAX_RECORDED_PROMPT_CHARS`]. */
  content: string;
  contentTruncated: boolean;
  kind: AgentRequestKind | (string & {});
  /** `providerID/modelID` the turn was sent to. */
  model?: string | null | undefined;
  /**
   * Also `resource_id`, so the audit-log API's existing
   * `event->'data'->>'resource_id'` filter reaches these rows.
   */
  resourceId: string;
  /**
   * opencode session the turn belongs to. `None` for a request that is not
   * session-scoped.
   */
  sessionId?: string | null | undefined;
  workstationId: string;
  workstationName: string;
}

/** Converts `WorkstationAgentRequestLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkstationAgentRequestLogSerializer = {
  parse(json: any, path = "$"): WorkstationAgentRequestLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "agent",
        "attachment_count",
        "content",
        "content_truncated",
        "kind",
        "model",
        "resource_id",
        "session_id",
        "workstation_id",
        "workstation_name",
      ]),
      agent:
        json["agent"] != null
          ? decodeString(json["agent"], path, "agent")
          : json["agent"],
      attachmentCount: decodeInteger(json["attachment_count"], path, "attachment_count"),
      content: decodeString(json["content"], path, "content"),
      contentTruncated: decodeBoolean(
        json["content_truncated"],
        path,
        "content_truncated"
      ),
      kind: AgentRequestKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      sessionId:
        json["session_id"] != null
          ? decodeString(json["session_id"], path, "session_id")
          : json["session_id"],
      workstationId: decodeString(json["workstation_id"], path, "workstation_id"),
      workstationName: decodeString(json["workstation_name"], path, "workstation_name"),
    };
  },

  serialize(value: WorkstationAgentRequestLog): any {
    return {
      ...extraProperties(value, [
        "agent",
        "attachmentCount",
        "content",
        "contentTruncated",
        "kind",
        "model",
        "resourceId",
        "sessionId",
        "workstationId",
        "workstationName",
      ]),
      agent: value.agent,
      attachment_count: value.attachmentCount,
      content: value.content,
      content_truncated: value.contentTruncated,
      kind: AgentRequestKindSerializer.serialize(value.kind),
      model: value.model,
      resource_id: value.resourceId,
      session_id: value.sessionId,
      workstation_id: value.workstationId,
      workstation_name: value.workstationName,
    };
  },
};
