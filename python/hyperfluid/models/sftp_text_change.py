# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SftpTextChange(BaseModel):
    """A text field of an account (bucket, prefix), before and after a change."""

    current: str

    previous: str
