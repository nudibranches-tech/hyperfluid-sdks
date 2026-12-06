# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .budget_window import BudgetWindow, BudgetWindowLiteral


@dataclasses.dataclass(kw_only=True)
class SelfLimitInput(BaseModel):
    """One self-limit the organization sets on itself."""

    budget_window: BudgetWindow | BudgetWindowLiteral

    limit_tokens: int
    """Counted tokens, positive."""

    scope: str
    """`organization` | `environment` | `environment_model` | `model` |
    `api_key`. Never `contract`."""

    api_key_id: UUID | None | Unset = UNSET
    """An `api_key` limit: the key."""

    harbor_id: UUID | None | Unset = UNSET
    """An `environment` or `environment_model` limit; absent there it is the
    `unassigned` environment. Absent on every other scope."""

    model: str | None | Unset = UNSET
    """A `model` or `environment_model` limit: the model's name."""


class _SelfLimitInputParamRequired(t.TypedDict):
    budget_window: BudgetWindow | BudgetWindowLiteral

    limit_tokens: int
    """Counted tokens, positive."""

    scope: str
    """`organization` | `environment` | `environment_model` | `model` |
    `api_key`. Never `contract`."""


class SelfLimitInputParam(_SelfLimitInputParamRequired, total=False):
    """The JSON of :class:`SelfLimitInput` as a dict, keyed by its JSON names: methods take either."""

    api_key_id: UUID | None
    """An `api_key` limit: the key."""

    harbor_id: UUID | None
    """An `environment` or `environment_model` limit; absent there it is the
    `unassigned` environment. Absent on every other scope."""

    model: str | None
    """A `model` or `environment_model` limit: the model's name."""
