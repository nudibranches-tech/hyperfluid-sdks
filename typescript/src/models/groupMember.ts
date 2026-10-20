// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * One member of a [`Group`]: a polymorphic principal (a user or a service
 * account), keyed the same way `grants` keys a principal. Carries the
 * principal's human-readable name so the management UI can list members without
 * an N+1 lookup.
 */
export interface GroupMember {
  principalId: string;
  /** A user's email or a service account's name (falls back to the id). */
  principalName: string;
  /** `"user"` | `"service_account"`. */
  principalType: string;
}

/** Converts `GroupMember` values from (`parse`) and to (`serialize`) their JSON form. */
export const GroupMemberSerializer = {
  parse(json: any, path = "$"): GroupMember {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["principal_id", "principal_name", "principal_type"]),
      principalId: decodeString(json["principal_id"], path, "principal_id"),
      principalName: decodeString(json["principal_name"], path, "principal_name"),
      principalType: decodeString(json["principal_type"], path, "principal_type"),
    };
  },

  serialize(value: GroupMember): any {
    return {
      ...extraProperties(value, ["principalId", "principalName", "principalType"]),
      principal_id: value.principalId,
      principal_name: value.principalName,
      principal_type: value.principalType,
    };
  },
};
