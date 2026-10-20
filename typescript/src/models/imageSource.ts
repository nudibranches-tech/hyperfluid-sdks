// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type GitImageSource, GitImageSourceSerializer } from "./gitImageSource.js";
/**
 * Where a `ContainerApp`'s main image comes from when it is not set literally
 * in `spec.image`.
 */
export interface ImageSource {
  git: GitImageSource;
}

/** Converts `ImageSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImageSourceSerializer = {
  parse(json: any, path = "$"): ImageSource {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["git"]),
      git: GitImageSourceSerializer.parse(json["git"], decodePath(path, "git")),
    };
  },

  serialize(value: ImageSource): any {
    return {
      ...extraProperties(value, ["git"]),
      git: GitImageSourceSerializer.serialize(value.git),
    };
  },
};
