# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TestImapConnectionResponse(BaseModel):
    """The `TestImapConnectionResponse` object."""

    message: str

    success: bool
