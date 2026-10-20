// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Image a Git source resolved, after merging the file's `[defaults.image]`. */
export interface ResolvedImage {
  digest?: string | null | undefined;
  /** Secret Manager name of the `oci_registry_config` secret to pull with. */
  pullSecret?: string | null | undefined;
  repository: string;
  tag?: string | null | undefined;
}

/** Converts `ResolvedImage` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResolvedImageSerializer = {
  parse(json: any, path = "$"): ResolvedImage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["digest", "pullSecret", "repository", "tag"]),
      digest:
        json["digest"] != null
          ? decodeString(json["digest"], path, "digest")
          : json["digest"],
      pullSecret:
        json["pullSecret"] != null
          ? decodeString(json["pullSecret"], path, "pullSecret")
          : json["pullSecret"],
      repository: decodeString(json["repository"], path, "repository"),
      tag: json["tag"] != null ? decodeString(json["tag"], path, "tag") : json["tag"],
    };
  },

  serialize(value: ResolvedImage): any {
    return {
      ...extraProperties(value, ["digest", "pullSecret", "repository", "tag"]),
      digest: value.digest,
      pullSecret: value.pullSecret,
      repository: value.repository,
      tag: value.tag,
    };
  },
};
