# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_facts import AccessFacts
    from .check_run import CheckRun
    from .decommission_view import DecommissionView
    from .environment_harbor import EnvironmentHarbor
    from .environment_kind import EnvironmentKind
    from .observation import Observation
    from .pin_plan import PinPlan
    from .place_app_view import PlaceAppView
    from .place_resource_view import PlaceResourceView
    from .release_summary import ReleaseSummary


@dataclasses.dataclass(kw_only=True)
class EnvironmentView(BaseModel):
    """The `EnvironmentView` object."""

    kind: EnvironmentKind

    observation: Observation

    access: AccessFacts | None = None

    apps: list[PlaceAppView] | None = None
    """Every app it runs, one per part; empty before a pin of a multi-part release, where
    `container_app_id` is its only app."""

    checks: CheckRun | None = None

    container_app_id: UUID | None = None

    decommission: DecommissionView | None = None

    examples: int | None = None
    """The Examples of the Spec version the pinned release is made of: a check run reads as "N of
    M checked" against it. Absent when nothing is pinned."""

    harbor: EnvironmentHarbor | None = None

    pinned: ReleaseSummary | None = None

    pinned_at: datetime | None = None

    pinned_by: UUID | None = None

    plan: PinPlan | None = None

    resources: list[PlaceResourceView] | None = None
    """Its infrastructure (Postgres, buckets), from the ledger."""

    reviewed_hash: str | None = None
    """The release hash the reviewer saw when this release went to Production."""
