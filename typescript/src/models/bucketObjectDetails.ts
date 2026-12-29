// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeList,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type BucketTagInput, BucketTagInputSerializer } from "./bucketTagInput.js";

export interface BucketObjectDetails {
  cacheControl?: string | null | undefined;
  contentDisposition?: string | null | undefined;
  contentEncoding?: string | null | undefined;
  contentLanguage?: string | null | undefined;
  contentType?: string | null | undefined;
  etag?: string | null | undefined;
  /** The object's `x-amz-meta-*` headers, without this prefix. */
  metadata: { [key: string]: string };
  /** Absent when the storage names none: its default class. */
  storageClass?: string | null | undefined;
  /**
   * Absent when the storage did not return them, for instance because it has
   * no object tags.
   */
  tags?: BucketTagInput[] | null | undefined;
  /** Absent on a bucket that was never versioned. */
  versionId?: string | null | undefined;
}

/** Converts `BucketObjectDetails` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketObjectDetailsSerializer = {
  parse(json: any, path = "$"): BucketObjectDetails {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "cache_control",
        "content_disposition",
        "content_encoding",
        "content_language",
        "content_type",
        "etag",
        "metadata",
        "storage_class",
        "tags",
        "version_id",
      ]),
      cacheControl:
        json["cache_control"] != null
          ? decodeString(json["cache_control"], path, "cache_control")
          : json["cache_control"],
      contentDisposition:
        json["content_disposition"] != null
          ? decodeString(json["content_disposition"], path, "content_disposition")
          : json["content_disposition"],
      contentEncoding:
        json["content_encoding"] != null
          ? decodeString(json["content_encoding"], path, "content_encoding")
          : json["content_encoding"],
      contentLanguage:
        json["content_language"] != null
          ? decodeString(json["content_language"], path, "content_language")
          : json["content_language"],
      contentType:
        json["content_type"] != null
          ? decodeString(json["content_type"], path, "content_type")
          : json["content_type"],
      etag:
        json["etag"] != null ? decodeString(json["etag"], path, "etag") : json["etag"],
      metadata: decodeMap(
        json["metadata"],
        path,
        "metadata",
        (entry: any, p: string, key: string) => decodeString(entry, p, key)
      ),
      storageClass:
        json["storage_class"] != null
          ? decodeString(json["storage_class"], path, "storage_class")
          : json["storage_class"],
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              BucketTagInputSerializer.parse(item, decodePath(p, i))
            )
          : json["tags"],
      versionId:
        json["version_id"] != null
          ? decodeString(json["version_id"], path, "version_id")
          : json["version_id"],
    };
  },

  serialize(value: BucketObjectDetails): any {
    return {
      ...extraProperties(value, [
        "cacheControl",
        "contentDisposition",
        "contentEncoding",
        "contentLanguage",
        "contentType",
        "etag",
        "metadata",
        "storageClass",
        "tags",
        "versionId",
      ]),
      cache_control: value.cacheControl,
      content_disposition: value.contentDisposition,
      content_encoding: value.contentEncoding,
      content_language: value.contentLanguage,
      content_type: value.contentType,
      etag: value.etag,
      metadata: value.metadata,
      storage_class: value.storageClass,
      tags:
        value.tags != null
          ? value.tags.map((item: any) => BucketTagInputSerializer.serialize(item))
          : value.tags,
      version_id: value.versionId,
    };
  },
};
