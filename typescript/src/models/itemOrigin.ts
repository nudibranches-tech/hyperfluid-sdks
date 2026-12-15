// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ItemStep, ItemStepSerializer } from "./itemStep.js";
import { type ReleaseRef, ReleaseRefSerializer } from "./releaseRef.js";
/**
 * Where one item of the Spec comes from: every version that changed it up to the version read,
 * oldest first, and the first release that ran it as it reads there in Production.
 */
export interface ItemOrigin {
  history: ItemStep[];
  /** `<node>/<kind>/<id>`, as the items of the Spec are keyed. */
  key: string;
  liveSince?: ReleaseRef | null | undefined;
}

/** Converts `ItemOrigin` values from (`parse`) and to (`serialize`) their JSON form. */
export const ItemOriginSerializer = {
  parse(json: any, path = "$"): ItemOrigin {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["history", "key", "live_since"]),
      history: decodeList(
        json["history"],
        path,
        "history",
        (item: any, p: string, i: number) =>
          ItemStepSerializer.parse(item, decodePath(p, i))
      ),
      key: decodeString(json["key"], path, "key"),
      liveSince:
        json["live_since"] != null
          ? ReleaseRefSerializer.parse(json["live_since"], decodePath(path, "live_since"))
          : json["live_since"],
    };
  },

  serialize(value: ItemOrigin): any {
    return {
      ...extraProperties(value, ["history", "key", "liveSince"]),
      history: value.history.map((item: any) => ItemStepSerializer.serialize(item)),
      key: value.key,
      live_since:
        value.liveSince != null
          ? ReleaseRefSerializer.serialize(value.liveSince)
          : value.liveSince,
    };
  },
};
