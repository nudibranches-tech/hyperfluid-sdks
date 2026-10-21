// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type CreditSpendByModel,
  CreditSpendByModelSerializer,
} from "./creditSpendByModel.js";

export interface CreditSpendByModelResponse {
  models: CreditSpendByModel[];
}

/** Converts `CreditSpendByModelResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreditSpendByModelResponseSerializer = {
  parse(json: any, path = "$"): CreditSpendByModelResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["models"]),
      models: decodeList(
        json["models"],
        path,
        "models",
        (item: any, p: string, i: number) =>
          CreditSpendByModelSerializer.parse(item, decodePath(p, i))
      ),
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
