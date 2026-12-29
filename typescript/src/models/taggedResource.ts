// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type TaggedKind, TaggedKindSerializer } from "./taggedKind.js";
/** A resource carrying one of the asked tags. */
export interface TaggedResource {
  /** `null` for a kind that belongs to no environment (secrets). */
  harborId?: string | null | undefined;
  /** The environment's slug, to build the resource's link without a second request. */
  harborSlug?: string | null | undefined;
  id: string;
  kind: TaggedKind | (string & {});
  name: string;
  /**
   * The parent resource: the managed PostgreSQL of a user, the VM of a VM
   * user, the data dock of a saved query.
   */
  parentId?: string | null | undefined;
  /**
   * A saved query with a schedule, which opens on its scheduled-query
   * page; `false` for every other resource.
   */
  scheduled: boolean;
  slug?: string | null | undefined;
  /** Every tag of the resource, in its stored order. */
  tags: string[];
}

/** Converts `TaggedResource` values from (`parse`) and to (`serialize`) their JSON form. */
export const TaggedResourceSerializer = {
  parse(json: any, path = "$"): TaggedResource {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "harbor_id",
        "harbor_slug",
        "id",
        "kind",
        "name",
        "parent_id",
        "scheduled",
        "slug",
        "tags",
      ]),
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
      harborSlug:
        json["harbor_slug"] != null
          ? decodeString(json["harbor_slug"], path, "harbor_slug")
          : json["harbor_slug"],
      id: decodeString(json["id"], path, "id"),
      kind: TaggedKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
      parentId:
        json["parent_id"] != null
          ? decodeString(json["parent_id"], path, "parent_id")
          : json["parent_id"],
      scheduled: decodeBoolean(json["scheduled"], path, "scheduled"),
      slug:
        json["slug"] != null ? decodeString(json["slug"], path, "slug") : json["slug"],
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
    };
  },

  serialize(value: TaggedResource): any {
    return {
      ...extraProperties(value, [
        "harborId",
        "harborSlug",
        "id",
        "kind",
        "name",
        "parentId",
        "scheduled",
        "slug",
        "tags",
      ]),
      harbor_id: value.harborId,
      harbor_slug: value.harborSlug,
      id: value.id,
      kind: TaggedKindSerializer.serialize(value.kind),
      name: value.name,
      parent_id: value.parentId,
      scheduled: value.scheduled,
      slug: value.slug,
      tags: value.tags,
    };
  },
};
