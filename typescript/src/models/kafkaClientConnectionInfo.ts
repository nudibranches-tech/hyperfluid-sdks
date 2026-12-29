// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodeString } from "../decode.js";

export interface KafkaClientConnectionInfo {
  audience: string;
  /** The in-cluster listener (`security_protocol`, `sasl_mechanism`). */
  bootstrapServers?: string | null | undefined;
  clusterCaAvailable: boolean;
  /**
   * The gateway listener, when the cluster has external access (TLS: `SASL_SSL` with the
   * cluster CA, same SASL mechanism).
   */
  externalBootstrapServers?: string | null | undefined;
  /** Topics the client may use: a prefixed grant ends with `*`, full access is `*`. */
  grantedTopics: string[];
  saslMechanism: string;
  securityProtocol: string;
  /** Absent while the client's credentials are not stored yet. */
  tokenEndpoint?: string | null | undefined;
}

/** Converts `KafkaClientConnectionInfo` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaClientConnectionInfoSerializer = {
  parse(json: any, path = "$"): KafkaClientConnectionInfo {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "audience",
        "bootstrap_servers",
        "cluster_ca_available",
        "external_bootstrap_servers",
        "granted_topics",
        "sasl_mechanism",
        "security_protocol",
        "token_endpoint",
      ]),
      audience: decodeString(json["audience"], path, "audience"),
      bootstrapServers:
        json["bootstrap_servers"] != null
          ? decodeString(json["bootstrap_servers"], path, "bootstrap_servers")
          : json["bootstrap_servers"],
      clusterCaAvailable: decodeBoolean(
        json["cluster_ca_available"],
        path,
        "cluster_ca_available"
      ),
      externalBootstrapServers:
        json["external_bootstrap_servers"] != null
          ? decodeString(
              json["external_bootstrap_servers"],
              path,
              "external_bootstrap_servers"
            )
          : json["external_bootstrap_servers"],
      grantedTopics: decodeList(
        json["granted_topics"],
        path,
        "granted_topics",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      saslMechanism: decodeString(json["sasl_mechanism"], path, "sasl_mechanism"),
      securityProtocol: decodeString(
        json["security_protocol"],
        path,
        "security_protocol"
      ),
      tokenEndpoint:
        json["token_endpoint"] != null
          ? decodeString(json["token_endpoint"], path, "token_endpoint")
          : json["token_endpoint"],
    };
  },

  serialize(value: KafkaClientConnectionInfo): any {
    return {
      ...extraProperties(value, [
        "audience",
        "bootstrapServers",
        "clusterCaAvailable",
        "externalBootstrapServers",
        "grantedTopics",
        "saslMechanism",
        "securityProtocol",
        "tokenEndpoint",
      ]),
      audience: value.audience,
      bootstrap_servers: value.bootstrapServers,
      cluster_ca_available: value.clusterCaAvailable,
      external_bootstrap_servers: value.externalBootstrapServers,
      granted_topics: value.grantedTopics,
      sasl_mechanism: value.saslMechanism,
      security_protocol: value.securityProtocol,
      token_endpoint: value.tokenEndpoint,
    };
  },
};
