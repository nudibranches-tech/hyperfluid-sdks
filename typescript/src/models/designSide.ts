// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type CaptureSummary, CaptureSummarySerializer } from "./captureSummary.js";
import { type DesignBuild, DesignBuildSerializer } from "./designBuild.js";
/** One side of Change › Design: the commit and its Build's capture. */
export interface DesignSide {
  build?: DesignBuild | null | undefined;
  capture?: CaptureSummary | null | undefined;
  commitSha: string;
}

/** Converts `DesignSide` values from (`parse`) and to (`serialize`) their JSON form. */
export const DesignSideSerializer = {
  parse(json: any, path = "$"): DesignSide {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["build", "capture", "commit_sha"]),
      build:
        json["build"] != null
          ? DesignBuildSerializer.parse(json["build"], decodePath(path, "build"))
          : json["build"],
      capture:
        json["capture"] != null
          ? CaptureSummarySerializer.parse(json["capture"], decodePath(path, "capture"))
          : json["capture"],
      commitSha: decodeString(json["commit_sha"], path, "commit_sha"),
    };
  },

  serialize(value: DesignSide): any {
    return {
      ...extraProperties(value, ["build", "capture", "commitSha"]),
      build:
        value.build != null ? DesignBuildSerializer.serialize(value.build) : value.build,
      capture:
        value.capture != null
          ? CaptureSummarySerializer.serialize(value.capture)
          : value.capture,
      commit_sha: value.commitSha,
    };
  },
};
