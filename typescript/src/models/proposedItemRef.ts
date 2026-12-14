// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A Spec edit the Builder proposed, as the activity recorded it. */
export interface ProposedItemRef {
  /** The feature it is written in. */
  capability: string;
  /** The item's id; absent for an add (it gets one when it is kept). */
  id?: string | null | undefined;
  /** `need`, `rule`, `example`, `access`… */
  kind: string;
  /** `add`, `modify` or `remove`. */
  op: string;
}

/** Converts `ProposedItemRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProposedItemRefSerializer = {
  parse(json: any, path = "$"): ProposedItemRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["capability", "id", "kind", "op"]),
      capability: decodeString(json["capability"], path, "capability"),
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      kind: decodeString(json["kind"], path, "kind"),
      op: decodeString(json["op"], path, "op"),
    };
  },

  serialize(value: ProposedItemRef): any {
    return {
      ...extraProperties(value, ["capability", "id", "kind", "op"]),
      capability: value.capability,
      id: value.id,
      kind: value.kind,
      op: value.op,
    };
  },
};
