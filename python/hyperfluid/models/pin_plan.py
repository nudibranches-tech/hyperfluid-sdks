# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .data_note import DataNote
    from .release_summary import ReleaseSummary


@dataclasses.dataclass(kw_only=True)
class PinPlan(BaseModel):
    """The `PinPlan` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    notes: list[DataNote]

    to: ReleaseSummary

    from_: ReleaseSummary | None = None
