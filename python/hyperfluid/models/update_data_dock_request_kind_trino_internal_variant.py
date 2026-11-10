# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .trino_internal_config import TrinoInternalConfig, TrinoInternalConfigParam


@dataclasses.dataclass(kw_only=True)
class UpdateDataDockRequestKindTrinoInternalVariant(BaseModel):
    """The `UpdateDataDockRequestKindTrinoInternalVariant` object."""

    content: TrinoInternalConfig | TrinoInternalConfigParam

    type: t.Literal["TrinoInternal"] = "TrinoInternal"


class UpdateDataDockRequestKindTrinoInternalVariantParam(t.TypedDict):
    """The JSON of :class:`UpdateDataDockRequestKindTrinoInternalVariant` as a dict, keyed by its JSON names: methods take either."""

    content: TrinoInternalConfig | TrinoInternalConfigParam

    type: t.Literal["TrinoInternal"]
