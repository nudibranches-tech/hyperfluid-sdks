# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .portfolio_app import PortfolioApp
    from .portfolio_counts import PortfolioCounts


@dataclasses.dataclass(kw_only=True)
class Portfolio(BaseModel):
    """What `GET portfolio` returns."""

    apps: list[PortfolioApp]
    """Every app, by name."""

    counts: PortfolioCounts
