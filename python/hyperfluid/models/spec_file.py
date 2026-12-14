# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .layer import Layer


@dataclasses.dataclass(kw_only=True)
class SpecFile(BaseModel):
    """A file of the Spec as the repository holds it."""

    content: str

    path: str

    layer: Layer | None = None
