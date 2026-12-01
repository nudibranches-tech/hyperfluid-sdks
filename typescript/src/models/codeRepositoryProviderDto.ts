// this file is @generated
import { decodeString } from "../decode.js";

export const CodeRepositoryProviderDto = {
  Github: "github",
  Gitlab: "gitlab",
  Forgejo: "forgejo",
} as const;
export type CodeRepositoryProviderDto =
  (typeof CodeRepositoryProviderDto)[keyof typeof CodeRepositoryProviderDto];

/** Converts `CodeRepositoryProviderDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeRepositoryProviderDtoSerializer = {
  parse(json: any, path = "$"): CodeRepositoryProviderDto {
    return decodeString(json, path) as CodeRepositoryProviderDto;
  },

  serialize(value: CodeRepositoryProviderDto | (string & {})): any {
    return value;
  },
};
