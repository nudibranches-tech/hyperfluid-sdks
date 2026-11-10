// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type VolumeAccessMode, VolumeAccessModeSerializer } from "./volumeAccessMode.js";
import { type VolumeMode, VolumeModeSerializer } from "./volumeMode.js";
/** One backend a tenant may pick. */
export interface VolumeBackendView {
  accessModes: (VolumeAccessMode | (string & {}))[];
  /** Written by the platform administrator, shown as is. */
  description?: string | null | undefined;
  displayName: string;
  /**
   * The organization's harbors (slugs) the grant restricts the backend
   * to; `null` means every harbor.
   */
  harbors?: string[] | null | undefined;
  id: string;
  /** The backend is the `default` below. */
  isDefault: boolean;
  /**
   * The operator declared the backend `Ready`. A backend that is not is
   * listed, but a create naming it is refused.
   */
  ready: boolean;
  volumeModes: (VolumeMode | (string & {}))[];
}

/** Converts `VolumeBackendView` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeBackendViewSerializer = {
  parse(json: any, path = "$"): VolumeBackendView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access_modes",
        "description",
        "display_name",
        "harbors",
        "id",
        "is_default",
        "ready",
        "volume_modes",
      ]),
      accessModes: decodeList(
        json["access_modes"],
        path,
        "access_modes",
        (item: any, p: string, i: number) =>
          VolumeAccessModeSerializer.parse(item, decodePath(p, i))
      ),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName: decodeString(json["display_name"], path, "display_name"),
      harbors:
        json["harbors"] != null
          ? decodeList(
              json["harbors"],
              path,
              "harbors",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["harbors"],
      id: decodeString(json["id"], path, "id"),
      isDefault: decodeBoolean(json["is_default"], path, "is_default"),
      ready: decodeBoolean(json["ready"], path, "ready"),
      volumeModes: decodeList(
        json["volume_modes"],
        path,
        "volume_modes",
        (item: any, p: string, i: number) =>
          VolumeModeSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: VolumeBackendView): any {
    return {
      ...extraProperties(value, [
        "accessModes",
        "description",
        "displayName",
        "harbors",
        "id",
        "isDefault",
        "ready",
        "volumeModes",
      ]),
      access_modes: value.accessModes.map((item: any) =>
        VolumeAccessModeSerializer.serialize(item)
      ),
      description: value.description,
      display_name: value.displayName,
      harbors: value.harbors,
      id: value.id,
      is_default: value.isDefault,
      ready: value.ready,
      volume_modes: value.volumeModes.map((item: any) =>
        VolumeModeSerializer.serialize(item)
      ),
    };
  },
};
