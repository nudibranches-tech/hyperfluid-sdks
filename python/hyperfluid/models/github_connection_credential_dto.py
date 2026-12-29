# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .github_connection_credential_dto_github_app_variant import (
    GithubConnectionCredentialDtoGithubAppVariant,
    GithubConnectionCredentialDtoGithubAppVariantParam,
)
from .github_connection_credential_dto_pat_variant import (
    GithubConnectionCredentialDtoPatVariant,
    GithubConnectionCredentialDtoPatVariantParam,
)

GithubConnectionCredentialDto: t.TypeAlias = t.Annotated[
    GithubConnectionCredentialDtoPatVariant
    | GithubConnectionCredentialDtoGithubAppVariant
    | UnknownVariant,
    Discriminator(
        "kind",
        {
            "pat": GithubConnectionCredentialDtoPatVariant,
            "github_app": GithubConnectionCredentialDtoGithubAppVariant,
        },
    ),
]
"""Credential payload for a new `GithubConnection`. Stored as an org-scoped
user-secret in the platform secret store; never returned by any read
endpoint.

Told apart by `kind`; a variant this SDK version does not know is an `UnknownVariant`."""

GithubConnectionCredentialDtoParam: t.TypeAlias = (
    GithubConnectionCredentialDtoPatVariantParam
    | GithubConnectionCredentialDtoGithubAppVariantParam
)
"""The JSON of a :data:`GithubConnectionCredentialDto` variant as a dict, its `kind` naming it: methods take either."""
