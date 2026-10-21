// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ImageSourceError, ImageSourceErrorSerializer } from "./imageSourceError.js";
import { type ResolvedImage, ResolvedImageSerializer } from "./resolvedImage.js";
import { type TagReport, TagReportSerializer } from "./tagReport.js";
/** What the source would deploy now, or why it cannot. */
export interface PreviewImageSourceResponse {
  commitAuthor?: string | null | undefined;
  commitMessage?: string | null | undefined;
  /** Container keys found in the file, for the "Container in file" picker. */
  containers: string[];
  error?: ImageSourceError | null | undefined;
  image?: ResolvedImage | null | undefined;
  ok: boolean;
  resolvedRef?: string | null | undefined;
  revision?: string | null | undefined;
  tags?: TagReport | null | undefined;
}

/** Converts `PreviewImageSourceResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const PreviewImageSourceResponseSerializer = {
  parse(json: any, path = "$"): PreviewImageSourceResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "commit_author",
        "commit_message",
        "containers",
        "error",
        "image",
        "ok",
        "resolved_ref",
        "revision",
        "tags",
      ]),
      commitAuthor:
        json["commit_author"] != null
          ? decodeString(json["commit_author"], path, "commit_author")
          : json["commit_author"],
      commitMessage:
        json["commit_message"] != null
          ? decodeString(json["commit_message"], path, "commit_message")
          : json["commit_message"],
      containers: decodeList(
        json["containers"],
        path,
        "containers",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      error:
        json["error"] != null
          ? ImageSourceErrorSerializer.parse(json["error"], decodePath(path, "error"))
          : json["error"],
      image:
        json["image"] != null
          ? ResolvedImageSerializer.parse(json["image"], decodePath(path, "image"))
          : json["image"],
      ok: decodeBoolean(json["ok"], path, "ok"),
      resolvedRef:
        json["resolved_ref"] != null
          ? decodeString(json["resolved_ref"], path, "resolved_ref")
          : json["resolved_ref"],
      revision:
        json["revision"] != null
          ? decodeString(json["revision"], path, "revision")
          : json["revision"],
      tags:
        json["tags"] != null
          ? TagReportSerializer.parse(json["tags"], decodePath(path, "tags"))
          : json["tags"],
    };
  },

  serialize(value: PreviewImageSourceResponse): any {
    return {
      ...extraProperties(value, [
        "commitAuthor",
        "commitMessage",
        "containers",
        "error",
        "image",
        "ok",
        "resolvedRef",
        "revision",
        "tags",
      ]),
      commit_author: value.commitAuthor,
      commit_message: value.commitMessage,
      containers: value.containers,
      error:
        value.error != null
          ? ImageSourceErrorSerializer.serialize(value.error)
          : value.error,
      image:
        value.image != null
          ? ResolvedImageSerializer.serialize(value.image)
          : value.image,
      ok: value.ok,
      resolved_ref: value.resolvedRef,
      revision: value.revision,
      tags: value.tags != null ? TagReportSerializer.serialize(value.tags) : value.tags,
    };
  },
};
