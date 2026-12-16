// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type InventoryKind, InventoryKindSerializer } from "./inventoryKind.js";
import { type InventoryStatus, InventoryStatusSerializer } from "./inventoryStatus.js";

export interface ResourceItem {
  createdAt?: Date | null | undefined;
  harborId?: string | null | undefined;
  id: string;
  kind: InventoryKind | (string & {});
  name: string;
  ownerIsMe: boolean;
  phase?: string | null | undefined;
  slug?: string | null | undefined;
  status: InventoryStatus | (string & {});
  updatedAt?: Date | null | undefined;
}

/** Converts `ResourceItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceItemSerializer = {
  parse(json: any, path = "$"): ResourceItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "harbor_id",
        "id",
        "kind",
        "name",
        "owner_is_me",
        "phase",
        "slug",
        "status",
        "updated_at",
      ]),
      createdAt:
        json["created_at"] != null
          ? decodeDateTime(json["created_at"], path, "created_at")
          : json["created_at"],
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
      id: decodeString(json["id"], path, "id"),
      kind: InventoryKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
      ownerIsMe: decodeBoolean(json["owner_is_me"], path, "owner_is_me"),
      phase:
        json["phase"] != null
          ? decodeString(json["phase"], path, "phase")
          : json["phase"],
      slug:
        json["slug"] != null ? decodeString(json["slug"], path, "slug") : json["slug"],
      status: InventoryStatusSerializer.parse(json["status"], decodePath(path, "status")),
      updatedAt:
        json["updated_at"] != null
          ? decodeDateTime(json["updated_at"], path, "updated_at")
          : json["updated_at"],
    };
  },

  serialize(value: ResourceItem): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "harborId",
        "id",
        "kind",
        "name",
        "ownerIsMe",
        "phase",
        "slug",
        "status",
        "updatedAt",
      ]),
      created_at: value.createdAt,
      harbor_id: value.harborId,
      id: value.id,
      kind: InventoryKindSerializer.serialize(value.kind),
      name: value.name,
      owner_is_me: value.ownerIsMe,
      phase: value.phase,
      slug: value.slug,
      status: InventoryStatusSerializer.serialize(value.status),
      updated_at: value.updatedAt,
    };
  },
};
