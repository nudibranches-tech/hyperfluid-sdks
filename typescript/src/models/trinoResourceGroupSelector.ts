// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * One selector, matching a query against a group.
 *
 * Every criterion is optional and they combine with AND. A selector with no
 * criterion at all matches everything, which is what makes the catch-all
 * work — and why a user-authored one would swallow every selector after it.
 */
export interface TrinoResourceGroupSelector {
  /** Tags the query must carry, all of them. */
  clientTags?: string[] | undefined;
  /** Dotted path of the group queries matching this selector are assigned to. */
  group: string;
  /** `SELECT`, `INSERT`, `DELETE`, `DESCRIBE`, `EXPLAIN`, `DATA_DEFINITION`. */
  queryType?: string | null | undefined;
  /** Java regex over the client-declared source string. */
  source?: string | null | undefined;
  /**
   * Java regex over the submitting principal. The only *authenticated*
   * criterion here, and therefore the only one that is a fact rather than a
   * claim: `source` and `client_tags` are set by the caller.
   */
  user?: string | null | undefined;
}

/** Converts `TrinoResourceGroupSelector` values from (`parse`) and to (`serialize`) their JSON form. */
export const TrinoResourceGroupSelectorSerializer = {
  parse(json: any, path = "$"): TrinoResourceGroupSelector {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["clientTags", "group", "queryType", "source", "user"]),
      clientTags:
        json["clientTags"] != null
          ? decodeList(
              json["clientTags"],
              path,
              "clientTags",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      group: decodeString(json["group"], path, "group"),
      queryType:
        json["queryType"] != null
          ? decodeString(json["queryType"], path, "queryType")
          : json["queryType"],
      source:
        json["source"] != null
          ? decodeString(json["source"], path, "source")
          : json["source"],
      user:
        json["user"] != null ? decodeString(json["user"], path, "user") : json["user"],
    };
  },

  serialize(value: TrinoResourceGroupSelector): any {
    return {
      ...extraProperties(value, ["clientTags", "group", "queryType", "source", "user"]),
      clientTags: value.clientTags,
      group: value.group,
      queryType: value.queryType,
      source: value.source,
      user: value.user,
    };
  },
};
