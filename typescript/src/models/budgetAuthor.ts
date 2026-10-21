// this file is @generated
import { decodeString } from "../decode.js";
/** Who set a ceiling, and therefore who may change it. */
export const BudgetAuthor = {
  Platform: "platform",
  Organization: "organization",
} as const;
export type BudgetAuthor =
  | (typeof BudgetAuthor)[keyof typeof BudgetAuthor]
  | (string & {});

/** Converts `BudgetAuthor` values from (`parse`) and to (`serialize`) their JSON form. */
export const BudgetAuthorSerializer = {
  parse(json: any, path = "$"): BudgetAuthor {
    return decodeString(json, path);
  },

  serialize(value: BudgetAuthor): any {
    return value;
  },
};
