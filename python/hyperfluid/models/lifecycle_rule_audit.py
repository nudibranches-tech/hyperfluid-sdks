# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class LifecycleRuleAudit(BaseModel):
    """One lifecycle rule as the audit records it: its id and what it does."""

    actions: list[str]
    """`expiration`, `expired_object_delete_marker`, `transition`,
    `noncurrent_version_expiration`, `noncurrent_version_transition`,
    `abort_incomplete_multipart_upload`."""

    enabled: bool

    id: str
