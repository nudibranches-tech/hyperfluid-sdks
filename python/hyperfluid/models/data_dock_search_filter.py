# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .data_dock_search_filter_operator import (
        DataDockSearchFilterOperator,
        DataDockSearchFilterOperatorLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class DataDockSearchFilter(BaseModel):
    """A condition on one column that a result must meet, besides matching the
    query. The column does not have to be one of `columns`."""

    column: str
    """Name of a column of the searched table."""

    operator: DataDockSearchFilterOperator | DataDockSearchFilterOperatorLiteral

    value: str


class DataDockSearchFilterParam(t.TypedDict):
    """The JSON of :class:`DataDockSearchFilter` as a dict, keyed by its JSON names: methods take either."""

    column: str
    """Name of a column of the searched table."""

    operator: DataDockSearchFilterOperator | DataDockSearchFilterOperatorLiteral

    value: str
