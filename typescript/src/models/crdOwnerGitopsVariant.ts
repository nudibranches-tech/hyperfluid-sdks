// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Any ArgoCD/Flux/Helm marker detected. Deleting it here is almost always pointless: the
 * GitOps tool creates it again at its next sync.
 */
export interface CrdOwnerGitopsVariant {
  kind: "gitops";
  /**
   * Best-effort app / release identifier (ArgoCD app name, Helm
   * release name, Flux kustomization). Absent if the marker is a
   * bare `managed-by` label without a qualifying annotation.
   */
  reference?: string | null | undefined;
  tool: string;
}

/** Converts `CrdOwnerGitopsVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CrdOwnerGitopsVariantSerializer = {
  parse(json: any, path = "$"): CrdOwnerGitopsVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "reference", "tool"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "gitops")
          : "gitops",
      reference:
        json["reference"] != null
          ? decodeString(json["reference"], path, "reference")
          : json["reference"],
      tool: decodeString(json["tool"], path, "tool"),
    };
  },

  serialize(value: CrdOwnerGitopsVariant): any {
    return {
      ...extraProperties(value, ["kind", "reference", "tool"]),
      kind: value.kind ?? "gitops",
      reference: value.reference,
      tool: value.tool,
    };
  },
};
