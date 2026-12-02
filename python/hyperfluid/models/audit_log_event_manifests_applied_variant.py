# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .manifests_applied_log import ManifestsAppliedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventManifestsAppliedVariant(BaseModel):
    """A caller applied (or dry-ran) a set of manifests to an environment
    (`manifests/apply`, ADR-0072). Counts only: never a document."""

    data: ManifestsAppliedLog

    type: t.Literal["manifests_applied"] = "manifests_applied"
