# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SftpSourceCidrsChange(BaseModel):
    """An account's source restriction, before and after a change. `null` is no
    restriction, `[]` no source allowed."""

    current: list[str] | None = None

    previous: list[str] | None = None
