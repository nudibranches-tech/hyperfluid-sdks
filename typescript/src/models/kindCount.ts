// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type InventoryKind, InventoryKindSerializer } from "./inventoryKind.js";
/** How many resources of one kind, in one environment, are in each state. */
export interface KindCount {
  failing: number;
  /** `null` for a kind that belongs to no environment. */
  harborId?: string | null | undefined;
  inProgress: number;
  kind: InventoryKind | (string & {});
  running: number;
  stopped: number;
  unknown: number;
}

/** Converts `KindCount` values from (`parse`) and to (`serialize`) their JSON form. */
export const KindCountSerializer = {
  parse(json: any, path = "$"): KindCount {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "failing",
        "harbor_id",
        "in_progress",
        "kind",
        "running",
        "stopped",
        "unknown",
      ]),
      failing: decodeInteger(json["failing"], path, "failing"),
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
      inProgress: decodeInteger(json["in_progress"], path, "in_progress"),
      kind: InventoryKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      running: decodeInteger(json["running"], path, "running"),
      stopped: decodeInteger(json["stopped"], path, "stopped"),
      unknown: decodeInteger(json["unknown"], path, "unknown"),
    };
  },

  serialize(value: KindCount): any {
    return {
      ...extraProperties(value, [
        "failing",
        "harborId",
        "inProgress",
        "kind",
        "running",
        "stopped",
        "unknown",
      ]),
      failing: value.failing,
      harbor_id: value.harborId,
      in_progress: value.inProgress,
      kind: InventoryKindSerializer.serialize(value.kind),
      running: value.running,
      stopped: value.stopped,
      unknown: value.unknown,
    };
  },
};
