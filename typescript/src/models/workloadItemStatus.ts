// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ItemStatus, ItemStatusSerializer } from "./itemStatus.js";

export interface WorkloadItemStatus {
  destination: string;
  heldByEnvironment: boolean;
  key: string;
  /** List name, or "(environment)" for what the environment applies. */
  list: string;
  status: ItemStatus | (string & {});
}

/** Converts `WorkloadItemStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkloadItemStatusSerializer = {
  parse(json: any, path = "$"): WorkloadItemStatus {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "destination",
        "heldByEnvironment",
        "key",
        "list",
        "status",
      ]),
      destination: decodeString(json["destination"], path, "destination"),
      heldByEnvironment: decodeBoolean(
        json["heldByEnvironment"],
        path,
        "heldByEnvironment"
      ),
      key: decodeString(json["key"], path, "key"),
      list: decodeString(json["list"], path, "list"),
      status: ItemStatusSerializer.parse(json["status"], decodePath(path, "status")),
    };
  },

  serialize(value: WorkloadItemStatus): any {
    return {
      ...extraProperties(value, [
        "destination",
        "heldByEnvironment",
        "key",
        "list",
        "status",
      ]),
      destination: value.destination,
      heldByEnvironment: value.heldByEnvironment,
      key: value.key,
      list: value.list,
      status: ItemStatusSerializer.serialize(value.status),
    };
  },
};
