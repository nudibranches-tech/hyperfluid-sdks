// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface ApproveCodeAccessAskRequest {
  note?: string | null | undefined;
  /**
   * Narrower scopes than the one asked for, one grant each; absent keeps
   * the scope asked for.
   */
  scopes?: string[] | null | undefined;
}

/** Converts `ApproveCodeAccessAskRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApproveCodeAccessAskRequestSerializer = {
  parse(json: any, path = "$"): ApproveCodeAccessAskRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["note", "scopes"]),
      note:
        json["note"] != null ? decodeString(json["note"], path, "note") : json["note"],
      scopes:
        json["scopes"] != null
          ? decodeList(
              json["scopes"],
              path,
              "scopes",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["scopes"],
    };
  },

  serialize(value: ApproveCodeAccessAskRequest): any {
    return {
      ...extraProperties(value, ["note", "scopes"]),
      note: value.note,
      scopes: value.scopes,
    };
  },
};
