# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CrdOwnerUiVariant(BaseModel):
    """Stamped with `source=ui`. Deleting from the UI is the normal path."""

    kind: t.Literal["ui"] = "ui"
