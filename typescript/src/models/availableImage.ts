// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ResolvedImage, ResolvedImageSerializer } from "./resolvedImage.js";
/**
 * A changed entry a check found and did not roll out, because the source
 * syncs manually or the organization turned automatic sync off.
 */
export interface AvailableImage {
  commitAuthor?: string | null | undefined;
  commitMessage?: string | null | undefined;
  /** sha256 of the entry, as in `entryHash`. */
  entryHash: string;
  /** First check that found this entry (RFC 3339). */
  foundAt: string;
  image: ResolvedImage;
  /** Branch name, or the tag the pattern selected. */
  resolvedRef: string;
  /** Commit the entry was read at. */
  revision: string;
}

/** Converts `AvailableImage` values from (`parse`) and to (`serialize`) their JSON form. */
export const AvailableImageSerializer = {
  parse(json: any, path = "$"): AvailableImage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "commitAuthor",
        "commitMessage",
        "entryHash",
        "foundAt",
        "image",
        "resolvedRef",
        "revision",
      ]),
      commitAuthor:
        json["commitAuthor"] != null
          ? decodeString(json["commitAuthor"], path, "commitAuthor")
          : json["commitAuthor"],
      commitMessage:
        json["commitMessage"] != null
          ? decodeString(json["commitMessage"], path, "commitMessage")
          : json["commitMessage"],
      entryHash: decodeString(json["entryHash"], path, "entryHash"),
      foundAt: decodeString(json["foundAt"], path, "foundAt"),
      image: ResolvedImageSerializer.parse(json["image"], decodePath(path, "image")),
      resolvedRef: decodeString(json["resolvedRef"], path, "resolvedRef"),
      revision: decodeString(json["revision"], path, "revision"),
    };
  },

  serialize(value: AvailableImage): any {
    return {
      ...extraProperties(value, [
        "commitAuthor",
        "commitMessage",
        "entryHash",
        "foundAt",
        "image",
        "resolvedRef",
        "revision",
      ]),
      commitAuthor: value.commitAuthor,
      commitMessage: value.commitMessage,
      entryHash: value.entryHash,
      foundAt: value.foundAt,
      image: ResolvedImageSerializer.serialize(value.image),
      resolvedRef: value.resolvedRef,
      revision: value.revision,
    };
  },
};
