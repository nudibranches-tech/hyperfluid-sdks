// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type QuotaProfileResponse,
  QuotaProfileResponseSerializer,
} from "./quotaProfileResponse.js";

export interface ListQuotaProfilesResponse {
  profiles: QuotaProfileResponse[];
}

/** Converts `ListQuotaProfilesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListQuotaProfilesResponseSerializer = {
  parse(json: any, path = "$"): ListQuotaProfilesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["profiles"]),
      profiles: decodeList(
        json["profiles"],
        path,
        "profiles",
        (item: any, p: string, i: number) =>
          QuotaProfileResponseSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ListQuotaProfilesResponse): any {
    return {
      ...extraProperties(value, ["profiles"]),
      profiles: value.profiles.map((item: any) =>
        QuotaProfileResponseSerializer.serialize(item)
      ),
    };
  },
};
