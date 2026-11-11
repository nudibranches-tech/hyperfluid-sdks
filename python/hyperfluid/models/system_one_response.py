# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .system_one_answer import SystemOneAnswer
    from .system_one_usage import SystemOneUsage


@dataclasses.dataclass(kw_only=True)
class SystemOneResponse(BaseModel):
    """TypeSafe's `SystemOneResponse`, plus Hyperfluid's `id`, `object` and
    `usage.decisions`."""

    answers: dict[str, SystemOneAnswer]
    """Keyed by question name, in request order."""

    model: str

    usage: SystemOneUsage

    id: str | None = None
    """Hyperfluid: `dec-<uuid v4>`, the gateway request id."""

    object: str | None = None
    """Hyperfluid: always `decision`."""
