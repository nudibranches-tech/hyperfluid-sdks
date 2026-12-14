// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface Example {
  given: string;
  id: string;
  /** The need this example shows. */
  need: string;
  /** The rules it exercises. */
  rules: string[];
  then: string;
  when: string;
}

/** Converts `Example` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExampleSerializer = {
  parse(json: any, path = "$"): Example {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["given", "id", "need", "rules", "then", "when"]),
      given: decodeString(json["given"], path, "given"),
      id: decodeString(json["id"], path, "id"),
      need: decodeString(json["need"], path, "need"),
      rules: decodeList(json["rules"], path, "rules", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      then: decodeString(json["then"], path, "then"),
      when: decodeString(json["when"], path, "when"),
    };
  },

  serialize(value: Example): any {
    return {
      ...extraProperties(value, ["given", "id", "need", "rules", "then", "when"]),
      given: value.given,
      id: value.id,
      need: value.need,
      rules: value.rules,
      then: value.then,
      when: value.when,
    };
  },
};
