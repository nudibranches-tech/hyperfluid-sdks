// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VolumeDefaultLevel,
  VolumeDefaultLevelSerializer,
} from "./volumeDefaultLevel.js";
/** The backend a volume of the product lands on when the request names none. */
export interface VolumeBackendDefault {
  backend: string;
  level: VolumeDefaultLevel | (string & {});
}

/** Converts `VolumeBackendDefault` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeBackendDefaultSerializer = {
  parse(json: any, path = "$"): VolumeBackendDefault {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["backend", "level"]),
      backend: decodeString(json["backend"], path, "backend"),
      level: VolumeDefaultLevelSerializer.parse(json["level"], decodePath(path, "level")),
    };
  },

  serialize(value: VolumeBackendDefault): any {
    return {
      ...extraProperties(value, ["backend", "level"]),
      backend: value.backend,
      level: VolumeDefaultLevelSerializer.serialize(value.level),
    };
  },
};
