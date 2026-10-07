# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .ref_status import RefStatus


@dataclasses.dataclass(kw_only=True)
class CreateRefRequest(BaseModel):
    """The `CreateRefRequest` object."""

    key: str

    pipeline_checksum: str

    pipeline_id: UUID

    status: RefStatus | None | Unset = UNSET
