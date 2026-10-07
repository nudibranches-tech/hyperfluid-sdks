// this file is @generated
import { extraProperties } from "../json.js";
/** A repository the user can pick to clone into a dev-workstation. */
export interface ScmRepository {
  /**
   * HTTPS clone URL, ready to use as the workstation's `repo_url`. Built
   * server-side from an origin the console validated — github.com for a
   * GitHub credential, the credential's own instance for GitLab — because a
   * self-managed GitLab is only knowable from the credential, and because
   * this string decides what a workstation fetches and offers its token to.
   */
  cloneUrl: string;
  /** Default branch — pre-fills the branch picker as a sensible starting point. */
  defaultBranch: string;
  /** Short description for the picker subtitle, if the SCM has one. */
  description?: string | null | undefined;
  /**
   * Canonical path identifier: `owner/name` on GitHub, and the full
   * `group/subgroup/project` path on GitLab, where namespaces nest. Pass it
   * back verbatim as the `repo` parameter of the branches endpoint.
   */
  fullName: string;
  /**
   * Browsable URL on the forge the credential points at, behind the picker's
   * open-in-a-new-tab link.
   */
  htmlUrl: string;
  private: boolean;
  /**
   * ISO-8601 timestamp of the last push, used to sort and label the picker
   * rows ("Updated 3 days ago").
   */
  updatedAt: string;
}

/** Converts `ScmRepository` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScmRepositorySerializer = {
  parse(json: any): ScmRepository {
    return {
      ...extraProperties(json, [
        "clone_url",
        "default_branch",
        "description",
        "full_name",
        "html_url",
        "private",
        "updated_at",
      ]),
      cloneUrl: json["clone_url"],
      defaultBranch: json["default_branch"],
      description: json["description"],
      fullName: json["full_name"],
      htmlUrl: json["html_url"],
      private: json["private"],
      updatedAt: json["updated_at"],
    };
  },

  serialize(value: ScmRepository): any {
    return {
      ...extraProperties(value, [
        "cloneUrl",
        "defaultBranch",
        "description",
        "fullName",
        "htmlUrl",
        "private",
        "updatedAt",
      ]),
      clone_url: value.cloneUrl,
      default_branch: value.defaultBranch,
      description: value.description,
      full_name: value.fullName,
      html_url: value.htmlUrl,
      private: value.private,
      updated_at: value.updatedAt,
    };
  },
};
