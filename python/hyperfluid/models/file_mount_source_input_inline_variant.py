# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FileMountSourceInputInlineVariant(BaseModel):
    """Literal bytes stored inline in the spec. Per-file cap 8 KiB; total
    cap across all file mounts on the app is 32 KiB."""

    content: str

    type: t.Literal["Inline"] = "Inline"
