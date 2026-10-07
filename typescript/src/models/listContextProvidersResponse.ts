// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): ListContextProvidersResponse {
    return {
      ...extraProperties(json, ["providers"]),
      providers: json["providers"].map((item: any) =>
        ContextProviderResponseSerializer.parse(item)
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
