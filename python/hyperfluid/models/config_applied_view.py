# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .config_applied_state import ConfigAppliedState


@dataclasses.dataclass(kw_only=True)
class ConfigAppliedView(BaseModel):
    """The `ConfigAppliedView` object."""

    state: ConfigAppliedState

    message: str | None = None
    """The operator's message, in its own words."""

    reason: str | None = None
    """The operator's reason code (`CapabilityMissing`, `VersioningNotOpen`,
    `InvalidConfig`, `UnknownStorageClass`, `ObjectLockNotOpen`,
    `ObjectLockNotEnabledAtCreation`, `<Kind>NotApplied`, `QuotaNotApplied`,
    `BackendNotReady`...). Absent when nothing names one."""
