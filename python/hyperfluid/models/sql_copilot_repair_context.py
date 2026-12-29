# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SqlCopilotRepairContext(BaseModel):
    """A SQL statement that failed and why, for the copilot to explain and fix
    instead of starting over."""

    error: str
    """The engine's error. Only its beginning is given to the model."""

    sql: str
    """The statement that failed, at most 6000 characters."""


class SqlCopilotRepairContextParam(t.TypedDict):
    """The JSON of :class:`SqlCopilotRepairContext` as a dict, keyed by its JSON names: methods take either."""

    error: str
    """The engine's error. Only its beginning is given to the model."""

    sql: str
    """The statement that failed, at most 6000 characters."""
