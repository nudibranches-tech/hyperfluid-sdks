# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_open_record_kind import ArgocdOpenRecordKind


@dataclasses.dataclass(kw_only=True)
class ArgocdOpenRecord(BaseModel):
    """A pause or a revision override Hyperfluid still holds open."""

    argo_instance: str

    at: datetime

    by_name: str

    harbor_id: UUID

    kind: ArgocdOpenRecordKind
