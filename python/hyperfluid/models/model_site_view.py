# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ModelSiteView(BaseModel):
    """Wire shape of [`ModelSite`] with the share as a percentage, so the console
    does not format a fraction."""

    backends_ready: int

    backends_total: int

    certifications: list[str]

    home: bool

    reachable: bool

    site: str

    country: str | None = None

    display_name: str | None = None

    lendable_percent: int | None = None
    """Percent of the site's capacity other organizations may hold, 0 to 100."""

    region: str | None = None
