// this file is @generated
import { extraProperties } from "../json.js";
import { decodeNumber, decodeObject, decodeString } from "../decode.js";
/**
 * What a place's model key is: its purpose, its model, its budget (in credits) and what it
 * spent this month when the gateway says it.
 */
export interface PlaceModelView {
  /** The monthly ceiling, in platform credits (1 credit = 1 USD of upstream cost). */
  budgetCredits?: number | null | undefined;
  model?: string | null | undefined;
  purpose?: string | null | undefined;
  /** Spent this month, in credits, as the gateway last said; absent when unread. */
  spentCredits?: number | null | undefined;
}

/** Converts `PlaceModelView` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlaceModelViewSerializer = {
  parse(json: any, path = "$"): PlaceModelView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["budget_credits", "model", "purpose", "spent_credits"]),
      budgetCredits:
        json["budget_credits"] != null
          ? decodeNumber(json["budget_credits"], path, "budget_credits")
          : json["budget_credits"],
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      purpose:
        json["purpose"] != null
          ? decodeString(json["purpose"], path, "purpose")
          : json["purpose"],
      spentCredits:
        json["spent_credits"] != null
          ? decodeNumber(json["spent_credits"], path, "spent_credits")
          : json["spent_credits"],
    };
  },

  serialize(value: PlaceModelView): any {
    return {
      ...extraProperties(value, ["budgetCredits", "model", "purpose", "spentCredits"]),
      budget_credits: value.budgetCredits,
      model: value.model,
      purpose: value.purpose,
      spent_credits: value.spentCredits,
    };
  },
};
