// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ChangeRef, ChangeRefSerializer } from "./changeRef.js";
import { type DeploymentPlace, DeploymentPlaceSerializer } from "./deploymentPlace.js";
import { type ReleaseRef, ReleaseRefSerializer } from "./releaseRef.js";
/** Where the product runs now: a Change's Preview, Staging, Production. */
export interface ArchDeployment {
  by?: string | null | undefined;
  change?: ChangeRef | null | undefined;
  /** Staging and Production: the image digest of every part of the pinned release, by part. */
  digests?: { [key: string]: string } | undefined;
  /** The entry part's image digest. */
  imageDigest?: string | null | undefined;
  place: DeploymentPlace | (string & {});
  /** A Preview still being deployed is not ready. */
  ready: boolean;
  release?: ReleaseRef | null | undefined;
  since?: Date | null | undefined;
  url?: string | null | undefined;
  volumeSize?: string | null | undefined;
}

/** Converts `ArchDeployment` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchDeploymentSerializer = {
  parse(json: any, path = "$"): ArchDeployment {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "by",
        "change",
        "digests",
        "image_digest",
        "place",
        "ready",
        "release",
        "since",
        "url",
        "volume_size",
      ]),
      by: json["by"] != null ? decodeString(json["by"], path, "by") : json["by"],
      change:
        json["change"] != null
          ? ChangeRefSerializer.parse(json["change"], decodePath(path, "change"))
          : json["change"],
      digests:
        json["digests"] != null
          ? decodeMap(
              json["digests"],
              path,
              "digests",
              (entry: any, p: string, key: string) => decodeString(entry, p, key)
            )
          : undefined,
      imageDigest:
        json["image_digest"] != null
          ? decodeString(json["image_digest"], path, "image_digest")
          : json["image_digest"],
      place: DeploymentPlaceSerializer.parse(json["place"], decodePath(path, "place")),
      ready: decodeBoolean(json["ready"], path, "ready"),
      release:
        json["release"] != null
          ? ReleaseRefSerializer.parse(json["release"], decodePath(path, "release"))
          : json["release"],
      since:
        json["since"] != null
          ? decodeDateTime(json["since"], path, "since")
          : json["since"],
      url: json["url"] != null ? decodeString(json["url"], path, "url") : json["url"],
      volumeSize:
        json["volume_size"] != null
          ? decodeString(json["volume_size"], path, "volume_size")
          : json["volume_size"],
    };
  },

  serialize(value: ArchDeployment): any {
    return {
      ...extraProperties(value, [
        "by",
        "change",
        "digests",
        "imageDigest",
        "place",
        "ready",
        "release",
        "since",
        "url",
        "volumeSize",
      ]),
      by: value.by,
      change:
        value.change != null ? ChangeRefSerializer.serialize(value.change) : value.change,
      digests: value.digests,
      image_digest: value.imageDigest,
      place: DeploymentPlaceSerializer.serialize(value.place),
      ready: value.ready,
      release:
        value.release != null
          ? ReleaseRefSerializer.serialize(value.release)
          : value.release,
      since: value.since,
      url: value.url,
      volume_size: value.volumeSize,
    };
  },
};
