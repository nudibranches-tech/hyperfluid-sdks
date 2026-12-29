// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type IdentityLoginEndpointKind,
  IdentityLoginEndpointKindSerializer,
} from "./identityLoginEndpointKind.js";
/**
 * One address of the database's primary. Poolers are never listed: they
 * cannot carry this sign-in.
 */
export interface IdentityLoginEndpoint {
  host: string;
  kind: IdentityLoginEndpointKind | (string & {});
  port: number;
  /**
   * The name the server's certificate carries: what `sslmode=verify-full`
   * must check whatever address is dialled.
   */
  tlsServerName: string;
}

/** Converts `IdentityLoginEndpoint` values from (`parse`) and to (`serialize`) their JSON form. */
export const IdentityLoginEndpointSerializer = {
  parse(json: any, path = "$"): IdentityLoginEndpoint {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["host", "kind", "port", "tls_server_name"]),
      host: decodeString(json["host"], path, "host"),
      kind: IdentityLoginEndpointKindSerializer.parse(
        json["kind"],
        decodePath(path, "kind")
      ),
      port: decodeInteger(json["port"], path, "port"),
      tlsServerName: decodeString(json["tls_server_name"], path, "tls_server_name"),
    };
  },

  serialize(value: IdentityLoginEndpoint): any {
    return {
      ...extraProperties(value, ["host", "kind", "port", "tlsServerName"]),
      host: value.host,
      kind: IdentityLoginEndpointKindSerializer.serialize(value.kind),
      port: value.port,
      tls_server_name: value.tlsServerName,
    };
  },
};
