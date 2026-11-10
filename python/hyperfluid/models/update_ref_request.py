# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .ref_status import RefStatus, RefStatusLiteral


@dataclasses.dataclass(kw_only=True)
class UpdateRefRequest(BaseModel):
    """The `UpdateRefRequest` object."""

    attempts: int

    key: str

    pipeline_checksum: str

    pipeline_id: UUID

    status: RefStatus | RefStatusLiteral

    error_message: str | None | Unset = UNSET

    labels: list[str] | None = None

    locked_at: datetime | None | Unset = UNSET

    locked_by: UUID | None | Unset = UNSET
    """Lock-ownership guard: when set, the update only applies if the ref is
    still locked by this run. Protects against a run whose refs were
    reclaimed (dangling-lock janitor) clobbering the state written by the
    run that re-claimed them. When `None` the update is unconditional
    (console/manual actions)."""


class _UpdateRefRequestParamRequired(t.TypedDict):
    attempts: int

    key: str

    pipeline_checksum: str

    pipeline_id: UUID

    status: RefStatus | RefStatusLiteral


class UpdateRefRequestParam(_UpdateRefRequestParamRequired, total=False):
    """The JSON of :class:`UpdateRefRequest` as a dict, keyed by its JSON names: methods take either."""

    error_message: str | None

    labels: list[str]

    locked_at: datetime | None

    locked_by: UUID | None
    """Lock-ownership guard: when set, the update only applies if the ref is
    still locked by this run. Protects against a run whose refs were
    reclaimed (dangling-lock janitor) clobbering the state written by the
    run that re-claimed them. When `None` the update is unconditional
    (console/manual actions)."""
