# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_application_deleted_log import ArgocdApplicationDeletedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventArgocdApplicationDeletedVariant(BaseModel):
    """A member deleted an Argo CD application."""

    data: ArgocdApplicationDeletedLog

    type: t.Literal["argocd_application_deleted"] = "argocd_application_deleted"
