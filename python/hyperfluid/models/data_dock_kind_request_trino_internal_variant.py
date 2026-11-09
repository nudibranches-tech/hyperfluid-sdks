# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .trino_internal_config import TrinoInternalConfig, TrinoInternalConfigParam


@dataclasses.dataclass(kw_only=True)
class DataDockKindRequestTrinoInternalVariant(BaseModel):
    """The `DataDockKindRequestTrinoInternalVariant` object."""

    content: TrinoInternalConfig | TrinoInternalConfigParam

    type: t.Literal["TrinoInternal"] = "TrinoInternal"


class DataDockKindRequestTrinoInternalVariantParam(t.TypedDict):
    """The JSON of :class:`DataDockKindRequestTrinoInternalVariant` as a dict, keyed by its JSON names: methods take either."""

    content: TrinoInternalConfig | TrinoInternalConfigParam

    type: t.Literal["TrinoInternal"]
