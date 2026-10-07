# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .github_runner_scope_org_variant import GithubRunnerScopeOrgVariant
from .github_runner_scope_repo_variant import GithubRunnerScopeRepoVariant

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
