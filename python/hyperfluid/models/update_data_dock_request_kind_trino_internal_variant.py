# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .trino_internal_config import TrinoInternalConfig


@dataclasses.dataclass(kw_only=True)
class UpdateDataDockRequestKindTrinoInternalVariant(BaseModel):
    """The `UpdateDataDockRequestKindTrinoInternalVariant` object."""

    content: TrinoInternalConfig

    type: t.Literal["TrinoInternal"] = "TrinoInternal"
