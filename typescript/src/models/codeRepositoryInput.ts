// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type CodeRepositoryProviderDto,
  CodeRepositoryProviderDtoSerializer,
} from "./codeRepositoryProviderDto.js";
import { type CodeSecretRefDto, CodeSecretRefDtoSerializer } from "./codeSecretRefDto.js";

export interface CodeRepositoryInput {
  /** Branch to start from; absent = the remote default. */
  baseRef?: string | null | undefined;
  /**
   * The working branch, created from `base_ref` when it does not exist
   * yet; absent = a branch the operator generates. A git ref: letters,
   * digits, `.`, `_`, `-` and `/`, at most 255 characters, not starting
   * with `-`, not holding `..`, not ending in `.lock` or `/`.
   */
  branch?: string | null | undefined;
  credential?: CodeSecretRefDto | null | undefined;
  /**
   * The clone directory, a DNS label unique in the session; absent =
   * derived from the URL's last segment.
   */
  name?: string | null | undefined;
  provider: CodeRepositoryProviderDto;
  url: string;
}

/** Converts `CodeRepositoryInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeRepositoryInputSerializer = {
  parse(json: any, path = "$"): CodeRepositoryInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "base_ref",
        "branch",
        "credential",
        "name",
        "provider",
        "url",
      ]),
      baseRef:
        json["base_ref"] != null
          ? decodeString(json["base_ref"], path, "base_ref")
          : json["base_ref"],
      branch:
        json["branch"] != null
          ? decodeString(json["branch"], path, "branch")
          : json["branch"],
      credential:
        json["credential"] != null
          ? CodeSecretRefDtoSerializer.parse(
              json["credential"],
              decodePath(path, "credential")
            )
          : json["credential"],
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      provider: CodeRepositoryProviderDtoSerializer.parse(
        json["provider"],
        decodePath(path, "provider")
      ),
      url: decodeString(json["url"], path, "url"),
    };
  },

  serialize(value: CodeRepositoryInput): any {
    return {
      ...extraProperties(value, [
        "baseRef",
        "branch",
        "credential",
        "name",
        "provider",
        "url",
      ]),
      base_ref: value.baseRef,
      branch: value.branch,
      credential:
        value.credential != null
          ? CodeSecretRefDtoSerializer.serialize(value.credential)
          : value.credential,
      name: value.name,
      provider: CodeRepositoryProviderDtoSerializer.serialize(value.provider),
      url: value.url,
    };
  },
};
