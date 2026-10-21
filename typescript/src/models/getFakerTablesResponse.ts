// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type FakerTableOverview,
  FakerTableOverviewSerializer,
} from "./fakerTableOverview.js";

export interface GetFakerTablesResponse {
  data: FakerTableOverview[];
}

/** Converts `GetFakerTablesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const GetFakerTablesResponseSerializer = {
  parse(json: any, path = "$"): GetFakerTablesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        FakerTableOverviewSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: GetFakerTablesResponse): any {
    return {
      ...extraProperties(value, ["data"]),
      data: value.data.map((item: any) => FakerTableOverviewSerializer.serialize(item)),
    };
  },
};
