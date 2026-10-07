// this file is @generated
import { extraProperties } from "../json.js";
import {
  type FakerTableOverview,
  FakerTableOverviewSerializer,
} from "./fakerTableOverview.js";

export interface GetFakerTablesResponse {
  data: FakerTableOverview[];
}

/** Converts `GetFakerTablesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const GetFakerTablesResponseSerializer = {
  parse(json: any): GetFakerTablesResponse {
    return {
      ...extraProperties(json, ["data"]),
      data: json["data"].map((item: any) => FakerTableOverviewSerializer.parse(item)),
    };
  },

  serialize(value: GetFakerTablesResponse): any {
    return {
      ...extraProperties(value, ["data"]),
      data: value.data.map((item: any) => FakerTableOverviewSerializer.serialize(item)),
    };
  },
};
