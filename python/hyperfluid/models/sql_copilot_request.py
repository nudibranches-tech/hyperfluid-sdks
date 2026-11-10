# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .sql_copilot_repair_context import (
        SqlCopilotRepairContext,
        SqlCopilotRepairContextParam,
    )


@dataclasses.dataclass(kw_only=True)
class SqlCopilotRequest(BaseModel):
    """The `SqlCopilotRequest` object."""

    data_dock_id: UUID
    """Data Dock whose schema grounds the generation."""

    model: str | None | Unset = UNSET
    """Model override; defaults to the platform's generation model."""

    prompt: str | None = None
    """The user's natural-language ask ("insert a daily rollup of order
    totals into a new table"). May be empty when `repair` drives the
    request."""

    repair: SqlCopilotRepairContext | SqlCopilotRepairContextParam | None | Unset = (
        UNSET
    )


class _SqlCopilotRequestParamRequired(t.TypedDict):
    data_dock_id: UUID
    """Data Dock whose schema grounds the generation."""


class SqlCopilotRequestParam(_SqlCopilotRequestParamRequired, total=False):
    """The JSON of :class:`SqlCopilotRequest` as a dict, keyed by its JSON names: methods take either."""

    model: str | None
    """Model override; defaults to the platform's generation model."""

    prompt: str
    """The user's natural-language ask ("insert a daily rollup of order
    totals into a new table"). May be empty when `repair` drives the
    request."""

    repair: SqlCopilotRepairContext | SqlCopilotRepairContextParam | None
