// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * The credentials of a client, shown once per secret version. Sent with
 * `Cache-Control: no-store`; never logged or audited.
 */
export interface KafkaHfClientSecretResponse {
  audience: string;
  bootstrapServers?: string | null | undefined;
  clientSecret: string;
  externalBootstrapServers?: string | null | undefined;
  keycloakClientId: string;
  tokenEndpoint: string;
}

/** Converts `KafkaHfClientSecretResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaHfClientSecretResponseSerializer = {
  parse(json: any, path = "$"): KafkaHfClientSecretResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "audience",
        "bootstrap_servers",
        "client_secret",
        "external_bootstrap_servers",
        "keycloak_client_id",
        "token_endpoint",
      ]),
      audience: decodeString(json["audience"], path, "audience"),
      bootstrapServers:
        json["bootstrap_servers"] != null
          ? decodeString(json["bootstrap_servers"], path, "bootstrap_servers")
          : json["bootstrap_servers"],
      clientSecret: decodeString(json["client_secret"], path, "client_secret"),
      externalBootstrapServers:
        json["external_bootstrap_servers"] != null
          ? decodeString(
              json["external_bootstrap_servers"],
              path,
              "external_bootstrap_servers"
            )
          : json["external_bootstrap_servers"],
      keycloakClientId: decodeString(
        json["keycloak_client_id"],
        path,
        "keycloak_client_id"
      ),
      tokenEndpoint: decodeString(json["token_endpoint"], path, "token_endpoint"),
    };
  },

  serialize(value: KafkaHfClientSecretResponse): any {
    return {
      ...extraProperties(value, [
        "audience",
        "bootstrapServers",
        "clientSecret",
        "externalBootstrapServers",
        "keycloakClientId",
        "tokenEndpoint",
      ]),
      audience: value.audience,
      bootstrap_servers: value.bootstrapServers,
      client_secret: value.clientSecret,
      external_bootstrap_servers: value.externalBootstrapServers,
      keycloak_client_id: value.keycloakClientId,
      token_endpoint: value.tokenEndpoint,
    };
  },
};
