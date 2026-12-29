// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Records the OIDC client the platform provisioned for a container app. */
export interface ContainerAppAuthStatus {
  /** `client_id` of the OIDC client this app signs users in with. */
  clientId: string;
  /**
   * Organization realm the client lives in, or the pool id when the app
   * signs in through a user pool.
   */
  realm: string;
  /**
   * The `UserPool` the app signs in through; absent for the organization
   * realm.
   */
  userPool?: string | null | undefined;
}

/** Converts `ContainerAppAuthStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerAppAuthStatusSerializer = {
  parse(json: any, path = "$"): ContainerAppAuthStatus {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["clientId", "realm", "userPool"]),
      clientId: decodeString(json["clientId"], path, "clientId"),
      realm: decodeString(json["realm"], path, "realm"),
      userPool:
        json["userPool"] != null
          ? decodeString(json["userPool"], path, "userPool")
          : json["userPool"],
    };
  },

  serialize(value: ContainerAppAuthStatus): any {
    return {
      ...extraProperties(value, ["clientId", "realm", "userPool"]),
      clientId: value.clientId,
      realm: value.realm,
      userPool: value.userPool,
    };
  },
};
