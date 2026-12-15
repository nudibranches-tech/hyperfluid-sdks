# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .app_health import AppHealth
    from .pinned_release import PinnedRelease
    from .portfolio_waiting import PortfolioWaiting
    from .team import Team
    from .ygg_resource_kind import YggResourceKind


@dataclasses.dataclass(kw_only=True)
class PortfolioApp(BaseModel):
    """One app of the catalog."""

    changing: bool
    """Some work is in progress: a draft, a version in review, or an applied one not in use yet."""

    health: AppHealth

    model_purposes: list[str]
    """What the AI models of the version in use are for (`chat`, `ocr`...), each once."""

    name: str

    product_id: UUID

    slug: str

    unread: bool
    """Part of the app's state could not be read (its next step, or its version in use): the
    row shows what was read."""

    uses: list[YggResourceKind]
    """The kinds of resource the version in use has, each once."""

    exposed: bool | None = None
    """The version in use has a part exposed on its public route, so reachable from outside the
    organization; absent when nothing is in use."""

    in_use: PinnedRelease | None = None

    owner: Team | None = None

    waiting: PortfolioWaiting | None = None
