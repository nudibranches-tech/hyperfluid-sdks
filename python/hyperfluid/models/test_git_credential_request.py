# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .git_provider import GitProvider


@dataclasses.dataclass(kw_only=True)
class TestGitCredentialRequest(BaseModel):
    """The `TestGitCredentialRequest` object."""

    credential: str
    """Name of the Git Credential secret."""

    provider: GitProvider

    base_url: str | None | Unset = UNSET
    """The instance, as the source would name it. Absent means the provider's
    public instance, or the environment's own Forgejo."""
