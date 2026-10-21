// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for an image a Git source rolled out. Written by the console
 * when it resolves the change, so the actor is the platform (`oauth_id` nil);
 * the person behind it is the commit author, as the provider reports it.
 */
export interface ContainerAppImageSyncedLog {
  commitAuthor?: string | null | undefined;
  containerAppId: string;
  /** Branch, or the tag the pattern selected. */
  gitRef?: string | null | undefined;
  image: string;
  /** Image reference that ran before, `None` for the first sync. */
  previousImage?: string | null | undefined;
  /** `<provider>:<repository>`. */
  repository: string;
  /**
   * `<harbor_slug>/<app_slug>`, named `resource_id` so the audit-log API's
   * `event->'data'->>'resource_id'` filter reaches this event.
   */
  resourceId: string;
  revision: string;
}

/** Converts `ContainerAppImageSyncedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerAppImageSyncedLogSerializer = {
  parse(json: any, path = "$"): ContainerAppImageSyncedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "commit_author",
        "container_app_id",
        "git_ref",
        "image",
        "previous_image",
        "repository",
        "resource_id",
        "revision",
      ]),
      commitAuthor:
        json["commit_author"] != null
          ? decodeString(json["commit_author"], path, "commit_author")
          : json["commit_author"],
      containerAppId: decodeString(json["container_app_id"], path, "container_app_id"),
      gitRef:
        json["git_ref"] != null
          ? decodeString(json["git_ref"], path, "git_ref")
          : json["git_ref"],
      image: decodeString(json["image"], path, "image"),
      previousImage:
        json["previous_image"] != null
          ? decodeString(json["previous_image"], path, "previous_image")
          : json["previous_image"],
      repository: decodeString(json["repository"], path, "repository"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      revision: decodeString(json["revision"], path, "revision"),
    };
  },

  serialize(value: ContainerAppImageSyncedLog): any {
    return {
      ...extraProperties(value, [
        "commitAuthor",
        "containerAppId",
        "gitRef",
        "image",
        "previousImage",
        "repository",
        "resourceId",
        "revision",
      ]),
      commit_author: value.commitAuthor,
      container_app_id: value.containerAppId,
      git_ref: value.gitRef,
      image: value.image,
      previous_image: value.previousImage,
      repository: value.repository,
      resource_id: value.resourceId,
      revision: value.revision,
    };
  },
};
