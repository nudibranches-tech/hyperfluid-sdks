# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ManifestsAppliedLog(BaseModel):
    """Audit payload for `manifests/apply`: where, how many documents ended
    each way. The documents themselves are never recorded."""

    created: int

    dry_run: bool
    """True when nothing was created, whatever the documents were."""

    exists: int

    harbor_id: UUID

    harbor_slug: str

    refused: int

    would_create: int
