# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ExecuteFlinkSqlStatementRequest(BaseModel):
    """The `ExecuteFlinkSqlStatementRequest` object."""

    statement: str
    """One SQL statement, at most 64 KiB."""


class ExecuteFlinkSqlStatementRequestParam(t.TypedDict):
    """The JSON of :class:`ExecuteFlinkSqlStatementRequest` as a dict, keyed by its JSON names: methods take either."""

    statement: str
    """One SQL statement, at most 64 KiB."""
