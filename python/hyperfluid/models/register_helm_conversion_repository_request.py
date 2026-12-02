# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .red_team_scm_provider import RedTeamScmProvider, RedTeamScmProviderLiteral


@dataclasses.dataclass(kw_only=True)
class RegisterHelmConversionRepositoryRequest(BaseModel):
    """`POST /repositories`."""

    attestation: bool
    """The registrant attests the organization may convert this repository.
    Must be `true`; recorded in the audit log."""

    clone_secret_id: UUID
    """An organization-scoped `scm_credential` secret that reads the
    repository."""

    default_ref: str
    """The branch a conversion starts from and a pull request targets. A
    branch name, never a commit."""

    provider: RedTeamScmProvider | RedTeamScmProviderLiteral

    url: str
    """The clone URL: `https://...` with no userinfo, query or fragment
    (`http://` only for the in-cluster forge)."""

    write_secret_id: UUID | None | Unset = UNSET
    """An organization-scoped `scm_credential` secret that may push one branch
    and open a pull request. It is bound to this repository's URL, must
    reach this repository only, and is never used until the repository's
    pull-request consent is given."""


class _RegisterHelmConversionRepositoryRequestParamRequired(t.TypedDict):
    attestation: bool
    """The registrant attests the organization may convert this repository.
    Must be `true`; recorded in the audit log."""

    clone_secret_id: UUID
    """An organization-scoped `scm_credential` secret that reads the
    repository."""

    default_ref: str
    """The branch a conversion starts from and a pull request targets. A
    branch name, never a commit."""

    provider: RedTeamScmProvider | RedTeamScmProviderLiteral

    url: str
    """The clone URL: `https://...` with no userinfo, query or fragment
    (`http://` only for the in-cluster forge)."""


class RegisterHelmConversionRepositoryRequestParam(
    _RegisterHelmConversionRepositoryRequestParamRequired, total=False
):
    """The JSON of :class:`RegisterHelmConversionRepositoryRequest` as a dict, keyed by its JSON names: methods take either."""

    write_secret_id: UUID | None
    """An organization-scoped `scm_credential` secret that may push one branch
    and open a pull request. It is bound to this repository's URL, must
    reach this repository only, and is never used until the repository's
    pull-request consent is given."""
