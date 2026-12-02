# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PutArgocdConnectionRequest(BaseModel):
    """The connection to save. `token` and `ca_pem` are write-only: the API never
    returns them. A token is required when the address, root path or CA
    changes: the stored one only goes to the Argo CD it was saved for."""

    project: str
    """The AppProject the token is scoped to."""

    url: str
    """`https://host[:port][/rootpath]`, a DNS name."""

    ca_pem: str | None | Unset = UNSET
    """PEM certificates added to the roots the console trusts for this Argo CD
    (at most 16 KiB). Omitted: the stored CA is kept while the address is
    unchanged; an empty string removes it."""

    destination_server: str | None | Unset = UNSET
    """The cluster the applications deploy to, as Argo CD names it (a server
    URL or a cluster name). Unset: Argo CD's own cluster, `in-cluster`."""

    token: str | None | Unset = UNSET
    """The project role token. Omitted: the stored token is kept."""


class _PutArgocdConnectionRequestParamRequired(t.TypedDict):
    project: str
    """The AppProject the token is scoped to."""

    url: str
    """`https://host[:port][/rootpath]`, a DNS name."""


class PutArgocdConnectionRequestParam(
    _PutArgocdConnectionRequestParamRequired, total=False
):
    """The JSON of :class:`PutArgocdConnectionRequest` as a dict, keyed by its JSON names: methods take either."""

    ca_pem: str | None
    """PEM certificates added to the roots the console trusts for this Argo CD
    (at most 16 KiB). Omitted: the stored CA is kept while the address is
    unchanged; an empty string removes it."""

    destination_server: str | None
    """The cluster the applications deploy to, as Argo CD names it (a server
    URL or a cluster name). Unset: Argo CD's own cluster, `in-cluster`."""

    token: str | None
    """The project role token. Omitted: the stored token is kept."""
