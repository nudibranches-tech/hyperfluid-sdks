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
class CountRefRequest(BaseModel):
    """The `CountRefRequest` object."""

    key: str | None | Unset = UNSET

    locked: bool | None | Unset = UNSET

    pipeline_id: UUID | None | Unset = UNSET

    status: RefStatus | None | Unset = UNSET

    updated_at_after: datetime | None | Unset = UNSET

    updated_at_before: datetime | None | Unset = UNSET
