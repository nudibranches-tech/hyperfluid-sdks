# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_operation_phase import ArgocdOperationPhase


@dataclasses.dataclass(kw_only=True)
class ArgocdOperationInfo(BaseModel):
    """The `ArgocdOperationInfo` object."""

    phase: ArgocdOperationPhase

    finished_at: datetime | None = None

    message: str | None = None
    """Argo CD's text, sanitized."""

    resources_done: int | None = None

    resources_total: int | None = None

    revision: str | None = None

    started_at: datetime | None = None
