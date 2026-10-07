// this file is @generated
import { extraProperties } from "../json.js";
import {
  type QuotaProfileResponse,
  QuotaProfileResponseSerializer,
} from "./quotaProfileResponse.js";

export interface ListQuotaProfilesResponse {
  profiles: QuotaProfileResponse[];
}

/** Converts `ListQuotaProfilesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListQuotaProfilesResponseSerializer = {
  parse(json: any): ListQuotaProfilesResponse {
    return {
      ...extraProperties(json, ["profiles"]),
      profiles: json["profiles"].map((item: any) =>
        QuotaProfileResponseSerializer.parse(item)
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
