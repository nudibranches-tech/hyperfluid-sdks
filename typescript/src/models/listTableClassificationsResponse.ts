// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): ListTableClassificationsResponse {
    return {
      ...extraProperties(json, ["classifications"]),
      classifications: json["classifications"].map((item: any) =>
        TableClassificationResponseSerializer.parse(item)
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
