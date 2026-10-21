// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface AddGroupMemberRequestBody {
  principalId: string;
  /** `user` | `service_account`. */
  principalType: string;
}

/** Converts `AddGroupMemberRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const AddGroupMemberRequestBodySerializer = {
  parse(json: any, path = "$"): AddGroupMemberRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["principal_id", "principal_type"]),
      principalId: decodeString(json["principal_id"], path, "principal_id"),
      principalType: decodeString(json["principal_type"], path, "principal_type"),
    };
  },

  serialize(value: AddGroupMemberRequestBody): any {
    return {
      ...extraProperties(value, ["principalId", "principalType"]),
      principal_id: value.principalId,
      principal_type: value.principalType,
    };
  },
};
