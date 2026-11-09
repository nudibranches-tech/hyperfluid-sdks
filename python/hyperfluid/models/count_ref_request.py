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
class CountRefRequest(BaseModel):
    """The `CountRefRequest` object."""

    key: str | None | Unset = UNSET

    locked: bool | None | Unset = UNSET

    pipeline_id: UUID | None | Unset = UNSET

    status: RefStatus | RefStatusLiteral | None | Unset = UNSET

    updated_at_after: datetime | None | Unset = UNSET

    updated_at_before: datetime | None | Unset = UNSET


class CountRefRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`CountRefRequest` as a dict, keyed by its JSON names: methods take either."""

    key: str | None

    locked: bool | None

    pipeline_id: UUID | None

    status: RefStatus | RefStatusLiteral | None

    updated_at_after: datetime | None

    updated_at_before: datetime | None
