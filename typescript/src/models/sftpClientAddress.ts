// this file is @generated
import { decodeString } from "../decode.js";
/**
 * How the client address reaches the zone's SFTP front, as the operator
 * published it (`OrgStorage.status.sftpClientAddress`). Source restrictions
 * are checked under `preserved` and `proxy_protocol`; under `untrusted` s0
 * refuses every login of a source-restricted account.
 */
export const SftpClientAddress = {
  Preserved: "preserved",
  ProxyProtocol: "proxy_protocol",
  Untrusted: "untrusted",
} as const;
export type SftpClientAddress =
  (typeof SftpClientAddress)[keyof typeof SftpClientAddress];

/** Converts `SftpClientAddress` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpClientAddressSerializer = {
  parse(json: any, path = "$"): SftpClientAddress {
    return decodeString(json, path) as SftpClientAddress;
  },

  serialize(value: SftpClientAddress | (string & {})): any {
    return value;
  },
};
