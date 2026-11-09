# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .git_provider import GitProvider, GitProviderLiteral


@dataclasses.dataclass(kw_only=True)
class TestGitCredentialRequest(BaseModel):
    """The `TestGitCredentialRequest` object."""

    credential: str
    """Name of the Git Credential secret."""

    provider: GitProvider | GitProviderLiteral

    base_url: str | None | Unset = UNSET
    """The instance, as the source would name it. Absent means the provider's
    public instance, or the environment's own Forgejo."""


class _TestGitCredentialRequestParamRequired(t.TypedDict):
    credential: str
    """Name of the Git Credential secret."""

    provider: GitProvider | GitProviderLiteral


class TestGitCredentialRequestParam(
    _TestGitCredentialRequestParamRequired, total=False
):
    """The JSON of :class:`TestGitCredentialRequest` as a dict, keyed by its JSON names: methods take either."""

    base_url: str | None
    """The instance, as the source would name it. Absent means the provider's
    public instance, or the environment's own Forgejo."""
