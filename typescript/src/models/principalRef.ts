// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Who a write is for. */
export interface PrincipalRef {
  display: string;
  id: string;
  /** `user`: requests are made by, and grant to, people. */
  principalType: string;
}

/** Converts `PrincipalRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const PrincipalRefSerializer = {
  parse(json: any, path = "$"): PrincipalRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["display", "id", "principal_type"]),
      display: decodeString(json["display"], path, "display"),
      id: decodeString(json["id"], path, "id"),
      principalType: decodeString(json["principal_type"], path, "principal_type"),
    };
  },

  serialize(value: PrincipalRef): any {
    return {
      ...extraProperties(value, ["display", "id", "principalType"]),
      display: value.display,
      id: value.id,
      principal_type: value.principalType,
    };
  },
};
