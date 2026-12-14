# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CapabilityView(BaseModel):
    """A capability: the folder of `specs/` that holds a product's, or a part's, functional and technical files."""

    name: str

    part: str | None = None
    """The part its files describe; absent for the product itself."""

    spec_path: str | None = None

    technical_path: str | None = None

    title: str | None = None
    """The feature's title, from its document (`# <title>`); absent when the document has none."""
