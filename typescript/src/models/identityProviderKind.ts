// this file is @generated
/** Which external identity provider a broker federates to. */
export const IdentityProviderKind = {
  Github: "github",
  Google: "google",
  Oidc: "oidc",
} as const;
export type IdentityProviderKind =
  | (typeof IdentityProviderKind)[keyof typeof IdentityProviderKind]
  | (string & {});

/** Converts `IdentityProviderKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const IdentityProviderKindSerializer = {
  parse(json: any): IdentityProviderKind {
    return json;
  },

  serialize(value: IdentityProviderKind): any {
    return value;
  },
};
