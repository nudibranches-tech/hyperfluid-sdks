// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type Edge, EdgeSerializer } from "./edge.js";

export interface EdgeSpec {
  provides?: Edge[] | undefined;
  storesIn?: Edge[] | undefined;
  uses?: Edge[] | undefined;
}

/** Converts `EdgeSpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const EdgeSpecSerializer = {
  parse(json: any, path = "$"): EdgeSpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["provides", "stores_in", "uses"]),
      provides:
        json["provides"] != null
          ? decodeList(
              json["provides"],
              path,
              "provides",
              (item: any, p: string, i: number) =>
                EdgeSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      storesIn:
        json["stores_in"] != null
          ? decodeList(
              json["stores_in"],
              path,
              "stores_in",
              (item: any, p: string, i: number) =>
                EdgeSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      uses:
        json["uses"] != null
          ? decodeList(json["uses"], path, "uses", (item: any, p: string, i: number) =>
              EdgeSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
    };
  },

  serialize(value: EdgeSpec): any {
    return {
      ...extraProperties(value, ["provides", "storesIn", "uses"]),
      provides:
        value.provides != null
          ? value.provides.map((item: any) => EdgeSerializer.serialize(item))
          : undefined,
      stores_in:
        value.storesIn != null
          ? value.storesIn.map((item: any) => EdgeSerializer.serialize(item))
          : undefined,
      uses:
        value.uses != null
          ? value.uses.map((item: any) => EdgeSerializer.serialize(item))
          : undefined,
    };
  },
};
