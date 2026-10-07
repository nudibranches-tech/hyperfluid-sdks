// this file is @generated
/** Visibility scope of a secret. Immutable after creation. */
export const SecretScope = {
  Organization: "organization",
  User: "user",
} as const;
export type SecretScope = (typeof SecretScope)[keyof typeof SecretScope] | (string & {});

/** Converts `SecretScope` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretScopeSerializer = {
  parse(json: any): SecretScope {
    return json;
  },

  serialize(value: SecretScope): any {
    return value;
  },
};
