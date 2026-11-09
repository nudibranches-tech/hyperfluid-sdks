// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type AccountCredential,
  AccountCredentialSerializer,
} from "./accountCredential.js";
import {
  type AccountIdentityProvider,
  AccountIdentityProviderSerializer,
} from "./accountIdentityProvider.js";
import { type AccountPassword, AccountPasswordSerializer } from "./accountPassword.js";
/** The caller's own account in the organization's identity realm. */
export interface AccountOverview {
  createdAt?: Date | null | undefined;
  email?: string | null | undefined;
  firstName?: string | null | undefined;
  /** The organization's enabled identity providers, plus any other the account is linked to. */
  identityProviders: AccountIdentityProvider[];
  lastName?: string | null | undefined;
  /** The organization requires every member to use an authenticator app. */
  mfaRequired: boolean;
  /** Registered authenticator apps (TOTP). */
  otpAuthenticators: AccountCredential[];
  password?: AccountPassword | null | undefined;
  username: string;
}

/** Converts `AccountOverview` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccountOverviewSerializer = {
  parse(json: any, path = "$"): AccountOverview {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "email",
        "first_name",
        "identity_providers",
        "last_name",
        "mfa_required",
        "otp_authenticators",
        "password",
        "username",
      ]),
      createdAt:
        json["created_at"] != null
          ? decodeDateTime(json["created_at"], path, "created_at")
          : json["created_at"],
      email:
        json["email"] != null
          ? decodeString(json["email"], path, "email")
          : json["email"],
      firstName:
        json["first_name"] != null
          ? decodeString(json["first_name"], path, "first_name")
          : json["first_name"],
      identityProviders: decodeList(
        json["identity_providers"],
        path,
        "identity_providers",
        (item: any, p: string, i: number) =>
          AccountIdentityProviderSerializer.parse(item, decodePath(p, i))
      ),
      lastName:
        json["last_name"] != null
          ? decodeString(json["last_name"], path, "last_name")
          : json["last_name"],
      mfaRequired: decodeBoolean(json["mfa_required"], path, "mfa_required"),
      otpAuthenticators: decodeList(
        json["otp_authenticators"],
        path,
        "otp_authenticators",
        (item: any, p: string, i: number) =>
          AccountCredentialSerializer.parse(item, decodePath(p, i))
      ),
      password:
        json["password"] != null
          ? AccountPasswordSerializer.parse(
              json["password"],
              decodePath(path, "password")
            )
          : json["password"],
      username: decodeString(json["username"], path, "username"),
    };
  },

  serialize(value: AccountOverview): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "email",
        "firstName",
        "identityProviders",
        "lastName",
        "mfaRequired",
        "otpAuthenticators",
        "password",
        "username",
      ]),
      created_at: value.createdAt,
      email: value.email,
      first_name: value.firstName,
      identity_providers: value.identityProviders.map((item: any) =>
        AccountIdentityProviderSerializer.serialize(item)
      ),
      last_name: value.lastName,
      mfa_required: value.mfaRequired,
      otp_authenticators: value.otpAuthenticators.map((item: any) =>
        AccountCredentialSerializer.serialize(item)
      ),
      password:
        value.password != null
          ? AccountPasswordSerializer.serialize(value.password)
          : value.password,
      username: value.username,
    };
  },
};
