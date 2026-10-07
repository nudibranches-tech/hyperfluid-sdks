// this file is @generated
import { extraProperties } from "../json.js";
import { type ServiceAccount, ServiceAccountSerializer } from "./serviceAccount.js";

export interface ListServiceAccountsResponseData {
  serviceAccounts: ServiceAccount[];
}

/** Converts `ListServiceAccountsResponseData` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListServiceAccountsResponseDataSerializer = {
  parse(json: any): ListServiceAccountsResponseData {
    return {
      ...extraProperties(json, ["service_accounts"]),
      serviceAccounts: json["service_accounts"].map((item: any) =>
        ServiceAccountSerializer.parse(item)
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
