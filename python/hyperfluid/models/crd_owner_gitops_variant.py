# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CrdOwnerGitopsVariant(BaseModel):
    """Any ArgoCD/Flux/Helm marker detected. Deleting here is almost
    always pointless — the GitOps reconciler will recreate the CRD
    on its next sync."""

    kind: t.Literal["gitops"] = "gitops"

    tool: str

    reference: str | None = None
    """Best-effort app / release identifier (ArgoCD app name, Helm
    release name, Flux kustomization). `None` if the marker is a
    bare `managed-by` label without a qualifying annotation."""
