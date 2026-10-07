// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Any ArgoCD/Flux/Helm marker detected. Deleting here is almost
 * always pointless — the GitOps reconciler will recreate the CRD
 * on its next sync.
 */
export interface CrdOwnerGitopsVariant {
  kind: "gitops";
  /**
   * Best-effort app / release identifier (ArgoCD app name, Helm
   * release name, Flux kustomization). `None` if the marker is a
   * bare `managed-by` label without a qualifying annotation.
   */
  reference?: string | null | undefined;
  tool: string;
}

/** Converts `CrdOwnerGitopsVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CrdOwnerGitopsVariantSerializer = {
  parse(json: any): CrdOwnerGitopsVariant {
    return {
      ...extraProperties(json, ["kind", "reference", "tool"]),
      kind: json["kind"] ?? "gitops",
      reference: json["reference"],
      tool: json["tool"],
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
