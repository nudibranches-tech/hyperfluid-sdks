# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .trino_internal_config_response import TrinoInternalConfigResponse


@dataclasses.dataclass(kw_only=True)
class DataDockKindExternalResponseTrinoInternalVariant(BaseModel):
    """The `DataDockKindExternalResponseTrinoInternalVariant` object."""

    content: TrinoInternalConfigResponse

    type: t.Literal["TrinoInternal"] = "TrinoInternal"
