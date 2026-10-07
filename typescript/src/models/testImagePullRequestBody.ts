// this file is @generated
import { extraProperties } from "../json.js";

export interface TestImagePullRequestBody {
  /** Optional secret-manager entry name with OCI credentials. Omit for public images. */
  imagePullSecret?: string | null | undefined;
  /** Image repository, e.g. `ghcr.io/my-org/my-app`. */
  imageRepository: string;
  /** Image tag, e.g. `1.2.3` or `latest`. */
  imageTag: string;
}

/** Converts `TestImagePullRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const TestImagePullRequestBodySerializer = {
  parse(json: any): TestImagePullRequestBody {
    return {
      ...extraProperties(json, ["image_pull_secret", "image_repository", "image_tag"]),
      imagePullSecret: json["image_pull_secret"],
      imageRepository: json["image_repository"],
      imageTag: json["image_tag"],
    };
  },

  serialize(value: TestImagePullRequestBody): any {
    return {
      ...extraProperties(value, ["imagePullSecret", "imageRepository", "imageTag"]),
      image_pull_secret: value.imagePullSecret,
      image_repository: value.imageRepository,
      image_tag: value.imageTag,
    };
  },
};
