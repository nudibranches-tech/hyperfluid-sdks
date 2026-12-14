// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type Node, NodeSerializer } from "./node.js";
/** The app exists, with its first version drafted when it has one. */
export interface ProgressEventCreatedVariant {
  /** The draft Change of version 1, when the app was made from a drafted Spec. */
  firstDraftId?: string | null | undefined;
  node: Node;
  type: "created";
}

/** Converts `ProgressEventCreatedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProgressEventCreatedVariantSerializer = {
  parse(json: any, path = "$"): ProgressEventCreatedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["first_draft_id", "node", "type"]),
      firstDraftId:
        json["first_draft_id"] != null
          ? decodeString(json["first_draft_id"], path, "first_draft_id")
          : json["first_draft_id"],
      node: NodeSerializer.parse(json["node"], decodePath(path, "node")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "created")
          : "created",
    };
  },

  serialize(value: ProgressEventCreatedVariant): any {
    return {
      ...extraProperties(value, ["firstDraftId", "node", "type"]),
      first_draft_id: value.firstDraftId,
      node: NodeSerializer.serialize(value.node),
      type: value.type ?? "created",
    };
  },
};
