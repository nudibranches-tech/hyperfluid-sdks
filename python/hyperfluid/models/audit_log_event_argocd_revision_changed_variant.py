# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_revision_changed_log import ArgocdRevisionChangedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventArgocdRevisionChangedVariant(BaseModel):
    """A member changed the revision an Argo CD application tracks."""

    data: ArgocdRevisionChangedLog

    type: t.Literal["argocd_revision_changed"] = "argocd_revision_changed"
