// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): CreateSessionResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["catalog_id", "id", "workspace"]),
      catalogId: decodeString(json["catalog_id"], path, "catalog_id"),
      id: decodeString(json["id"], path, "id"),
      workspace:
        json["workspace"] != null
          ? SessionWorkspaceSerializer.parse(
              json["workspace"],
              decodePath(path, "workspace")
            )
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
