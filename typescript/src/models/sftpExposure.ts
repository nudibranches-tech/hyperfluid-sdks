// this file is @generated
import { decodeString } from "../decode.js";
/** Where an organization's SFTP front is reachable from. */
export const SftpExposure = {
  None: "none",
  TcpRoute: "tcp_route",
} as const;
export type SftpExposure = (typeof SftpExposure)[keyof typeof SftpExposure];

/** Converts `SftpExposure` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpExposureSerializer = {
  parse(json: any, path = "$"): SftpExposure {
    return decodeString(json, path) as SftpExposure;
  },

  serialize(value: SftpExposure | (string & {})): any {
    return value;
  },
};
