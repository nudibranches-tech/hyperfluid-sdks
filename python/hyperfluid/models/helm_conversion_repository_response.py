# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .red_team_scm_provider import RedTeamScmProvider


@dataclasses.dataclass(kw_only=True)
class HelmConversionRepositoryResponse(BaseModel):
    """The `HelmConversionRepositoryResponse` object."""

    allow_pull_requests: bool
    """The customer's consent to pull requests, on top of the organization's
    `helm_conversion_pull_requests` rule."""

    attested_at: datetime

    attested_by: UUID

    clone_secret_id: UUID

    created_at: datetime

    default_ref: str

    harbor_id: UUID

    id: UUID

    organization_id: UUID

    provider: RedTeamScmProvider

    url: str

    active_run_id: UUID | None = None
    """A run in flight on this repository, if any."""

    pull_requests_consented_at: datetime | None = None

    pull_requests_consented_by: UUID | None = None

    token_scope: str | None = None
    """`verified`: the forge said the write token reaches this repository
    only. `unverified`: the forge could not say."""

    write_secret_id: UUID | None = None
