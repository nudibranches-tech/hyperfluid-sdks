// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** One line of the statement. */
export interface CreditLedgerLine {
  /**
   * Who authorised it. `None` for machine-written spend lines, which are
   * attributed by principal instead.
   */
  actor?: string | null | undefined;
  amountMicroCredits: number;
  /**
   * Seconds of audio a transcription debit paid for (ADR-0075). `None` on
   * every other line.
   */
  audioSeconds?: number | null | undefined;
  balanceAfterMicroCredits: number;
  completionTokens?: number | null | undefined;
  createdAt: Date;
  /**
   * Decisions a decision-model debit paid for (decision-models.md
   * section 7). `None` on every other line.
   */
  decisions?: number | null | undefined;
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
  parse(json: any, path = "$"): CreditLedgerLine {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor",
        "amount_micro_credits",
        "audio_seconds",
        "balance_after_micro_credits",
        "completion_tokens",
        "created_at",
        "decisions",
        "id",
        "kind",
        "model_id",
        "note",
        "principal_id",
        "principal_type",
        "prompt_tokens",
      ]),
      actor:
        json["actor"] != null
          ? decodeString(json["actor"], path, "actor")
          : json["actor"],
      amountMicroCredits: decodeInteger(
        json["amount_micro_credits"],
        path,
        "amount_micro_credits"
      ),
      audioSeconds:
        json["audio_seconds"] != null
          ? decodeInteger(json["audio_seconds"], path, "audio_seconds")
          : json["audio_seconds"],
      balanceAfterMicroCredits: decodeInteger(
        json["balance_after_micro_credits"],
        path,
        "balance_after_micro_credits"
      ),
      completionTokens:
        json["completion_tokens"] != null
          ? decodeInteger(json["completion_tokens"], path, "completion_tokens")
          : json["completion_tokens"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      decisions:
        json["decisions"] != null
          ? decodeInteger(json["decisions"], path, "decisions")
          : json["decisions"],
      id: decodeString(json["id"], path, "id"),
      kind: decodeString(json["kind"], path, "kind"),
      modelId:
        json["model_id"] != null
          ? decodeString(json["model_id"], path, "model_id")
          : json["model_id"],
      note:
        json["note"] != null ? decodeString(json["note"], path, "note") : json["note"],
      principalId:
        json["principal_id"] != null
          ? decodeString(json["principal_id"], path, "principal_id")
          : json["principal_id"],
      principalType:
        json["principal_type"] != null
          ? decodeString(json["principal_type"], path, "principal_type")
          : json["principal_type"],
      promptTokens:
        json["prompt_tokens"] != null
          ? decodeInteger(json["prompt_tokens"], path, "prompt_tokens")
          : json["prompt_tokens"],
    };
  },

  serialize(value: CreditLedgerLine): any {
    return {
      ...extraProperties(value, [
        "actor",
        "amountMicroCredits",
        "audioSeconds",
        "balanceAfterMicroCredits",
        "completionTokens",
        "createdAt",
        "decisions",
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
      audio_seconds: value.audioSeconds,
      balance_after_micro_credits: value.balanceAfterMicroCredits,
      completion_tokens: value.completionTokens,
      created_at: value.createdAt,
      decisions: value.decisions,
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
