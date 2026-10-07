// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
/** One line of the statement. */
export interface CreditLedgerLine {
  /**
   * Who authorised it. `None` for machine-written spend lines, which are
   * attributed by principal instead.
   */
  actor?: string | null | undefined;
  amountMicroCredits: number;
  balanceAfterMicroCredits: number;
  completionTokens?: number | null | undefined;
  createdAt: Date;
  id: string;
  kind: string;
  modelId?: string | null | undefined;
  note?: string | null | undefined;
  principalId?: string | null | undefined;
  principalType?: string | null | undefined;
  promptTokens?: number | null | undefined;
}

/** Converts `CreditLedgerLine` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreditLedgerLineSerializer = {
  parse(json: any): CreditLedgerLine {
    return {
      ...extraProperties(json, [
        "actor",
        "amount_micro_credits",
        "balance_after_micro_credits",
        "completion_tokens",
        "created_at",
        "id",
        "kind",
        "model_id",
        "note",
        "principal_id",
        "principal_type",
        "prompt_tokens",
      ]),
      actor: json["actor"],
      amountMicroCredits: json["amount_micro_credits"],
      balanceAfterMicroCredits: json["balance_after_micro_credits"],
      completionTokens: json["completion_tokens"],
      createdAt: parseDateTime(json["created_at"]),
      id: json["id"],
      kind: json["kind"],
      modelId: json["model_id"],
      note: json["note"],
      principalId: json["principal_id"],
      principalType: json["principal_type"],
      promptTokens: json["prompt_tokens"],
    };
  },

  serialize(value: CreditLedgerLine): any {
    return {
      ...extraProperties(value, [
        "actor",
        "amountMicroCredits",
        "balanceAfterMicroCredits",
        "completionTokens",
        "createdAt",
        "id",
        "kind",
        "modelId",
        "note",
        "principalId",
        "principalType",
        "promptTokens",
      ]),
      actor: value.actor,
      amount_micro_credits: value.amountMicroCredits,
      balance_after_micro_credits: value.balanceAfterMicroCredits,
      completion_tokens: value.completionTokens,
      created_at: value.createdAt,
      id: value.id,
      kind: value.kind,
      model_id: value.modelId,
      note: value.note,
      principal_id: value.principalId,
      principal_type: value.principalType,
      prompt_tokens: value.promptTokens,
    };
  },
};
