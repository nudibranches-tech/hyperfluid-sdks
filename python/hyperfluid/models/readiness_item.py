# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .readiness_fix import ReadinessFix


@dataclasses.dataclass(kw_only=True)
class ReadinessItem(BaseModel):
    """One thing the environment still needs before an app goes from a need to a running build."""

    blocking: bool
    """Starting is pointless while it holds: no app could be built."""

    can_fix: bool
    """The caller may fix it themselves, at `fix`. Otherwise they ask an administrator."""

    code: str
    """`model_not_configured`, `model_auth_failed`, `model_secret_missing`, `model_not_ready`,
    `model_unsupported`, `model_unchecked`, `forge_missing`, `forge_unchecked`,
    `workstation_permission_missing`, `runner_permission_missing`, `rights_unchecked`,
    `unavailable`…"""

    text: str
    """The plain sentence, in English: the console says its own, by code."""

    checked_at: datetime | None = None
    """When the model was last checked, for a model item."""

    fix: ReadinessFix | None = None
