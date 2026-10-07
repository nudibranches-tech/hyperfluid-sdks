# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .ref_status import RefStatus


@dataclasses.dataclass(kw_only=True)
class UpdateRefRequest(BaseModel):
    """The `UpdateRefRequest` object."""

    attempts: int

    key: str

    pipeline_checksum: str

    pipeline_id: UUID

    status: RefStatus

    error_message: str | None | Unset = UNSET

    labels: list[str] | None = None

    locked_at: datetime | None | Unset = UNSET

    locked_by: UUID | None | Unset = UNSET
    """Lock-ownership guard: when set, the update only applies if the ref is
    still locked by this run. Protects against a run whose refs were
    reclaimed (dangling-lock janitor) clobbering the state written by the
    run that re-claimed them. When `None` the update is unconditional
    (console/manual actions)."""
