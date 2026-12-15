// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface DropDescribeRequest {
  ids: string[];
}

/** Converts `DropDescribeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const DropDescribeRequestSerializer = {
  parse(json: any, path = "$"): DropDescribeRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["ids"]),
      ids: decodeList(json["ids"], path, "ids", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
    };
  },

  serialize(value: DropDescribeRequest): any {
    return {
      ...extraProperties(value, ["ids"]),
      ids: value.ids,
    };
  },
};
