// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ResolutionSource, ResolutionSourceSerializer } from "./resolutionSource.js";
/** The backend a volume sits on, as a read DTO shows it. */
export interface EffectiveVolumeBackend {
  /** The backend's display name; its id when the backend no longer exists. */
  displayName: string;
  /** The backend id (`VolumeBackend` name). */
  id: string;
  /**
   * Under `Enforced`, the backend is no longer granted to this harbor (or
   * no longer exists): the volume keeps working, but no new volume may be
   * placed there.
   */
  revoked: boolean;
  source: ResolutionSource | (string & {});
}

/** Converts `EffectiveVolumeBackend` values from (`parse`) and to (`serialize`) their JSON form. */
export const EffectiveVolumeBackendSerializer = {
  parse(json: any, path = "$"): EffectiveVolumeBackend {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["display_name", "id", "revoked", "source"]),
      displayName: decodeString(json["display_name"], path, "display_name"),
      id: decodeString(json["id"], path, "id"),
      revoked: decodeBoolean(json["revoked"], path, "revoked"),
      source: ResolutionSourceSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
    };
  },

  serialize(value: EffectiveVolumeBackend): any {
    return {
      ...extraProperties(value, ["displayName", "id", "revoked", "source"]),
      display_name: value.displayName,
      id: value.id,
      revoked: value.revoked,
      source: ResolutionSourceSerializer.serialize(value.source),
    };
  },
};
