# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .change_status import ChangeStatus
    from .place_app_view import PlaceAppView
    from .place_resource_view import PlaceResourceView
    from .preview_power_view import PreviewPowerView


@dataclasses.dataclass(kw_only=True)
class PreviewEntry(BaseModel):
    """A Preview as the Deployments tab and the Change header list it."""

    app_slug: str
    """The app's name: `<slug>-c<n>`."""

    can_start: bool
    """The caller may press Start now."""

    can_stop: bool
    """The caller may press Stop now."""

    change_id: UUID

    change_status: ChangeStatus

    number: int

    state: PreviewPowerView

    title: str

    apps: list[PlaceAppView] | None = None
    """Every app it runs, one per part; empty for a Preview of before parts, whose one app is
    `container_app_id`."""

    build_id: UUID | None = None
    """The Build the Preview runs."""

    container_app_id: UUID | None = None
    """The container app that serves it (its page in Container apps)."""

    resources: list[PlaceResourceView] | None = None
    """Its own infrastructure (Postgres, buckets), from the ledger; empty for a Preview without
    any."""

    url: str | None = None
