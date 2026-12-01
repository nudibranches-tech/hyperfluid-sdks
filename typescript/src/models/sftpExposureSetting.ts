// this file is @generated
import { decodeString } from "../decode.js";
/**
 * An SFTP exposure as the audit trail records it, spelled like the console's
 * SFTP settings API (`none`, `tcp_route`), not like the CRD (`tcpRoute`).
 */
export const SftpExposureSetting = {
  None: "none",
  TcpRoute: "tcp_route",
} as const;
export type SftpExposureSetting =
  (typeof SftpExposureSetting)[keyof typeof SftpExposureSetting];

/** Converts `SftpExposureSetting` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpExposureSettingSerializer = {
  parse(json: any, path = "$"): SftpExposureSetting {
    return decodeString(json, path) as SftpExposureSetting;
  },

  serialize(value: SftpExposureSetting | (string & {})): any {
    return value;
  },
};
