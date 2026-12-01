# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_repository_provider_dto import CodeRepositoryProviderDto
    from .code_secret_ref_dto import CodeSecretRefDto


@dataclasses.dataclass(kw_only=True)
class CodeRepositoryDto(BaseModel):
    """One repository of a session, cloned into `/workspace/<name>`."""

    cloned: bool
    """The sandbox reported the clone on its working branch."""

    name: str
    """The clone directory and the key of the per-repository routes."""

    provider: CodeRepositoryProviderDto

    url: str

    base_ref: str | None = None

    branch: str | None = None
    """The working branch; absent until the operator generated it."""

    credential: CodeSecretRefDto | None = None

    pull_request_title: str | None = None
    """Its title, when the agent or the console recorded one."""

    pull_request_url: str | None = None
    """The last pull request opened from its working branch."""
