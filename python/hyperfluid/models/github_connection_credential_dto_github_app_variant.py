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
    """**Optional.** The installation this connection is pinned to.

    Left out, Hyperfluid asks GitHub (`GET /app/installations`, signed
    with the key below) and fills it in — which is the whole point: the
    installation id is otherwise a number the user has to dig out of
    the tail of a `…/settings/installations/<id>` URL. It is only
    required when the App is installed on more than one account, and
    the 400 in that case names every candidate with its id."""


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
    """**Optional.** The installation this connection is pinned to.

    Left out, Hyperfluid asks GitHub (`GET /app/installations`, signed
    with the key below) and fills it in — which is the whole point: the
    installation id is otherwise a number the user has to dig out of
    the tail of a `…/settings/installations/<id>` URL. It is only
    required when the App is installed on more than one account, and
    the 400 in that case names every candidate with its id."""
