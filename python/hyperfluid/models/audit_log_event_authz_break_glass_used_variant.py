# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .authz_break_glass_used_log import AuthzBreakGlassUsedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventAuthzBreakGlassUsedVariant(BaseModel):
    """A request was allowed via the platform break-glass bypass. Audited
    unconditionally: this is the one path that overrides deny and guardrails."""

    data: AuthzBreakGlassUsedLog

    type: t.Literal["authz_break_glass_used"] = "authz_break_glass_used"
