// this file is @generated
import { extraProperties } from "../json.js";
import {
  type CreditSpendByModel,
  CreditSpendByModelSerializer,
} from "./creditSpendByModel.js";

export interface CreditSpendByModelResponse {
  models: CreditSpendByModel[];
}

/** Converts `CreditSpendByModelResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreditSpendByModelResponseSerializer = {
  parse(json: any): CreditSpendByModelResponse {
    return {
      ...extraProperties(json, ["models"]),
      models: json["models"].map((item: any) => CreditSpendByModelSerializer.parse(item)),
    };
  },

  serialize(value: CreditSpendByModelResponse): any {
    return {
      ...extraProperties(value, ["models"]),
      models: value.models.map((item: any) =>
        CreditSpendByModelSerializer.serialize(item)
      ),
    };
  },
};
