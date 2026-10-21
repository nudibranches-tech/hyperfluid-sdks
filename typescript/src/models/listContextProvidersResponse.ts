// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type ContextProviderResponse,
  ContextProviderResponseSerializer,
} from "./contextProviderResponse.js";
/** Response for list of context providers. */
export interface ListContextProvidersResponse {
  providers: ContextProviderResponse[];
}

/** Converts `ListContextProvidersResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListContextProvidersResponseSerializer = {
  parse(json: any, path = "$"): ListContextProvidersResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["providers"]),
      providers: decodeList(
        json["providers"],
        path,
        "providers",
        (item: any, p: string, i: number) =>
          ContextProviderResponseSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ListContextProvidersResponse): any {
    return {
      ...extraProperties(value, ["providers"]),
      providers: value.providers.map((item: any) =>
        ContextProviderResponseSerializer.serialize(item)
      ),
    };
  },
};
