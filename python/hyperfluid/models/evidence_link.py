# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .evidence_link_kind import EvidenceLinkKind
    from .resource_ref import ResourceRef


@dataclasses.dataclass(kw_only=True)
class EvidenceLink(BaseModel):
    """Where the UI sends the user to see what a step saw. Filled by the server
    from the step's stored target: the model never writes a URL."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    kind: EvidenceLinkKind

    resource: ResourceRef

    from_: datetime | None = None

    pod: str | None = None

    search: str | None = None

    to: datetime | None = None
