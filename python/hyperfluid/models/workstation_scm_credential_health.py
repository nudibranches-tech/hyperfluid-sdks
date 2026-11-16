# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .scm_credential_check import ScmCredentialCheck
    from .scm_credential_source import ScmCredentialSource
    from .scm_credential_state import ScmCredentialState
    from .scm_pod_check import ScmPodCheck
    from .scm_secret_scope import ScmSecretScope


@dataclasses.dataclass(kw_only=True)
class WorkstationScmCredentialHealth(BaseModel):
    """The `WorkstationScmCredentialHealth` object."""

    can_rotate_in_place: bool
    """The caller may rotate the token of this secret in place."""

    checked_at: datetime
    """When the oldest part of this answer was computed."""

    provider: str
    """`github` | `gitlab` | `forgejo`."""

    refresh_observed: bool
    """The operator applied the last refresh request."""

    remint_observed: bool
    """The operator handled the last re-mint request (it may have failed: see
    `remint_error`)."""

    restart_observed: bool
    """The operator recreated the pod for the last restart request."""

    source: ScmCredentialSource

    state: ScmCredentialState

    credential: ScmCredentialCheck | None = None

    pod: ScmPodCheck | None = None

    refresh_requested_at: datetime | None = None

    remint_error: str | None = None
    """A category, never a message from the forge, when the last re-mint failed.
    The workstation keeps the token it had."""

    remint_requested_at: datetime | None = None
    """When the last re-mint of a minted token was requested."""

    restart_requested_at: datetime | None = None
    """When the last pod restart ("Restart to apply") was requested."""

    scm_secret_id: UUID | None = None

    secret_bound_workstations: int | None = None
    """Workstations of the organization bound to the secret. A count only,
    never names."""

    secret_name: str | None = None

    secret_scope: ScmSecretScope | None = None
