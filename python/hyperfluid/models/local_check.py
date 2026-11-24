# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .check_method import CheckMethod


@dataclasses.dataclass(kw_only=True)
class LocalCheck(BaseModel):
    """The `LocalCheck` object."""

    agent_id: str

    invariant: str

    method: CheckMethod

    result: str

    reviewed_paths: list[str]

    artifact: str | None = None
    """Always `null` in v1 (`method: "source"`); serialized as `null`."""
