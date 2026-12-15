# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .build_test_state import BuildTestState


@dataclasses.dataclass(kw_only=True)
class ExampleTest(BaseModel):
    """The test of a Build that proves an Example."""

    build_id: UUID

    commit_sha: str

    name: str

    state: BuildTestState

    ran_at: datetime | None = None
