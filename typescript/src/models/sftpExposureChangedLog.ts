// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type SftpExposureSetting,
  SftpExposureSettingSerializer,
} from "./sftpExposureSetting.js";
import {
  type SftpZoneExposureChange,
  SftpZoneExposureChangeSerializer,
} from "./sftpZoneExposureChange.js";
/**
 * Audit payload for an organization admin's SFTP exposure change. Recorded
 * once per request that moves at least one zone, before any zone is written;
 * a request that moves none records nothing.
 *
 * Zones can disagree before the change (one written by an earlier request,
 * another not reached by the feature sync yet), so the previous exposure is
 * recorded per zone rather than as one value. Zones already at the requested
 * exposure are left out: they did not change.
 */
export interface SftpExposureChangedLog {
  /**
   * The caller's validated Keycloak subject, the same value as the
   * entry's `oauth_id`.
   */
  actor: string;
  exposure: SftpExposureSetting | (string & {});
  organizationId: string;
  /** The zones the change moves, primary zone first. */
  zones: SftpZoneExposureChange[];
}

/** Converts `SftpExposureChangedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpExposureChangedLogSerializer = {
  parse(json: any, path = "$"): SftpExposureChangedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["actor", "exposure", "organization_id", "zones"]),
      actor: decodeString(json["actor"], path, "actor"),
      exposure: SftpExposureSettingSerializer.parse(
        json["exposure"],
        decodePath(path, "exposure")
      ),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      zones: decodeList(json["zones"], path, "zones", (item: any, p: string, i: number) =>
        SftpZoneExposureChangeSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: SftpExposureChangedLog): any {
    return {
      ...extraProperties(value, ["actor", "exposure", "organizationId", "zones"]),
      actor: value.actor,
      exposure: SftpExposureSettingSerializer.serialize(value.exposure),
      organization_id: value.organizationId,
      zones: value.zones.map((item: any) =>
        SftpZoneExposureChangeSerializer.serialize(item)
      ),
    };
  },
};
