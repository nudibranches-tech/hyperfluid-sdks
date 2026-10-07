// this file is @generated
import { extraProperties } from "../json.js";

export interface AddGroupMemberRequestBody {
  principalId: string;
  /** `user` | `service_account`. */
  principalType: string;
}

/** Converts `AddGroupMemberRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const AddGroupMemberRequestBodySerializer = {
  parse(json: any): AddGroupMemberRequestBody {
    return {
      ...extraProperties(json, ["principal_id", "principal_type"]),
      principalId: json["principal_id"],
      principalType: json["principal_type"],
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
