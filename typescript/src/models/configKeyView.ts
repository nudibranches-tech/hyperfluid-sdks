// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A key of a kind's `config`, with what it means. */
export interface ConfigKeyView {
  key: string;
  what: string;
}

/** Converts `ConfigKeyView` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConfigKeyViewSerializer = {
  parse(json: any, path = "$"): ConfigKeyView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["key", "what"]),
      key: decodeString(json["key"], path, "key"),
      what: decodeString(json["what"], path, "what"),
    };
  },

  serialize(value: ConfigKeyView): any {
    return {
      ...extraProperties(value, ["key", "what"]),
      key: value.key,
      what: value.what,
    };
  },
};
