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
class UpdateGithubConnectionRequest(BaseModel):
    """Request body for updating a `GithubConnection`."""

    credential: GithubConnectionCredentialDto | GithubConnectionCredentialDtoParam

    base_url: str | None | Unset = UNSET
    """GitHub base URL. Absent keeps the stored host; changing it is refused
    while any runner pool still registers against the old one."""


class _UpdateGithubConnectionRequestParamRequired(t.TypedDict):
    credential: GithubConnectionCredentialDto | GithubConnectionCredentialDtoParam


class UpdateGithubConnectionRequestParam(
    _UpdateGithubConnectionRequestParamRequired, total=False
):
    """The JSON of :class:`UpdateGithubConnectionRequest` as a dict, keyed by its JSON names: methods take either."""

    base_url: str | None
    """GitHub base URL. Absent keeps the stored host; changing it is refused
    while any runner pool still registers against the old one."""
