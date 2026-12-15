// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** What "Open in forge" opens. */
export interface ForgeAccessRequest {
  /**
   * A Change of the product: its request to merge, or its branch while it has none. The
   * repository when absent.
   */
  changeId?: string | null | undefined;
}

/** Converts `ForgeAccessRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ForgeAccessRequestSerializer = {
  parse(json: any, path = "$"): ForgeAccessRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["change_id"]),
      changeId:
        json["change_id"] != null
          ? decodeString(json["change_id"], path, "change_id")
          : json["change_id"],
    };
  },

  serialize(value: ForgeAccessRequest): any {
    return {
      ...extraProperties(value, ["changeId"]),
      change_id: value.changeId,
    };
  },
};
