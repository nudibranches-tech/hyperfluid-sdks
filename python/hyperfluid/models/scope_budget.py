# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .budget_window import BudgetWindow
    from .limit_source import LimitSource


@dataclasses.dataclass(kw_only=True)
class ScopeBudget(BaseModel):
    """One budget of one scope target in one window, with what has been counted."""

    budget_window: BudgetWindow

    scope: str
    """`api_key` | `user` | `service_account` | `environment_model` |
    `environment` | `model` | `organization` | `contract`."""

    used_consumed: int
    """Tokens actually consumed in this window."""

    used_counted: int
    """Tokens counted against the budget in this window (after the off-peak
    discount)."""

    api_key_id: UUID | None = None

    contract_limit_tokens: int | None = None
    """What the contract allows on this target (the plan, or a cap the
    platform set), when it sets something."""

    harbor_id: UUID | None = None
    """The environment of an `environment` or `environment_model` budget;
    absent there it is the `unassigned` environment."""

    limit_source: LimitSource | None = None

    limit_tokens: int | None = None
    """The effective limit: the tighter of the contract's and the
    organization's. Absent when this scope carries no limit."""

    model: str | None = None

    organization_limit_tokens: int | None = None
    """What the organization set on this target, when it did."""

    principal_id: UUID | None = None
    """The `users.id` or `service_accounts.id` of a principal budget."""

    remaining_tokens: int | None = None
    """What is left of the limit, zero at the earliest. Absent without a limit."""
