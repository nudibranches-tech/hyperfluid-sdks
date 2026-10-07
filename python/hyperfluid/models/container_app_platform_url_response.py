# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ContainerAppPlatformUrlResponse(BaseModel):
    """Where the platform serves an app of a given name in a given harbor."""

    host: str
    """The `spec.network.host` label the app would be created with."""

    fqdn: str | None = None
    """The hostname under the platform apps base domain. `None` when the
    platform has not published its apps base domain to the console: the app
    still gets a platform route, but its name is only known once the
    operator reports it in `status.endpoint`."""

    url: str | None = None
    """`https://<fqdn>` — the URL the app answers on with no custom domain.
    `None` iff `fqdn` is."""
