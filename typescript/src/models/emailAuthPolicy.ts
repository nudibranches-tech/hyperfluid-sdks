// this file is @generated
/**
 * How the pipeline responds to email authentication failures (SPF/DKIM/DMARC).
 * Verdicts are always recorded in attachment metadata regardless of policy.
 */
export const EmailAuthPolicy = {
  Permissive: "permissive",
  RejectOnDmarcFail: "reject_on_dmarc_fail",
  RejectOnAnyAuthFail: "reject_on_any_auth_fail",
} as const;
export type EmailAuthPolicy =
  | (typeof EmailAuthPolicy)[keyof typeof EmailAuthPolicy]
  | (string & {});

/** Converts `EmailAuthPolicy` values from (`parse`) and to (`serialize`) their JSON form. */
export const EmailAuthPolicySerializer = {
  parse(json: any): EmailAuthPolicy {
    return json;
  },

  serialize(value: EmailAuthPolicy): any {
    return value;
  },
};
