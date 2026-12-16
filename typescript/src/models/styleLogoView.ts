// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type LogoMediaType, LogoMediaTypeSerializer } from "./logoMediaType.js";
/** A logo as the console shows it: never the raw bytes, a `data:` URL built by the server. */
export interface StyleLogoView {
  bytes: number;
  dataUrl: string;
  mediaType: LogoMediaType | (string & {});
  sha256: string;
}

/** Converts `StyleLogoView` values from (`parse`) and to (`serialize`) their JSON form. */
export const StyleLogoViewSerializer = {
  parse(json: any, path = "$"): StyleLogoView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bytes", "data_url", "media_type", "sha256"]),
      bytes: decodeInteger(json["bytes"], path, "bytes"),
      dataUrl: decodeString(json["data_url"], path, "data_url"),
      mediaType: LogoMediaTypeSerializer.parse(
        json["media_type"],
        decodePath(path, "media_type")
      ),
      sha256: decodeString(json["sha256"], path, "sha256"),
    };
  },

  serialize(value: StyleLogoView): any {
    return {
      ...extraProperties(value, ["bytes", "dataUrl", "mediaType", "sha256"]),
      bytes: value.bytes,
      data_url: value.dataUrl,
      media_type: LogoMediaTypeSerializer.serialize(value.mediaType),
      sha256: value.sha256,
    };
  },
};
