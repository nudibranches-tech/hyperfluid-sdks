// this file is @generated
import { extraProperties } from "../json.js";
import { type SessionWorkspace, SessionWorkspaceSerializer } from "./sessionWorkspace.js";

export interface CreateSessionResponse {
  catalogId: string;
  /**
   * Opencode session id (forwarded verbatim from the upstream response).
   * Named `id` so the frontend's `AgentSession` shape lines up with both
   * this create response and the normalized session list.
   */
  id: string;
  workspace?: SessionWorkspace | null | undefined;
}

/** Converts `CreateSessionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateSessionResponseSerializer = {
  parse(json: any): CreateSessionResponse {
    return {
      ...extraProperties(json, ["catalog_id", "id", "workspace"]),
      catalogId: json["catalog_id"],
      id: json["id"],
      workspace:
        json["workspace"] != null
          ? SessionWorkspaceSerializer.parse(json["workspace"])
          : json["workspace"],
    };
  },

  serialize(value: CreateSessionResponse): any {
    return {
      ...extraProperties(value, ["catalogId", "id", "workspace"]),
      catalog_id: value.catalogId,
      id: value.id,
      workspace:
        value.workspace != null
          ? SessionWorkspaceSerializer.serialize(value.workspace)
          : value.workspace,
    };
  },
};
