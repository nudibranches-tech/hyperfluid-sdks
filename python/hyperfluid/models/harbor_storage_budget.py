# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class HarborStorageBudget(BaseModel):
    """An org admin's budget for one harbor (`harbor_storage_budgets.budget`),
    inside the organization's limits. GiB values, `-1` = unlimited, absent =
    the harbor shares the organization's limits at that level."""

    by_backend: dict[str, int] | None = None
    """GiB per backend id."""

    by_product: dict[str, int] | None = None
    """GiB per product."""

    total_gb: int | None = None
    """GiB across every counted volume of the harbor."""


class HarborStorageBudgetParam(t.TypedDict, total=False):
    """The JSON of :class:`HarborStorageBudget` as a dict, keyed by its JSON names: methods take either."""

    by_backend: dict[str, int]
    """GiB per backend id."""

    by_product: dict[str, int]
    """GiB per product."""

    total_gb: int | None
    """GiB across every counted volume of the harbor."""
