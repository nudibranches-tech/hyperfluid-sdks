// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): GroupMember {
    return {
      ...extraProperties(json, ["principal_id", "principal_name", "principal_type"]),
      principalId: json["principal_id"],
      principalName: json["principal_name"],
      principalType: json["principal_type"],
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
