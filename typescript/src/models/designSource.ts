// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type DeploymentPlace, DeploymentPlaceSerializer } from "./deploymentPlace.js";
import { type DesignBuild, DesignBuildSerializer } from "./designBuild.js";
import { type ReleaseRef, ReleaseRefSerializer } from "./releaseRef.js";
/**
 * What the Design tab reads: a Release (and where it runs) or a Spec version, the commit its Spec
 * is read at, and the Build its renders come from. "Build b-6555fc3 · Release 2 · Production".
 */
export interface DesignSource {
  build?: DesignBuild | null | undefined;
  commitSha: string;
  /** Where that release runs now. */
  places: (DeploymentPlace | (string & {}))[];
  release?: ReleaseRef | null | undefined;
  /** The Spec version the Screens are read at. */
  version: number;
}

/** Converts `DesignSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const DesignSourceSerializer = {
  parse(json: any, path = "$"): DesignSource {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["build", "commit_sha", "places", "release", "version"]),
      build:
        json["build"] != null
          ? DesignBuildSerializer.parse(json["build"], decodePath(path, "build"))
          : json["build"],
      commitSha: decodeString(json["commit_sha"], path, "commit_sha"),
      places: decodeList(
        json["places"],
        path,
        "places",
        (item: any, p: string, i: number) =>
          DeploymentPlaceSerializer.parse(item, decodePath(p, i))
      ),
      release:
        json["release"] != null
          ? ReleaseRefSerializer.parse(json["release"], decodePath(path, "release"))
          : json["release"],
      version: decodeInteger(json["version"], path, "version"),
    };
  },

  serialize(value: DesignSource): any {
    return {
      ...extraProperties(value, ["build", "commitSha", "places", "release", "version"]),
      build:
        value.build != null ? DesignBuildSerializer.serialize(value.build) : value.build,
      commit_sha: value.commitSha,
      places: value.places.map((item: any) => DeploymentPlaceSerializer.serialize(item)),
      release:
        value.release != null
          ? ReleaseRefSerializer.serialize(value.release)
          : value.release,
      version: value.version,
    };
  },
};
