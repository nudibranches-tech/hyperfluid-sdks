# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArchiveDownloadResponse(BaseModel):
    """The `ArchiveDownloadResponse` object."""

    expires_in_seconds: int

    url: str
