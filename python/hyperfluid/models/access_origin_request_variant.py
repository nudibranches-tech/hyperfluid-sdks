# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .principal_ref import PrincipalRef


@dataclasses.dataclass(kw_only=True)
class AccessOriginRequestVariant(BaseModel):
    """An approved access request."""

    decided_by_platform: bool

    kind: t.Literal["request"] = "request"

    request_id: UUID

    decided_by: PrincipalRef | None = None
