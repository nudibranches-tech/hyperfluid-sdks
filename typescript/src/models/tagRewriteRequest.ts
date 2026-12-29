// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type TagRewriteAction, TagRewriteActionSerializer } from "./tagRewriteAction.js";
/** A rename, merge or delete of tags on every resource the caller may edit. */
export interface TagRewriteRequest {
  action: TagRewriteAction;
  /** Count what would change without writing anything. */
  dryRun?: boolean | undefined;
  /**
   * The tags to replace: one for a rename or a delete, 2 to 20 for a merge.
   * Any stored tag, whatever the tag rule says of it.
   */
  from: string[];
  /**
   * The tag put in their place: required for a rename (different from
   * `from`) and a merge (it may be one of `from`), absent for a delete. It
   * must pass the tag rule, reserved forms included.
   */
  to?: string | null | undefined;
}

/** Converts `TagRewriteRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const TagRewriteRequestSerializer = {
  parse(json: any, path = "$"): TagRewriteRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["action", "dry_run", "from", "to"]),
      action: TagRewriteActionSerializer.parse(
        json["action"],
        decodePath(path, "action")
      ),
      dryRun:
        json["dry_run"] != null
          ? decodeBoolean(json["dry_run"], path, "dry_run")
          : undefined,
      from: decodeList(json["from"], path, "from", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      to: json["to"] != null ? decodeString(json["to"], path, "to") : json["to"],
    };
  },

  serialize(value: TagRewriteRequest): any {
    return {
      ...extraProperties(value, ["action", "dryRun", "from", "to"]),
      action: TagRewriteActionSerializer.serialize(value.action),
      dry_run: value.dryRun,
      from: value.from,
      to: value.to,
    };
  },
};
