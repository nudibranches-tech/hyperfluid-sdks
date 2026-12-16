// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type InventoryKind, InventoryKindSerializer } from "./inventoryKind.js";

export interface RecentItem {
  at: Date;
  harborId?: string | null | undefined;
  id: string;
  kind: InventoryKind | (string & {});
  name: string;
  slug?: string | null | undefined;
}

/** Converts `RecentItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const RecentItemSerializer = {
  parse(json: any, path = "$"): RecentItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["at", "harbor_id", "id", "kind", "name", "slug"]),
      at: decodeDateTime(json["at"], path, "at"),
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
      id: decodeString(json["id"], path, "id"),
      kind: InventoryKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
      slug:
        json["slug"] != null ? decodeString(json["slug"], path, "slug") : json["slug"],
    };
  },

  serialize(value: RecentItem): any {
    return {
      ...extraProperties(value, ["at", "harborId", "id", "kind", "name", "slug"]),
      at: value.at,
      harbor_id: value.harborId,
      id: value.id,
      kind: InventoryKindSerializer.serialize(value.kind),
      name: value.name,
      slug: value.slug,
    };
  },
};
