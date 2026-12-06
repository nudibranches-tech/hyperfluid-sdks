// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/** A person as the register records them. */
export interface RegisterPerson {
  /** The account no longer exists: `display` and `email` are the record. */
  accountDeleted: boolean;
  /** The name, as snapshotted when they acted if the account is gone. */
  display: string;
  /**
   * The address, as snapshotted. Only `request:audit` holders reach the
   * register, so it is always shown here.
   */
  email: string;
  /** `None` once the account was deleted. */
  userId?: string | null | undefined;
}

/** Converts `RegisterPerson` values from (`parse`) and to (`serialize`) their JSON form. */
export const RegisterPersonSerializer = {
  parse(json: any, path = "$"): RegisterPerson {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["account_deleted", "display", "email", "user_id"]),
      accountDeleted: decodeBoolean(json["account_deleted"], path, "account_deleted"),
      display: decodeString(json["display"], path, "display"),
      email: decodeString(json["email"], path, "email"),
      userId:
        json["user_id"] != null
          ? decodeString(json["user_id"], path, "user_id")
          : json["user_id"],
    };
  },

  serialize(value: RegisterPerson): any {
    return {
      ...extraProperties(value, ["accountDeleted", "display", "email", "userId"]),
      account_deleted: value.accountDeleted,
      display: value.display,
      email: value.email,
      user_id: value.userId,
    };
  },
};
