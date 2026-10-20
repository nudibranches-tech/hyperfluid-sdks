// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type GitImageSource, GitImageSourceSerializer } from "./gitImageSource.js";

export interface PreviewImageSourceRequest {
  /**
   * Name of the app being created: the container key when
   * `source.container` is not set.
   */
  appName?: string | null | undefined;
  source: GitImageSource;
}

/** Converts `PreviewImageSourceRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PreviewImageSourceRequestSerializer = {
  parse(json: any, path = "$"): PreviewImageSourceRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["app_name", "source"]),
      appName:
        json["app_name"] != null
          ? decodeString(json["app_name"], path, "app_name")
          : json["app_name"],
      source: GitImageSourceSerializer.parse(json["source"], decodePath(path, "source")),
    };
  },

  serialize(value: PreviewImageSourceRequest): any {
    return {
      ...extraProperties(value, ["appName", "source"]),
      app_name: value.appName,
      source: GitImageSourceSerializer.serialize(value.source),
    };
  },
};
