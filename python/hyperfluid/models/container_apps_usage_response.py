# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .container_app_usage_dto import ContainerAppUsageDto


@dataclasses.dataclass(kw_only=True)
class ContainerAppsUsageResponse(BaseModel):
    """Usage of every container app of an environment over a range."""

    apps: list[ContainerAppUsageDto]
    """One entry per app of the environment, in the order of the app list.
    An app with no sample in the range (stopped, never started, or
    metrics not collected yet) is present with empty series."""

    harbor_id: UUID

    range: str
    """Wire form of the range (`"24h"`, …)."""
