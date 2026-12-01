# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .temporary_grant_expired_log import TemporaryGrantExpiredLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventTemporaryGrantExpiredVariant(BaseModel):
    """A temporary grant reached its end and was deleted."""

    data: TemporaryGrantExpiredLog

    type: t.Literal["temporary_grant_expired"] = "temporary_grant_expired"
