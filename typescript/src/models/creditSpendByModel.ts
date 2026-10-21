// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** Consumption grouped by model, for the credits panel. */
export interface CreditSpendByModel {
  calls: number;
  modelId: string;
  spentMicroCredits: number;
}

/** Converts `CreditSpendByModel` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreditSpendByModelSerializer = {
  parse(json: any, path = "$"): CreditSpendByModel {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["calls", "model_id", "spent_micro_credits"]),
      calls: decodeInteger(json["calls"], path, "calls"),
      modelId: decodeString(json["model_id"], path, "model_id"),
      spentMicroCredits: decodeInteger(
        json["spent_micro_credits"],
        path,
        "spent_micro_credits"
      ),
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
