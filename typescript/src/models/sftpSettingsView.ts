// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import { type SftpZoneView, SftpZoneViewSerializer } from "./sftpZoneView.js";
/** The organization's SFTP settings, one entry per storage zone. */
export interface SftpSettingsView {
  /**
   * Whether this platform has a public Gateway for SFTP (ADR-0067 D9).
   * While false, endpoints are reachable from inside the platform only and
   * a move to `tcp_route` is refused; a zone already on `tcp_route` keeps
   * it, unpublished. It says the Gateway is configured, not that it works:
   * the zone's `SftpExposed` condition says that.
   */
  publicExposureAvailable: boolean;
  zones: SftpZoneView[];
}

/** Converts `SftpSettingsView` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpSettingsViewSerializer = {
  parse(json: any, path = "$"): SftpSettingsView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["public_exposure_available", "zones"]),
      publicExposureAvailable: decodeBoolean(
        json["public_exposure_available"],
        path,
        "public_exposure_available"
      ),
      zones: decodeList(json["zones"], path, "zones", (item: any, p: string, i: number) =>
        SftpZoneViewSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: SftpSettingsView): any {
    return {
      ...extraProperties(value, ["publicExposureAvailable", "zones"]),
      public_exposure_available: value.publicExposureAvailable,
      zones: value.zones.map((item: any) => SftpZoneViewSerializer.serialize(item)),
    };
  },
};
