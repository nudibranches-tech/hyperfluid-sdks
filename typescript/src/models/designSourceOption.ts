// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import { type DeploymentPlace, DeploymentPlaceSerializer } from "./deploymentPlace.js";
import { type ReleaseRef, ReleaseRefSerializer } from "./releaseRef.js";
/** One entry of the version bar: a release with where it runs, or the head of `main`. */
export interface DesignSourceOption {
  places: (DeploymentPlace | (string & {}))[];
  release?: ReleaseRef | null | undefined;
  version: number;
}

/** Converts `DesignSourceOption` values from (`parse`) and to (`serialize`) their JSON form. */
export const DesignSourceOptionSerializer = {
  parse(json: any, path = "$"): DesignSourceOption {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["places", "release", "version"]),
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

  serialize(value: DesignSourceOption): any {
    return {
      ...extraProperties(value, ["places", "release", "version"]),
      places: value.places.map((item: any) => DeploymentPlaceSerializer.serialize(item)),
      release:
        value.release != null
          ? ReleaseRefSerializer.serialize(value.release)
          : value.release,
      version: value.version,
    };
  },
};
