# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .check_result import CheckResult


@dataclasses.dataclass(kw_only=True)
class CheckRun(BaseModel):
    """The results of one run on Preview, bound to the release it ran against."""

    content_hash: str

    ran_at: datetime

    ran_by: UUID

    release_id: UUID

    results: list[CheckResult]
