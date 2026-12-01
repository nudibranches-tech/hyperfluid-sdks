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
      ...extraProperties(json, ["base_ref", "credential", "name", "provider", "url"]),
      baseRef:
        json["base_ref"] != null
          ? decodeString(json["base_ref"], path, "base_ref")
          : json["base_ref"],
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
      ...extraProperties(value, ["baseRef", "credential", "name", "provider", "url"]),
      base_ref: value.baseRef,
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
