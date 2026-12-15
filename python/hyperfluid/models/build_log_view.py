# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .log_section import LogSection


@dataclasses.dataclass(kw_only=True)
class BuildLogView(BaseModel):
    """A slice of a Build's kept log, by line."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    build_id: UUID

    from_: int
    """The first line given (from 1)."""

    lines: list[str]

    sections: list[LogSection]

    to: int
    """The last line given; `from - 1` when none is."""

    total: int
    """How many lines the log has."""
