// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
/** What an organization holds right now. */
export interface CreditBalance {
  /**
   * May be negative: calls settle after admission, and a settlement refused
   * for want of balance would be a debit we simply lost. The gateway refuses
   * at zero; the ledger records what actually happened.
   */
  balanceMicroCredits: number;
  lifetimeGrantedMicroCredits: number;
  organizationId: string;
  updatedAt: Date;
}

/** Converts `CreditBalance` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreditBalanceSerializer = {
  parse(json: any): CreditBalance {
    return {
      ...extraProperties(json, [
        "balance_micro_credits",
        "lifetime_granted_micro_credits",
        "organization_id",
        "updated_at",
      ]),
      balanceMicroCredits: json["balance_micro_credits"],
      lifetimeGrantedMicroCredits: json["lifetime_granted_micro_credits"],
      organizationId: json["organization_id"],
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: CreditBalance): any {
    return {
      ...extraProperties(value, [
        "balanceMicroCredits",
        "lifetimeGrantedMicroCredits",
        "organizationId",
        "updatedAt",
      ]),
      balance_micro_credits: value.balanceMicroCredits,
      lifetime_granted_micro_credits: value.lifetimeGrantedMicroCredits,
      organization_id: value.organizationId,
      updated_at: value.updatedAt,
    };
  },
};
