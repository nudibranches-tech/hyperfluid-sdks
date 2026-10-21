// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type Platform, PlatformSerializer } from "./platform.js";
import { type ScanSummary, ScanSummarySerializer } from "./scanSummary.js";
/** One tag with its manifest digest, best-effort size, and platforms. */
export interface TagResponse {
  /**
   * The manifest content digest (`Docker-Content-Digest`). Empty if the
   * registry did not return one.
   */
  digest: string;
  /**
   * When the image was **built** — the `created` field of its config blob.
   *
   * Deliberately not called a push time: distribution's v2 API exposes no push
   * timestamp at all (the tag list returns bare strings and a manifest read
   * carries no `Last-Modified`), so this builder-stamped instant is the only
   * time available without persisting registry notification events. For a
   * CI-built image it tracks the push closely; a retagged or reproducibly
   * built image can report something much older.
   *
   * `None` when the config blob could not be read (best-effort), when the
   * builder omitted `created`, or when it stamped a zero/epoch sentinel.
   */
  imageCreatedAt?: Date | null | undefined;
  /**
   * The `os`/`architecture` platforms this tag resolves to (Docker-Hub
   * style). For a multi-arch tag this lists every platform in the index; for
   * a single-arch tag it is the one platform read off the config blob, or
   * empty if that best-effort lookup failed. Never fails the tag listing.
   */
  platforms?: Platform[] | undefined;
  scan?: ScanSummary | null | undefined;
  /**
   * Best-effort stored size of the tag in bytes (`config.size + Σ layers[].size`).
   * For a multi-arch index/manifest-list this is the **sum across platforms**,
   * deduped by blob digest so a shared layer counts once, with buildx
   * attestation manifests excluded. A child-manifest fetch failure degrades
   * that child to `0` — hence best-effort, and marked approximate in the usage
   * view's `byte_usage_pending`.
   */
  sizeBytes: number;
  tag: string;
}

/** Converts `TagResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const TagResponseSerializer = {
  parse(json: any, path = "$"): TagResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "digest",
        "image_created_at",
        "platforms",
        "scan",
        "size_bytes",
        "tag",
      ]),
      digest: decodeString(json["digest"], path, "digest"),
      imageCreatedAt:
        json["image_created_at"] != null
          ? decodeDateTime(json["image_created_at"], path, "image_created_at")
          : json["image_created_at"],
      platforms:
        json["platforms"] != null
          ? decodeList(
              json["platforms"],
              path,
              "platforms",
              (item: any, p: string, i: number) =>
                PlatformSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      scan:
        json["scan"] != null
          ? ScanSummarySerializer.parse(json["scan"], decodePath(path, "scan"))
          : json["scan"],
      sizeBytes: decodeInteger(json["size_bytes"], path, "size_bytes"),
      tag: decodeString(json["tag"], path, "tag"),
    };
  },

  serialize(value: TagResponse): any {
    return {
      ...extraProperties(value, [
        "digest",
        "imageCreatedAt",
        "platforms",
        "scan",
        "sizeBytes",
        "tag",
      ]),
      digest: value.digest,
      image_created_at: value.imageCreatedAt,
      platforms:
        value.platforms != null
          ? value.platforms.map((item: any) => PlatformSerializer.serialize(item))
          : undefined,
      scan: value.scan != null ? ScanSummarySerializer.serialize(value.scan) : value.scan,
      size_bytes: value.sizeBytes,
      tag: value.tag,
    };
  },
};
