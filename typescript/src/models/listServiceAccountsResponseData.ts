// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type ServiceAccount, ServiceAccountSerializer } from "./serviceAccount.js";

export interface ListServiceAccountsResponseData {
  serviceAccounts: ServiceAccount[];
}

/** Converts `ListServiceAccountsResponseData` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListServiceAccountsResponseDataSerializer = {
  parse(json: any, path = "$"): ListServiceAccountsResponseData {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["service_accounts"]),
      serviceAccounts: decodeList(
        json["service_accounts"],
        path,
        "service_accounts",
        (item: any, p: string, i: number) =>
          ServiceAccountSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ListServiceAccountsResponseData): any {
    return {
      ...extraProperties(value, ["serviceAccounts"]),
      service_accounts: value.serviceAccounts.map((item: any) =>
        ServiceAccountSerializer.serialize(item)
      ),
    };
  },
};
