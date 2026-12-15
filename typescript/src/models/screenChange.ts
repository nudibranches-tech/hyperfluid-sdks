// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type DeltaOp, DeltaOpSerializer } from "./deltaOp.js";
/** A screen the version adds, rewrites or removes. */
export interface ScreenChange {
  /** The item key, for a link to it. */
  key: string;
  op: DeltaOp | (string & {});
  title: string;
}

/** Converts `ScreenChange` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScreenChangeSerializer = {
  parse(json: any, path = "$"): ScreenChange {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["key", "op", "title"]),
      key: decodeString(json["key"], path, "key"),
      op: DeltaOpSerializer.parse(json["op"], decodePath(path, "op")),
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: ScreenChange): any {
    return {
      ...extraProperties(value, ["key", "op", "title"]),
      key: value.key,
      op: DeltaOpSerializer.serialize(value.op),
      title: value.title,
    };
  },
};
