// this file is @generated
import { extraProperties } from "../json.js";
/** Consumption grouped by model, for the credits panel. */
export interface CreditSpendByModel {
  calls: number;
  modelId: string;
  spentMicroCredits: number;
}

/** Converts `CreditSpendByModel` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreditSpendByModelSerializer = {
  parse(json: any): CreditSpendByModel {
    return {
      ...extraProperties(json, ["calls", "model_id", "spent_micro_credits"]),
      calls: json["calls"],
      modelId: json["model_id"],
      spentMicroCredits: json["spent_micro_credits"],
    };
  },

  serialize(value: CreditSpendByModel): any {
    return {
      ...extraProperties(value, ["calls", "modelId", "spentMicroCredits"]),
      calls: value.calls,
      model_id: value.modelId,
      spent_micro_credits: value.spentMicroCredits,
    };
  },
};
