# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bluewarp_codec_state import BluewarpCodecState
    from .bluewarp_session_state import BluewarpSessionState


@dataclasses.dataclass(kw_only=True)
class BluewarpHostState(BaseModel):
    """A Bluewarp desktop's host, from its last verified status."""

    codec: BluewarpCodecState

    reachable: bool
    """A status signed by the desktop's identity was verified within two
    polls."""

    session: BluewarpSessionState

    version: str | None = None
