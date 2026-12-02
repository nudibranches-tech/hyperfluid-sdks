// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";
/** Turns auto-sync back on. */
export interface ArgocdResumeRequest {
  /**
   * Also put back the revision Hyperfluid replaced, in the same change.
   * Refused when Hyperfluid holds no revision change on the application, or
   * when the application tracks something Hyperfluid did not write.
   */
  restoreOriginalRevision?: boolean | undefined;
}

/** Converts `ArgocdResumeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdResumeRequestSerializer = {
  parse(json: any, path = "$"): ArgocdResumeRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["restore_original_revision"]),
      restoreOriginalRevision:
        json["restore_original_revision"] != null
          ? decodeBoolean(
              json["restore_original_revision"],
              path,
              "restore_original_revision"
            )
          : undefined,
    };
  },

  serialize(value: ArgocdResumeRequest): any {
    return {
      ...extraProperties(value, ["restoreOriginalRevision"]),
      restore_original_revision: value.restoreOriginalRevision,
    };
  },
};
