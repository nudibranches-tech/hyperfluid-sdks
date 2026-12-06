# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class NextActionKeepDiggingVariant(BaseModel):
    """The `NextActionKeepDiggingVariant` object."""

    kind: t.Literal["keep_digging"] = "keep_digging"
