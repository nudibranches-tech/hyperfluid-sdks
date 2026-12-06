# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .quota_temporary_raise_reverted_log import QuotaTemporaryRaiseRevertedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventQuotaTemporaryRaiseRevertedVariant(BaseModel):
    """A time-limited quota raise came to its end: the limit went back, or it had been changed and a platform admin must look."""

    data: QuotaTemporaryRaiseRevertedLog

    type: t.Literal["quota_temporary_raise_reverted"] = "quota_temporary_raise_reverted"
