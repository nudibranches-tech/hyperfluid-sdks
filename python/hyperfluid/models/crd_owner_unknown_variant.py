# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CrdOwnerUnknownVariant(BaseModel):
    """No ownership markers at all — legacy CRD or created by a tool we
    don't recognize."""

    kind: t.Literal["unknown"] = "unknown"
