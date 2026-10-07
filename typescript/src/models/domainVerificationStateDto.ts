// this file is @generated

export const DomainVerificationStateDto = {
  Pending: "pending",
  Verified: "verified",
} as const;
export type DomainVerificationStateDto =
  | (typeof DomainVerificationStateDto)[keyof typeof DomainVerificationStateDto]
  | (string & {});

/** Converts `DomainVerificationStateDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const DomainVerificationStateDtoSerializer = {
  parse(json: any): DomainVerificationStateDto {
    return json;
  },

  serialize(value: DomainVerificationStateDto): any {
    return value;
  },
};
