# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FileMountSourceResponseInlineVariant(BaseModel):
    """Content is stored inline in the spec."""

    content: str
    """Literal file content. Empty string is valid (e.g. an intentionally
    empty config file)."""

    type: t.Literal["Inline"] = "Inline"
