# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OfferedModelView(BaseModel):
    """A model the organization's AI gateway offers this product."""

    id: str

    platform_hosted: bool

    purposes: list[str]
    """`chat`, `embeddings`, `ocr`, `vision`."""
