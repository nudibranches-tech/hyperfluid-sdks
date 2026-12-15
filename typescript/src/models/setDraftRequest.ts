// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Makes the caller's draft another Change of theirs. */
export interface SetDraftRequest {
  changeId: string;
}

/** Converts `SetDraftRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetDraftRequestSerializer = {
  parse(json: any, path = "$"): SetDraftRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["change_id"]),
      changeId: decodeString(json["change_id"], path, "change_id"),
    };
  },

  serialize(value: SetDraftRequest): any {
    return {
      ...extraProperties(value, ["changeId"]),
      change_id: value.changeId,
    };
  },
};
