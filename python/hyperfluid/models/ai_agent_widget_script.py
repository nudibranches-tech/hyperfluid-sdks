# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AiAgentWidgetScript(BaseModel):
    """The script this console serves, for the snippet. Paths are relative to the
    console's own origin."""

    build: str
    """The content id in `pinned_path` (16 hex characters of the bundle's sha256)."""

    floating_path: str
    """`/widget/v1/agent.js`: follows fixes."""

    integrity: str
    """`sha384-…`, the `integrity` attribute of the pinned tag."""

    pinned_path: str
    """`/widget/v<version>/<build>/agent.js`: immutable, for the SRI form. Content
    addressed: a new build is a new path, and this console serves only its own
    build, so a pinned tag must be copied again after a console upgrade. The
    floating path is the default to offer."""

    version: str
