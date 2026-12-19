# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .site_usage import SiteUsage


@dataclasses.dataclass(kw_only=True)
class UsageBySiteResponse(BaseModel):
    """The `UsageBySiteResponse` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    from_: datetime

    rows: list[SiteUsage]

    to: datetime
