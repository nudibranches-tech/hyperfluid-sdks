# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .model_service_class import ModelServiceClass
    from .off_peak_state import OffPeakState
    from .scope_budget import ScopeBudget


@dataclasses.dataclass(kw_only=True)
class BudgetsOverview(BaseModel):
    """`GET .../sapience/budgets`."""

    default_class: str
    """The class the organization gets on a model whose policy does not list it."""

    enforce_monthly: bool
    """Month budgets are enforced (D7). Month limits are listed either way."""

    models: list[ModelServiceClass]

    month_end: datetime
    """First instant of the next calendar month."""

    month_start: datetime
    """First instant of the current calendar month."""

    off_peak: OffPeakState

    offpeak_eligible: bool
    """The organization may use off-peak-only keys and earn the discount."""

    scopes: list[ScopeBudget]

    slot_end: datetime
    """First instant of the next slot."""

    slot_start: datetime
    """First instant of the current 2h slot."""

    time_zone: str
    """IANA name of the platform time zone the slots and the month follow."""
