# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .principal_ref import PrincipalRef


@dataclasses.dataclass(kw_only=True)
class AccessOriginInvitationVariant(BaseModel):
    """The role of an accepted invitation."""

    kind: t.Literal["invitation"] = "invitation"

    at: datetime | None = None

    by: PrincipalRef | None = None
