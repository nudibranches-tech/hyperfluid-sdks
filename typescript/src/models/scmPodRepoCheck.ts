// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ScmPodState, ScmPodStateSerializer } from "./scmPodState.js";

export interface ScmPodRepoCheck {
  dir: string;
  state: ScmPodState | (string & {});
}

/** Converts `ScmPodRepoCheck` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScmPodRepoCheckSerializer = {
  parse(json: any, path = "$"): ScmPodRepoCheck {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["dir", "state"]),
      dir: decodeString(json["dir"], path, "dir"),
      state: ScmPodStateSerializer.parse(json["state"], decodePath(path, "state")),
    };
  },

  serialize(value: ScmPodRepoCheck): any {
    return {
      ...extraProperties(value, ["dir", "state"]),
      dir: value.dir,
      state: ScmPodStateSerializer.serialize(value.state),
    };
  },
};
