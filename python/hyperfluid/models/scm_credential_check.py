# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .scm_credential_state import ScmCredentialState
    from .scm_repository_access import ScmRepositoryAccess


@dataclasses.dataclass(kw_only=True)
class ScmCredentialCheck(BaseModel):
    """The `ScmCredentialCheck` object."""

    missing_scopes: list[str]

    repositories: list[ScmRepositoryAccess]

    sso_required: bool
    """GitHub says the token must be authorised for the organisation's SSO."""

    state: ScmCredentialState

    expires_at: datetime | None = None

    http_status: int | None = None
    """The forge's HTTP status, when it answered."""

    login: str | None = None

    scopes: list[str] | None = None
