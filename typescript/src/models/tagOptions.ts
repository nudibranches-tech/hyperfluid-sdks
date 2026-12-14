// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** The distinct tags of the rows a list can show, for its tag facet. */
export interface TagOptions {
  /** Sorted, each once. */
  tags: string[];
}

/** Converts `TagOptions` values from (`parse`) and to (`serialize`) their JSON form. */
export const TagOptionsSerializer = {
  parse(json: any, path = "$"): TagOptions {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["tags"]),
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
    };
  },

  serialize(value: TagOptions): any {
    return {
      ...extraProperties(value, ["tags"]),
      tags: value.tags,
    };
  },
};
