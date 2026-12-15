// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type CreateNodeRequest,
  CreateNodeRequestSerializer,
} from "./createNodeRequest.js";
/** Create a node, step by step. */
export interface CreateStreamRequest {
  /**
   * Then start the Builder on version 1 (a product made from a drafted Spec), as
   * `POST .../changes/{change_id}/build` would.
   */
  build?: boolean | undefined;
  /**
   * The caller's saved New product the app is made from: once the app exists, the draft is
   * marked as used for it (kept, its pages sending on to the app's).
   */
  draftId?: string | null | undefined;
  node: CreateNodeRequest;
}

/** Converts `CreateStreamRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateStreamRequestSerializer = {
  parse(json: any, path = "$"): CreateStreamRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["build", "draft_id", "node"]),
      build:
        json["build"] != null ? decodeBoolean(json["build"], path, "build") : undefined,
      draftId:
        json["draft_id"] != null
          ? decodeString(json["draft_id"], path, "draft_id")
          : json["draft_id"],
      node: CreateNodeRequestSerializer.parse(json["node"], decodePath(path, "node")),
    };
  },

  serialize(value: CreateStreamRequest): any {
    return {
      ...extraProperties(value, ["build", "draftId", "node"]),
      build: value.build,
      draft_id: value.draftId,
      node: CreateNodeRequestSerializer.serialize(value.node),
    };
  },
};
