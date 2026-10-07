// this file is @generated
import { extraProperties } from "../json.js";
import { type SpendWindow, SpendWindowSerializer } from "./spendWindow.js";
/**
 * Set one ceiling on one API key.
 *
 * Organization-wide ceilings are deliberately NOT settable here: they bound
 * the platform's exposure and are the cockpit's to set. An org admin
 * allocates inside what was sold.
 */
export interface SetKeyBudgetBody {
  apiKeyId: string;
  /** Whole credits, as a human types them. */
  credits: number;
  window: SpendWindow;
}

/** Converts `SetKeyBudgetBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetKeyBudgetBodySerializer = {
  parse(json: any): SetKeyBudgetBody {
    return {
      ...extraProperties(json, ["api_key_id", "credits", "window"]),
      apiKeyId: json["api_key_id"],
      credits: json["credits"],
      window: SpendWindowSerializer.parse(json["window"]),
    };
  },

  serialize(value: SetKeyBudgetBody): any {
    return {
      ...extraProperties(value, ["apiKeyId", "credits", "window"]),
      api_key_id: value.apiKeyId,
      credits: value.credits,
      window: SpendWindowSerializer.serialize(value.window),
    };
  },
};
