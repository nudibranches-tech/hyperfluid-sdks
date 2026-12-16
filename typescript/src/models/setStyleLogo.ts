// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type LogoMediaType, LogoMediaTypeSerializer } from "./logoMediaType.js";

export interface SetStyleLogo {
  dataBase64: string;
  mediaType: LogoMediaType;
  revision: number;
}

/** Converts `SetStyleLogo` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetStyleLogoSerializer = {
  parse(json: any, path = "$"): SetStyleLogo {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data_base64", "media_type", "revision"]),
      dataBase64: decodeString(json["data_base64"], path, "data_base64"),
      mediaType: LogoMediaTypeSerializer.parse(
        json["media_type"],
        decodePath(path, "media_type")
      ),
      revision: decodeInteger(json["revision"], path, "revision"),
    };
  },

  serialize(value: SetStyleLogo): any {
    return {
      ...extraProperties(value, ["dataBase64", "mediaType", "revision"]),
      data_base64: value.dataBase64,
      media_type: LogoMediaTypeSerializer.serialize(value.mediaType),
      revision: value.revision,
    };
  },
};
