// this file is @generated
import { extraProperties } from "../json.js";
import {
  type FakerSchemaOverview,
  FakerSchemaOverviewSerializer,
} from "./fakerSchemaOverview.js";

export interface GetFakerSchemaResponse {
  data: FakerSchemaOverview[];
}

/** Converts `GetFakerSchemaResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const GetFakerSchemaResponseSerializer = {
  parse(json: any): GetFakerSchemaResponse {
    return {
      ...extraProperties(json, ["data"]),
      data: json["data"].map((item: any) => FakerSchemaOverviewSerializer.parse(item)),
    };
  },

  serialize(value: GetFakerSchemaResponse): any {
    return {
      ...extraProperties(value, ["data"]),
      data: value.data.map((item: any) => FakerSchemaOverviewSerializer.serialize(item)),
    };
  },
};
