// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type TableClassificationResponse,
  TableClassificationResponseSerializer,
} from "./tableClassificationResponse.js";
/** Response for list of table classifications. */
export interface ListTableClassificationsResponse {
  classifications: TableClassificationResponse[];
}

/** Converts `ListTableClassificationsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListTableClassificationsResponseSerializer = {
  parse(json: any, path = "$"): ListTableClassificationsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["classifications"]),
      classifications: decodeList(
        json["classifications"],
        path,
        "classifications",
        (item: any, p: string, i: number) =>
          TableClassificationResponseSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ListTableClassificationsResponse): any {
    return {
      ...extraProperties(value, ["classifications"]),
      classifications: value.classifications.map((item: any) =>
        TableClassificationResponseSerializer.serialize(item)
      ),
    };
  },
};
