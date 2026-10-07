// this file is @generated
/**
 * How the pool's `CiliumNetworkPolicy` treats egress the built-in preset and
 * the allow-list do not cover.
 */
export const GithubRunnerEgressModeDto = {
  Allowlist: "allowlist",
  Unrestricted: "unrestricted",
} as const;
export type GithubRunnerEgressModeDto =
  | (typeof GithubRunnerEgressModeDto)[keyof typeof GithubRunnerEgressModeDto]
  | (string & {});

/** Converts `GithubRunnerEgressModeDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const GithubRunnerEgressModeDtoSerializer = {
  parse(json: any): GithubRunnerEgressModeDto {
    return json;
  },

  serialize(value: GithubRunnerEgressModeDto): any {
    return value;
  },
};
