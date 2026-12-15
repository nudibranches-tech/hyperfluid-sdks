# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .build_test_state import BuildTestState


@dataclasses.dataclass(kw_only=True)
class ScreenTest(BaseModel):
    """The generated test of a screen-state in the Build (`test_s1_default`)."""

    build_id: UUID

    name: str

    state: BuildTestState
