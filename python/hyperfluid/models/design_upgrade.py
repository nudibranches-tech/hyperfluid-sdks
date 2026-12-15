# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .change_ref import ChangeRef


@dataclasses.dataclass(kw_only=True)
class DesignUpgrade(BaseModel):
    """The draft chore Change "Preview upgrade" opened, and the run of its one Task."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    change: ChangeRef

    from_: str

    run_id: UUID

    to: str
