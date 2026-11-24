// this file is @generated
import { decodeString } from "../decode.js";

export const RedTeamScmProvider = {
  Github: "github",
  Gitlab: "gitlab",
  Forgejo: "forgejo",
} as const;
export type RedTeamScmProvider =
  (typeof RedTeamScmProvider)[keyof typeof RedTeamScmProvider];

/** Converts `RedTeamScmProvider` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamScmProviderSerializer = {
  parse(json: any, path = "$"): RedTeamScmProvider {
    return decodeString(json, path) as RedTeamScmProvider;
  },

  serialize(value: RedTeamScmProvider | (string & {})): any {
    return value;
  },
};
