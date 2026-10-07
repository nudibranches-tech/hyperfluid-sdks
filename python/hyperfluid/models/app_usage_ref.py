# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AppUsageRef(BaseModel):
    """Reference to a ContainerApp that has a custom domain under this apex.

    Populated by walking the org namespace's ContainerApps and matching FQDNs that
    fall under the apex. Empty in list responses; populated on detail."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "container_app_id": "containerAppId",
    }

    fqdn: str
    """Specific FQDN under this apex declared on the ContainerApp's `customDomains`."""

    name: str
    """Container app slug (also the CRD name in the org namespace)."""

    container_app_id: UUID | None = None
    """Console DB id of the ContainerApp. `None` before the operator's first reconcile."""
