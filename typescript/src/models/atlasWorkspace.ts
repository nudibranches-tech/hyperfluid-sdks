// this file is @generated
import { extraProperties } from "../json.js";
import { type AtlasEntry, AtlasEntrySerializer } from "./atlasEntry.js";

export interface AtlasWorkspace {
  /** Database user id, distinct from the authentication provider's subject. */
  callerId: string;
  canPublish: boolean;
  entries: AtlasEntry[];
}

/** Converts `AtlasWorkspace` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasWorkspaceSerializer = {
  parse(json: any): AtlasWorkspace {
    return {
      ...extraProperties(json, ["caller_id", "can_publish", "entries"]),
      callerId: json["caller_id"],
      canPublish: json["can_publish"],
      entries: json["entries"].map((item: any) => AtlasEntrySerializer.parse(item)),
    };
  },

  serialize(value: AtlasWorkspace): any {
    return {
      ...extraProperties(value, ["callerId", "canPublish", "entries"]),
      caller_id: value.callerId,
      can_publish: value.canPublish,
      entries: value.entries.map((item: any) => AtlasEntrySerializer.serialize(item)),
    };
  },
};
