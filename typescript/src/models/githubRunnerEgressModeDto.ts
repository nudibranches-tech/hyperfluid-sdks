// this file is @generated
import { decodeString } from "../decode.js";
/**
 * How the pool's `CiliumNetworkPolicy` treats egress the built-in preset and
 * the allow-list do not cover.
 */
export const GithubRunnerEgressModeDto = {
  Allowlist: "allowlist",
  Unrestricted: "unrestricted",
} as const;
export type GithubRunnerEgressModeDto =
  (typeof GithubRunnerEgressModeDto)[keyof typeof GithubRunnerEgressModeDto];

/** Converts `GithubRunnerEgressModeDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const GithubRunnerEgressModeDtoSerializer = {
  parse(json: any, path = "$"): GithubRunnerEgressModeDto {
    return decodeString(json, path) as GithubRunnerEgressModeDto;
  },

  serialize(value: GithubRunnerEgressModeDto | (string & {})): any {
    return value;
  },
};
