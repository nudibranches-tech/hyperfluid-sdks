// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type FakerSchemaOverview,
  FakerSchemaOverviewSerializer,
} from "./fakerSchemaOverview.js";

export interface GetFakerSchemaResponse {
  data: FakerSchemaOverview[];
}

/** Converts `GetFakerSchemaResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const GetFakerSchemaResponseSerializer = {
  parse(json: any, path = "$"): GetFakerSchemaResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        FakerSchemaOverviewSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: GetFakerSchemaResponse): any {
    return {
      ...extraProperties(value, ["data"]),
      data: value.data.map((item: any) => FakerSchemaOverviewSerializer.serialize(item)),
    };
  },
};
