# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .scm_credential_state import ScmCredentialState


@dataclasses.dataclass(kw_only=True)
class ScmTokenVerification(BaseModel):
    """What the forge says of a candidate token. Nothing is persisted."""

    login_changed: bool
    """The candidate belongs to another forge login than the one last recorded
    for the stored secret."""

    missing_scopes: list[str]

    state: ScmCredentialState

    expires_at: datetime | None = None

    login: str | None = None

    scopes: list[str] | None = None
