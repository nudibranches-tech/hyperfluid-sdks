// this file is @generated
import { decodeString } from "../decode.js";
/** An SFTP exposure, spelled as in the SFTP settings API (`none`, `tcp_route`). */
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
