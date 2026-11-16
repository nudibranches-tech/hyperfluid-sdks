# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .scm_credential_change_action import ScmCredentialChangeAction


@dataclasses.dataclass(kw_only=True)
class ScmCredentialChangedLog(BaseModel):
    """Audit payload for a change to a dev workstation's git credential. The actor
    is the enclosing request's `oauth_id`.

    Never carries a token, a username or a base URL: only the ids of the
    secrets involved and, when known, the forge logins, which are what a
    reviewer needs to see that a credential moved to another identity."""

    action: ScmCredentialChangeAction

    bound_workstations: int | None = None
    """`rotate` only: how many live workstations of the organization use the
    secret. A count, never names."""

    login_after: str | None = None

    login_before: str | None = None
    """`rotate` only: the login the console last verified for the secret."""

    old_secret_id: UUID | None = None
    """`replace` only: the secret the workstation was bound to before."""

    secret_id: UUID | None = None
    """The secret the workstation is bound to after the change (the rotated
    secret for `rotate`). Absent for a minted token, which has none."""

    workstation_id: UUID | None = None
    """The workstation concerned. Absent on `rotate`, which acts on the
    secret and so on every workstation bound to it."""
