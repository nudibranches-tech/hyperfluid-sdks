// this file is @generated
import { extraProperties } from "../json.js";
import {
  type UserAttributesEntry,
  UserAttributesEntrySerializer,
} from "./userAttributesEntry.js";
/** Response for organization-wide user attributes (grouped by user). */
export interface OrgUserAttributesResponse {
  /** Map of user_id to their attributes. */
  users: UserAttributesEntry[];
}

/** Converts `OrgUserAttributesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgUserAttributesResponseSerializer = {
  parse(json: any): OrgUserAttributesResponse {
    return {
      ...extraProperties(json, ["users"]),
      users: json["users"].map((item: any) => UserAttributesEntrySerializer.parse(item)),
    };
  },

  serialize(value: OrgUserAttributesResponse): any {
    return {
      ...extraProperties(value, ["users"]),
      users: value.users.map((item: any) =>
        UserAttributesEntrySerializer.serialize(item)
      ),
    };
  },
};
