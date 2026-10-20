// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface DetachImageSourceRequest {
  /** `sha256:` digest of the image, pulled in preference to the tag. */
  imageDigest?: string | null | undefined;
  /** Organization OCI registry secret to pull `image_repository` with. */
  imagePullSecret?: string | null | undefined;
  /**
   * Image to run instead of the one the source last resolved, sent with
   * `image_tag` and/or `image_digest`. Required when the source has not
   * resolved an image yet.
   */
  imageRepository?: string | null | undefined;
  /** Tag of `image_repository`. */
  imageTag?: string | null | undefined;
}

/** Converts `DetachImageSourceRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const DetachImageSourceRequestSerializer = {
  parse(json: any, path = "$"): DetachImageSourceRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "image_digest",
        "image_pull_secret",
        "image_repository",
        "image_tag",
      ]),
      imageDigest:
        json["image_digest"] != null
          ? decodeString(json["image_digest"], path, "image_digest")
          : json["image_digest"],
      imagePullSecret:
        json["image_pull_secret"] != null
          ? decodeString(json["image_pull_secret"], path, "image_pull_secret")
          : json["image_pull_secret"],
      imageRepository:
        json["image_repository"] != null
          ? decodeString(json["image_repository"], path, "image_repository")
          : json["image_repository"],
      imageTag:
        json["image_tag"] != null
          ? decodeString(json["image_tag"], path, "image_tag")
          : json["image_tag"],
    };
  },

  serialize(value: DetachImageSourceRequest): any {
    return {
      ...extraProperties(value, [
        "imageDigest",
        "imagePullSecret",
        "imageRepository",
        "imageTag",
      ]),
      image_digest: value.imageDigest,
      image_pull_secret: value.imagePullSecret,
      image_repository: value.imageRepository,
      image_tag: value.imageTag,
    };
  },
};
