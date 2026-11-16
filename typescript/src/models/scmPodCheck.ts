// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import { type ScmPodRepoCheck, ScmPodRepoCheckSerializer } from "./scmPodRepoCheck.js";
import { type ScmPodState, ScmPodStateSerializer } from "./scmPodState.js";

export interface ScmPodCheck {
  /** The image has the `gh`/`glab` shim that re-reads the token file. */
  imageHasTokenShim: boolean;
  repositories: ScmPodRepoCheck[];
  state: ScmPodState | (string & {});
  /**
   * Whether the token in the pod is the stored one. `None` for a minted
   * token, or when the pod could not say.
   */
  tokenCurrent?: boolean | null | undefined;
}

/** Converts `ScmPodCheck` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScmPodCheckSerializer = {
  parse(json: any, path = "$"): ScmPodCheck {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "image_has_token_shim",
        "repositories",
        "state",
        "token_current",
      ]),
      imageHasTokenShim: decodeBoolean(
        json["image_has_token_shim"],
        path,
        "image_has_token_shim"
      ),
      repositories: decodeList(
        json["repositories"],
        path,
        "repositories",
        (item: any, p: string, i: number) =>
          ScmPodRepoCheckSerializer.parse(item, decodePath(p, i))
      ),
      state: ScmPodStateSerializer.parse(json["state"], decodePath(path, "state")),
      tokenCurrent:
        json["token_current"] != null
          ? decodeBoolean(json["token_current"], path, "token_current")
          : json["token_current"],
    };
  },

  serialize(value: ScmPodCheck): any {
    return {
      ...extraProperties(value, [
        "imageHasTokenShim",
        "repositories",
        "state",
        "tokenCurrent",
      ]),
      image_has_token_shim: value.imageHasTokenShim,
      repositories: value.repositories.map((item: any) =>
        ScmPodRepoCheckSerializer.serialize(item)
      ),
      state: ScmPodStateSerializer.serialize(value.state),
      token_current: value.tokenCurrent,
    };
  },
};
