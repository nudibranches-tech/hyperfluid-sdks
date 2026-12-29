// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type EgressListAction, EgressListActionSerializer } from "./egressListAction.js";
/** An egress list of an environment was created, edited or deleted. */
export interface EgressListChangedLog {
  action: EgressListAction | (string & {});
  harborId: string;
  /** Items of the list after the change (0 for a deletion). */
  items: number;
  list: string;
}

/** Converts `EgressListChangedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressListChangedLogSerializer = {
  parse(json: any, path = "$"): EgressListChangedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["action", "harbor_id", "items", "list"]),
      action: EgressListActionSerializer.parse(
        json["action"],
        decodePath(path, "action")
      ),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      items: decodeInteger(json["items"], path, "items"),
      list: decodeString(json["list"], path, "list"),
    };
  },

  serialize(value: EgressListChangedLog): any {
    return {
      ...extraProperties(value, ["action", "harborId", "items", "list"]),
      action: EgressListActionSerializer.serialize(value.action),
      harbor_id: value.harborId,
      items: value.items,
      list: value.list,
    };
  },
};
