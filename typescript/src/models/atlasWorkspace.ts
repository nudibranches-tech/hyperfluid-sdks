// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AtlasEntry, AtlasEntrySerializer } from "./atlasEntry.js";

export interface AtlasWorkspace {
  /** Database user id, distinct from the authentication provider's subject. */
  callerId: string;
  canPublish: boolean;
  entries: AtlasEntry[];
}

/** Converts `AtlasWorkspace` values from (`parse`) and to (`serialize`) their JSON form. */
export const AtlasWorkspaceSerializer = {
  parse(json: any, path = "$"): AtlasWorkspace {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["caller_id", "can_publish", "entries"]),
      callerId: decodeString(json["caller_id"], path, "caller_id"),
      canPublish: decodeBoolean(json["can_publish"], path, "can_publish"),
      entries: decodeList(
        json["entries"],
        path,
        "entries",
        (item: any, p: string, i: number) =>
          AtlasEntrySerializer.parse(item, decodePath(p, i))
      ),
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
