// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type CodeRepositoryProviderDto,
  CodeRepositoryProviderDtoSerializer,
} from "./codeRepositoryProviderDto.js";
import { type CodeSecretRefDto, CodeSecretRefDtoSerializer } from "./codeSecretRefDto.js";
/** One repository of a session, cloned into `/workspace/<name>`. */
export interface CodeRepositoryDto {
  baseRef?: string | null | undefined;
  /** The working branch; absent until the operator generated it. */
  branch?: string | null | undefined;
  /** The sandbox reported the clone on its working branch. */
  cloned: boolean;
  credential?: CodeSecretRefDto | null | undefined;
  /** The clone directory and the key of the per-repository routes. */
  name: string;
  provider: CodeRepositoryProviderDto | (string & {});
  /** Its title, when the agent or the console recorded one. */
  pullRequestTitle?: string | null | undefined;
  /** The last pull request opened from its working branch. */
  pullRequestUrl?: string | null | undefined;
  url: string;
}

/** Converts `CodeRepositoryDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeRepositoryDtoSerializer = {
  parse(json: any, path = "$"): CodeRepositoryDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "base_ref",
        "branch",
        "cloned",
        "credential",
        "name",
        "provider",
        "pull_request_title",
        "pull_request_url",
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
      cloned: decodeBoolean(json["cloned"], path, "cloned"),
      credential:
        json["credential"] != null
          ? CodeSecretRefDtoSerializer.parse(
              json["credential"],
              decodePath(path, "credential")
            )
          : json["credential"],
      name: decodeString(json["name"], path, "name"),
      provider: CodeRepositoryProviderDtoSerializer.parse(
        json["provider"],
        decodePath(path, "provider")
      ),
      pullRequestTitle:
        json["pull_request_title"] != null
          ? decodeString(json["pull_request_title"], path, "pull_request_title")
          : json["pull_request_title"],
      pullRequestUrl:
        json["pull_request_url"] != null
          ? decodeString(json["pull_request_url"], path, "pull_request_url")
          : json["pull_request_url"],
      url: decodeString(json["url"], path, "url"),
    };
  },

  serialize(value: CodeRepositoryDto): any {
    return {
      ...extraProperties(value, [
        "baseRef",
        "branch",
        "cloned",
        "credential",
        "name",
        "provider",
        "pullRequestTitle",
        "pullRequestUrl",
        "url",
      ]),
      base_ref: value.baseRef,
      branch: value.branch,
      cloned: value.cloned,
      credential:
        value.credential != null
          ? CodeSecretRefDtoSerializer.serialize(value.credential)
          : value.credential,
      name: value.name,
      provider: CodeRepositoryProviderDtoSerializer.serialize(value.provider),
      pull_request_title: value.pullRequestTitle,
      pull_request_url: value.pullRequestUrl,
      url: value.url,
    };
  },
};
