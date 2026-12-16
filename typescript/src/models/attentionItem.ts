// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type InventoryKind, InventoryKindSerializer } from "./inventoryKind.js";
import { type InventoryStatus, InventoryStatusSerializer } from "./inventoryStatus.js";
/** A resource that is failing, or has been in progress for too long. */
export interface AttentionItem {
  harborId?: string | null | undefined;
  id: string;
  kind: InventoryKind | (string & {});
  name: string;
  phase?: string | null | undefined;
  /** When the current phase began; absent where the source does not record it and the resource is past creation. */
  since?: Date | null | undefined;
  slug?: string | null | undefined;
  status: InventoryStatus | (string & {});
}

/** Converts `AttentionItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const AttentionItemSerializer = {
  parse(json: any, path = "$"): AttentionItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "harbor_id",
        "id",
        "kind",
        "name",
        "phase",
        "since",
        "slug",
        "status",
      ]),
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
      id: decodeString(json["id"], path, "id"),
      kind: InventoryKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
      phase:
        json["phase"] != null
          ? decodeString(json["phase"], path, "phase")
          : json["phase"],
      since:
        json["since"] != null
          ? decodeDateTime(json["since"], path, "since")
          : json["since"],
      slug:
        json["slug"] != null ? decodeString(json["slug"], path, "slug") : json["slug"],
      status: InventoryStatusSerializer.parse(json["status"], decodePath(path, "status")),
    };
  },

  serialize(value: AttentionItem): any {
    return {
      ...extraProperties(value, [
        "harborId",
        "id",
        "kind",
        "name",
        "phase",
        "since",
        "slug",
        "status",
      ]),
      harbor_id: value.harborId,
      id: value.id,
      kind: InventoryKindSerializer.serialize(value.kind),
      name: value.name,
      phase: value.phase,
      since: value.since,
      slug: value.slug,
      status: InventoryStatusSerializer.serialize(value.status),
    };
  },
};
