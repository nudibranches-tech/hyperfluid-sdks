// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type BuildView, BuildViewSerializer } from "./buildView.js";
import { type RunView, RunViewSerializer } from "./runView.js";
/**
 * What a press of Build started: a run of the Builder, or, when no AI Task is left to run, the
 * Build of the head.
 */
export interface BuildStarted {
  build?: BuildView | null | undefined;
  run?: RunView | null | undefined;
}

/** Converts `BuildStarted` values from (`parse`) and to (`serialize`) their JSON form. */
export const BuildStartedSerializer = {
  parse(json: any, path = "$"): BuildStarted {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["build", "run"]),
      build:
        json["build"] != null
          ? BuildViewSerializer.parse(json["build"], decodePath(path, "build"))
          : json["build"],
      run:
        json["run"] != null
          ? RunViewSerializer.parse(json["run"], decodePath(path, "run"))
          : json["run"],
    };
  },

  serialize(value: BuildStarted): any {
    return {
      ...extraProperties(value, ["build", "run"]),
      build:
        value.build != null ? BuildViewSerializer.serialize(value.build) : value.build,
      run: value.run != null ? RunViewSerializer.serialize(value.run) : value.run,
    };
  },
};
