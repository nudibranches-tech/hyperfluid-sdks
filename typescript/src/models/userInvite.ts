// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/**
 * A user created by invitation: they get an email to verify their address
 * and set a password.
 */
export interface UserInvite {
  /**
   * Client of the pool the email's "back to application" link returns to.
   * Goes with `redirect_uri`: both or neither.
   */
  clientId?: string | null | undefined;
  email: string;
  firstName?: string | null | undefined;
  lastName?: string | null | undefined;
  /** One of the redirect URIs registered on `client_id`, matched exactly. */
  redirectUri?: string | null | undefined;
  /**
   * Email the invitation now. With `false` the account is only created and
   * the invitation can be sent later with `POST /users/{user_id}/invitation`.
   */
  sendInvitation?: boolean | undefined;
}

/** Converts `UserInvite` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserInviteSerializer = {
  parse(json: any, path = "$"): UserInvite {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "client_id",
        "email",
        "first_name",
        "last_name",
        "redirect_uri",
        "send_invitation",
      ]),
      clientId:
        json["client_id"] != null
          ? decodeString(json["client_id"], path, "client_id")
          : json["client_id"],
      email: decodeString(json["email"], path, "email"),
      firstName:
        json["first_name"] != null
          ? decodeString(json["first_name"], path, "first_name")
          : json["first_name"],
      lastName:
        json["last_name"] != null
          ? decodeString(json["last_name"], path, "last_name")
          : json["last_name"],
      redirectUri:
        json["redirect_uri"] != null
          ? decodeString(json["redirect_uri"], path, "redirect_uri")
          : json["redirect_uri"],
      sendInvitation:
        json["send_invitation"] != null
          ? decodeBoolean(json["send_invitation"], path, "send_invitation")
          : undefined,
    };
  },

  serialize(value: UserInvite): any {
    return {
      ...extraProperties(value, [
        "clientId",
        "email",
        "firstName",
        "lastName",
        "redirectUri",
        "sendInvitation",
      ]),
      client_id: value.clientId,
      email: value.email,
      first_name: value.firstName,
      last_name: value.lastName,
      redirect_uri: value.redirectUri,
      send_invitation: value.sendInvitation,
    };
  },
};
