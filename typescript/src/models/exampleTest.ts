// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type BuildTestState, BuildTestStateSerializer } from "./buildTestState.js";
/** The test of a Build that proves an Example. */
export interface ExampleTest {
  buildId: string;
  commitSha: string;
  name: string;
  ranAt?: Date | null | undefined;
  state: BuildTestState | (string & {});
}

/** Converts `ExampleTest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExampleTestSerializer = {
  parse(json: any, path = "$"): ExampleTest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["build_id", "commit_sha", "name", "ran_at", "state"]),
      buildId: decodeString(json["build_id"], path, "build_id"),
      commitSha: decodeString(json["commit_sha"], path, "commit_sha"),
      name: decodeString(json["name"], path, "name"),
      ranAt:
        json["ran_at"] != null
          ? decodeDateTime(json["ran_at"], path, "ran_at")
          : json["ran_at"],
      state: BuildTestStateSerializer.parse(json["state"], decodePath(path, "state")),
    };
  },

  serialize(value: ExampleTest): any {
    return {
      ...extraProperties(value, ["buildId", "commitSha", "name", "ranAt", "state"]),
      build_id: value.buildId,
      commit_sha: value.commitSha,
      name: value.name,
      ran_at: value.ranAt,
      state: BuildTestStateSerializer.serialize(value.state),
    };
  },
};
