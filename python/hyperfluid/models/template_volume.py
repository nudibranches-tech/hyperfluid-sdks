# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TemplateVolume(BaseModel):
    """The `TemplateVolume` object."""

    mount: str
    """Where the part sees it, "/data"."""

    name: str

    size: str
    """"1Gi"."""
