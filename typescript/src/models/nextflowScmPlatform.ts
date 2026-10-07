// this file is @generated
/**
 * Git hosting platforms Nextflow's SCM file knows. Serialised lowercase,
 * which is also the spelling Nextflow expects in `platform = '…'`.
 */
export const NextflowScmPlatform = {
  Github: "github",
  Gitlab: "gitlab",
  Gitea: "gitea",
  Bitbucket: "bitbucket",
} as const;
export type NextflowScmPlatform =
  | (typeof NextflowScmPlatform)[keyof typeof NextflowScmPlatform]
  | (string & {});

/** Converts `NextflowScmPlatform` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextflowScmPlatformSerializer = {
  parse(json: any): NextflowScmPlatform {
    return json;
  },

  serialize(value: NextflowScmPlatform): any {
    return value;
  },
};
