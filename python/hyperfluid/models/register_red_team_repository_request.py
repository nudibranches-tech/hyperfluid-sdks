# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .red_team_scm_provider import RedTeamScmProvider, RedTeamScmProviderLiteral


@dataclasses.dataclass(kw_only=True)
class RegisterRedTeamRepositoryRequest(BaseModel):
    """`POST /repositories`: register a repository with its tracked branch."""

    attestation: bool
    """The registrant attests the organization is authorised to audit this
    repository. Must be `true`; recorded in the audit log."""

    provider: RedTeamScmProvider | RedTeamScmProviderLiteral

    tracked_ref: str
    """The branch whose runs build the environment's findings (D9)."""

    url: str
    """The clone URL: `https://…` with no userinfo, query or fragment
    (`http://` only for the in-cluster forge)."""

    scm_secret_id: UUID | None | Unset = UNSET
    """An organization-scoped `scm_credential` secret that reads the
    repository. Required unless the `red_team_public_repositories` rule
    allows an anonymous clone; always required on the in-cluster forge."""


class _RegisterRedTeamRepositoryRequestParamRequired(t.TypedDict):
    attestation: bool
    """The registrant attests the organization is authorised to audit this
    repository. Must be `true`; recorded in the audit log."""

    provider: RedTeamScmProvider | RedTeamScmProviderLiteral

    tracked_ref: str
    """The branch whose runs build the environment's findings (D9)."""

    url: str
    """The clone URL: `https://…` with no userinfo, query or fragment
    (`http://` only for the in-cluster forge)."""


class RegisterRedTeamRepositoryRequestParam(
    _RegisterRedTeamRepositoryRequestParamRequired, total=False
):
    """The JSON of :class:`RegisterRedTeamRepositoryRequest` as a dict, keyed by its JSON names: methods take either."""

    scm_secret_id: UUID | None
    """An organization-scoped `scm_credential` secret that reads the
    repository. Required unless the `red_team_public_repositories` rule
    allows an anonymous clone; always required on the in-cluster forge."""
