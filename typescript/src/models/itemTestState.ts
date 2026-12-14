// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type BuildTestState, BuildTestStateSerializer } from "./buildTestState.js";
/** What the tests of a Build say about one Spec item. */
export interface ItemTestState {
  /** `<node>/<kind>/<id>`. */
  key: string;
  state?: (BuildTestState | (string & {})) | null | undefined;
  /** The first test that says so. */
  test?: string | null | undefined;
}

/** Converts `ItemTestState` values from (`parse`) and to (`serialize`) their JSON form. */
export const ItemTestStateSerializer = {
  parse(json: any, path = "$"): ItemTestState {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["key", "state", "test"]),
      key: decodeString(json["key"], path, "key"),
      state:
        json["state"] != null
          ? BuildTestStateSerializer.parse(json["state"], decodePath(path, "state"))
          : json["state"],
      test:
        json["test"] != null ? decodeString(json["test"], path, "test") : json["test"],
    };
  },

  serialize(value: ItemTestState): any {
    return {
      ...extraProperties(value, ["key", "state", "test"]),
      key: value.key,
      state:
        value.state != null
          ? BuildTestStateSerializer.serialize(value.state)
          : value.state,
      test: value.test,
    };
  },
};
