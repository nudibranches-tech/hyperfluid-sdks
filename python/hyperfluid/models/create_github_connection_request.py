# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .github_connection_credential_dto import (
        GithubConnectionCredentialDto,
        GithubConnectionCredentialDtoParam,
    )


@dataclasses.dataclass(kw_only=True)
class CreateGithubConnectionRequest(BaseModel):
    """Request body for creating a `GithubConnection`.

    Not `Serialize` for the same reason as [`GithubConnectionCredentialDto`]:
    it carries one."""

    credential: GithubConnectionCredentialDto | GithubConnectionCredentialDtoParam

    name: str
    """Connection name — a DNS-1123-style label (lowercase alphanumerics and
    hyphens), unique per organization."""

    base_url: str | None | Unset = UNSET
    """GitHub base URL. Defaults to `https://github.com`; set for GHES."""


class _CreateGithubConnectionRequestParamRequired(t.TypedDict):
    credential: GithubConnectionCredentialDto | GithubConnectionCredentialDtoParam

    name: str
    """Connection name — a DNS-1123-style label (lowercase alphanumerics and
    hyphens), unique per organization."""


class CreateGithubConnectionRequestParam(
    _CreateGithubConnectionRequestParamRequired, total=False
):
    """The JSON of :class:`CreateGithubConnectionRequest` as a dict, keyed by its JSON names: methods take either."""

    base_url: str | None
    """GitHub base URL. Defaults to `https://github.com`; set for GHES."""
