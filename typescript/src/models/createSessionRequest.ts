// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type SessionWorkspaceRequest,
  SessionWorkspaceRequestSerializer,
} from "./sessionWorkspaceRequest.js";

export interface CreateSessionRequest {
  /** Id of a `CatalogItem` returned from the catalog endpoint. */
  catalogId: string;
  workspace?: SessionWorkspaceRequest | null | undefined;
}

/** Converts `CreateSessionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateSessionRequestSerializer = {
  parse(json: any, path = "$"): CreateSessionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["catalog_id", "workspace"]),
      catalogId: decodeString(json["catalog_id"], path, "catalog_id"),
      workspace:
        json["workspace"] != null
          ? SessionWorkspaceRequestSerializer.parse(
              json["workspace"],
              decodePath(path, "workspace")
            )
          : json["workspace"],
    };
  },

  serialize(value: CreateSessionRequest): any {
    return {
      ...extraProperties(value, ["catalogId", "workspace"]),
      catalog_id: value.catalogId,
      workspace:
        value.workspace != null
          ? SessionWorkspaceRequestSerializer.serialize(value.workspace)
          : value.workspace,
    };
  },
};
