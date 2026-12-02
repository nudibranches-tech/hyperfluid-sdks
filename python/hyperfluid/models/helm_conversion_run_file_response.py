# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class HelmConversionRunFileResponse(BaseModel):
    """The `HelmConversionRunFileResponse` object."""

    content: str

    path: str

    sha256: str
