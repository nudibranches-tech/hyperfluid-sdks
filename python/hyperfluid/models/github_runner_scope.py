# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .github_runner_scope_org_variant import (
    GithubRunnerScopeOrgVariant,
    GithubRunnerScopeOrgVariantParam,
)
from .github_runner_scope_repo_variant import (
    GithubRunnerScopeRepoVariant,
    GithubRunnerScopeRepoVariantParam,
)

GithubRunnerScope: t.TypeAlias = t.Annotated[
    GithubRunnerScopeOrgVariant | GithubRunnerScopeRepoVariant | UnknownVariant,
    Discriminator(
        "kind",
        {
            "org": GithubRunnerScopeOrgVariant,
            "repo": GithubRunnerScopeRepoVariant,
        },
    ),
]
"""Where the runner scale set registers on GitHub.

Told apart by `kind`; a variant this SDK version does not know is an `UnknownVariant`."""

GithubRunnerScopeParam: t.TypeAlias = (
    GithubRunnerScopeOrgVariantParam | GithubRunnerScopeRepoVariantParam
)
"""The JSON of a :data:`GithubRunnerScope` variant as a dict, its `kind` naming it: methods take either."""
