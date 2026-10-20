// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type FakerTableOverview,
  FakerTableOverviewSerializer,
} from "./fakerTableOverview.js";

export interface GetFakerTableResponse {
  data: FakerTableOverview;
}

/** Converts `GetFakerTableResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const GetFakerTableResponseSerializer = {
  parse(json: any, path = "$"): GetFakerTableResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data"]),
      data: FakerTableOverviewSerializer.parse(json["data"], decodePath(path, "data")),
    };
  },

  serialize(value: GetFakerTableResponse): any {
    return {
      ...extraProperties(value, ["data"]),
      data: FakerTableOverviewSerializer.serialize(value.data),
    };
  },
};
