# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class GithubConnectionCredentialDtoGithubAppVariant(BaseModel):
    """GitHub App installation — org scope needs only
    `Self-hosted runners: read & write` + `Metadata: read`."""

    app_id: str
    """App id (or client id) as shown on the App's settings page."""

    kind: t.Literal["github_app"] = "github_app"

    private_key: str
    """PEM-encoded App private key."""

    installation_id: str | None | Unset = UNSET
    """**Optional.** The installation this connection is pinned to."""


class _GithubConnectionCredentialDtoGithubAppVariantParamRequired(t.TypedDict):
    app_id: str
    """App id (or client id) as shown on the App's settings page."""

    kind: t.Literal["github_app"]

    private_key: str
    """PEM-encoded App private key."""


class GithubConnectionCredentialDtoGithubAppVariantParam(
    _GithubConnectionCredentialDtoGithubAppVariantParamRequired, total=False
):
    """The JSON of :class:`GithubConnectionCredentialDtoGithubAppVariant` as a dict, keyed by its JSON names: methods take either."""

    installation_id: str | None
    """**Optional.** The installation this connection is pinned to."""
