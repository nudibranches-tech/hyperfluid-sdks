# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class GithubConnectionCredentialDtoPatVariant(BaseModel):
    """Fine-grained or classic PAT. Escape hatch — GitHub App installs are
    preferred (narrower permissions)."""

    kind: t.Literal["pat"] = "pat"

    token: str
    """The token. Org-scoped pools need `manage_runners:org` (classic:
    `admin:org`); repo-scoped pools need repo admin."""


class GithubConnectionCredentialDtoPatVariantParam(t.TypedDict):
    """The JSON of :class:`GithubConnectionCredentialDtoPatVariant` as a dict, keyed by its JSON names: methods take either."""

    kind: t.Literal["pat"]

    token: str
    """The token. Org-scoped pools need `manage_runners:org` (classic:
    `admin:org`); repo-scoped pools need repo admin."""
