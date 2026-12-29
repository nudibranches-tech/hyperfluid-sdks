# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .flink_savepoint_format_dto import (
        FlinkSavepointFormatDto,
        FlinkSavepointFormatDtoLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class TriggerFlinkHfSavepointRequest(BaseModel):
    """The `TriggerFlinkHfSavepointRequest` object."""

    format: FlinkSavepointFormatDto | FlinkSavepointFormatDtoLiteral | None | Unset = (
        UNSET
    )

    name: str | None | Unset = UNSET
    """A label for the savepoint, at most 63 characters."""


class TriggerFlinkHfSavepointRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`TriggerFlinkHfSavepointRequest` as a dict, keyed by its JSON names: methods take either."""

    format: FlinkSavepointFormatDto | FlinkSavepointFormatDtoLiteral | None

    name: str | None
    """A label for the savepoint, at most 63 characters."""
