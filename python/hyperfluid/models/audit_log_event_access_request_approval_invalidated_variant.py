# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_request_approval_invalidated_log import (
        AccessRequestApprovalInvalidatedLog,
    )


@dataclasses.dataclass(kw_only=True)
class AuditLogEventAccessRequestApprovalInvalidatedVariant(BaseModel):
    """A recorded approval failed the eligibility re-check, was deleted, and the request went back to `pending`."""

    data: AccessRequestApprovalInvalidatedLog

    type: t.Literal["access_request_approval_invalidated"] = (
        "access_request_approval_invalidated"
    )
