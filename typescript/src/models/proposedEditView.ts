// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ItemDelta, ItemDeltaSerializer } from "./itemDelta.js";
import { type ItemEdit, ItemEditSerializer } from "./itemEdit.js";

export interface ProposedEditView {
  delta?: ItemDelta | null | undefined;
  edit: ItemEdit;
  id: string;
}

/** Converts `ProposedEditView` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProposedEditViewSerializer = {
  parse(json: any, path = "$"): ProposedEditView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["delta", "edit", "id"]),
      delta:
        json["delta"] != null
          ? ItemDeltaSerializer.parse(json["delta"], decodePath(path, "delta"))
          : json["delta"],
      edit: ItemEditSerializer.parse(json["edit"], decodePath(path, "edit")),
      id: decodeString(json["id"], path, "id"),
    };
  },

  serialize(value: ProposedEditView): any {
    return {
      ...extraProperties(value, ["delta", "edit", "id"]),
      delta:
        value.delta != null ? ItemDeltaSerializer.serialize(value.delta) : value.delta,
      edit: ItemEditSerializer.serialize(value.edit),
      id: value.id,
    };
  },
};
