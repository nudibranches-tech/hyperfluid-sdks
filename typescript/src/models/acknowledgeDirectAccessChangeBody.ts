// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Why a change of access stands. */
export interface AcknowledgeDirectAccessChangeBody {
  /**
   * What the member checked and why the change is right; 2000 characters at
   * most. Untrusted text for whoever reads it back.
   */
  note: string;
}

/** Converts `AcknowledgeDirectAccessChangeBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const AcknowledgeDirectAccessChangeBodySerializer = {
  parse(json: any, path = "$"): AcknowledgeDirectAccessChangeBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["note"]),
      note: decodeString(json["note"], path, "note"),
    };
  },

  serialize(value: AcknowledgeDirectAccessChangeBody): any {
    return {
      ...extraProperties(value, ["note"]),
      note: value.note,
    };
  },
};
