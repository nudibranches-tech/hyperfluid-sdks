// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type BuildTestState, BuildTestStateSerializer } from "./buildTestState.js";
/** The generated test of a screen-state in the Build (`test_s1_default`). */
export interface ScreenTest {
  buildId: string;
  name: string;
  state: BuildTestState | (string & {});
}

/** Converts `ScreenTest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScreenTestSerializer = {
  parse(json: any, path = "$"): ScreenTest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["build_id", "name", "state"]),
      buildId: decodeString(json["build_id"], path, "build_id"),
      name: decodeString(json["name"], path, "name"),
      state: BuildTestStateSerializer.parse(json["state"], decodePath(path, "state")),
    };
  },

  serialize(value: ScreenTest): any {
    return {
      ...extraProperties(value, ["buildId", "name", "state"]),
      build_id: value.buildId,
      name: value.name,
      state: BuildTestStateSerializer.serialize(value.state),
    };
  },
};
