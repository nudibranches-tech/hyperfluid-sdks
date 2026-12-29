# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PitrRequest(BaseModel):
    """Opt in to point-in-time recovery, and choose how tight it is."""

    enabled: bool
    """Keep a bounded recovery point objective."""

    archive_interval_seconds: int | None | Unset = UNSET
    """Seconds between forced WAL segment switches. Absent takes the platform's recommended
    interval."""


class _PitrRequestParamRequired(t.TypedDict):
    enabled: bool
    """Keep a bounded recovery point objective."""


class PitrRequestParam(_PitrRequestParamRequired, total=False):
    """The JSON of :class:`PitrRequest` as a dict, keyed by its JSON names: methods take either."""

    archive_interval_seconds: int | None
    """Seconds between forced WAL segment switches. Absent takes the platform's recommended
    interval."""
