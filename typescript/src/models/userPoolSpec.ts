// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type BrandingSpec, BrandingSpecSerializer } from "./brandingSpec.js";
import { type MfaSpec, MfaSpecSerializer } from "./mfaSpec.js";
import {
  type OrganizationsSpec,
  OrganizationsSpecSerializer,
} from "./organizationsSpec.js";
import {
  type PasswordPolicySpec,
  PasswordPolicySpecSerializer,
} from "./passwordPolicySpec.js";
import {
  type PoolConnectionSpec,
  PoolConnectionSpecSerializer,
} from "./poolConnectionSpec.js";
import { type SignUpSpec, SignUpSpecSerializer } from "./signUpSpec.js";
import {
  type TokenLifetimesSpec,
  TokenLifetimesSpecSerializer,
} from "./tokenLifetimesSpec.js";

export interface UserPoolSpec {
  branding?: BrandingSpec | null | undefined;
  /** Pool-wide sign-in methods besides email and password. */
  connections?: PoolConnectionSpec[] | undefined;
  /**
   * A domain the organization proved with a `DomainVerification`, serving
   * the pool instead of an allocated platform host. Absent = platform host.
   */
  customDomain?: string | null | undefined;
  /** Name shown on the sign-in pages and in emails. */
  displayName: string;
  mfa?: MfaSpec | null | undefined;
  organizations?: OrganizationsSpec | null | undefined;
  /** Passkey sign-in. Absent = platform default. */
  passkeys?: boolean | null | undefined;
  passwordPolicy?: PasswordPolicySpec | null | undefined;
  signUp?: SignUpSpec | null | undefined;
  tokenLifetimes?: TokenLifetimesSpec | null | undefined;
}

/** Converts `UserPoolSpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserPoolSpecSerializer = {
  parse(json: any, path = "$"): UserPoolSpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "branding",
        "connections",
        "customDomain",
        "displayName",
        "mfa",
        "organizations",
        "passkeys",
        "passwordPolicy",
        "signUp",
        "tokenLifetimes",
      ]),
      branding:
        json["branding"] != null
          ? BrandingSpecSerializer.parse(json["branding"], decodePath(path, "branding"))
          : json["branding"],
      connections:
        json["connections"] != null
          ? decodeList(
              json["connections"],
              path,
              "connections",
              (item: any, p: string, i: number) =>
                PoolConnectionSpecSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      customDomain:
        json["customDomain"] != null
          ? decodeString(json["customDomain"], path, "customDomain")
          : json["customDomain"],
      displayName: decodeString(json["displayName"], path, "displayName"),
      mfa:
        json["mfa"] != null
          ? MfaSpecSerializer.parse(json["mfa"], decodePath(path, "mfa"))
          : json["mfa"],
      organizations:
        json["organizations"] != null
          ? OrganizationsSpecSerializer.parse(
              json["organizations"],
              decodePath(path, "organizations")
            )
          : json["organizations"],
      passkeys:
        json["passkeys"] != null
          ? decodeBoolean(json["passkeys"], path, "passkeys")
          : json["passkeys"],
      passwordPolicy:
        json["passwordPolicy"] != null
          ? PasswordPolicySpecSerializer.parse(
              json["passwordPolicy"],
              decodePath(path, "passwordPolicy")
            )
          : json["passwordPolicy"],
      signUp:
        json["signUp"] != null
          ? SignUpSpecSerializer.parse(json["signUp"], decodePath(path, "signUp"))
          : json["signUp"],
      tokenLifetimes:
        json["tokenLifetimes"] != null
          ? TokenLifetimesSpecSerializer.parse(
              json["tokenLifetimes"],
              decodePath(path, "tokenLifetimes")
            )
          : json["tokenLifetimes"],
    };
  },

  serialize(value: UserPoolSpec): any {
    return {
      ...extraProperties(value, [
        "branding",
        "connections",
        "customDomain",
        "displayName",
        "mfa",
        "organizations",
        "passkeys",
        "passwordPolicy",
        "signUp",
        "tokenLifetimes",
      ]),
      branding:
        value.branding != null
          ? BrandingSpecSerializer.serialize(value.branding)
          : value.branding,
      connections:
        value.connections != null
          ? value.connections.map((item: any) =>
              PoolConnectionSpecSerializer.serialize(item)
            )
          : undefined,
      customDomain: value.customDomain,
      displayName: value.displayName,
      mfa: value.mfa != null ? MfaSpecSerializer.serialize(value.mfa) : value.mfa,
      organizations:
        value.organizations != null
          ? OrganizationsSpecSerializer.serialize(value.organizations)
          : value.organizations,
      passkeys: value.passkeys,
      passwordPolicy:
        value.passwordPolicy != null
          ? PasswordPolicySpecSerializer.serialize(value.passwordPolicy)
          : value.passwordPolicy,
      signUp:
        value.signUp != null
          ? SignUpSpecSerializer.serialize(value.signUp)
          : value.signUp,
      tokenLifetimes:
        value.tokenLifetimes != null
          ? TokenLifetimesSpecSerializer.serialize(value.tokenLifetimes)
          : value.tokenLifetimes,
    };
  },
};
