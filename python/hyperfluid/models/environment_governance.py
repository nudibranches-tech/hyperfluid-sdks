# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .environment_label import EnvironmentLabel, EnvironmentLabelLiteral


@dataclasses.dataclass(kw_only=True)
class EnvironmentGovernance(BaseModel):
    """What an organization says about an environment."""

    discoverable: bool
    """Whether members of the organization may find the environment by name in
    the directory, to ask for access to it."""

    classification: EnvironmentLabel | None = None


class _EnvironmentGovernanceParamRequired(t.TypedDict):
    discoverable: bool
    """Whether members of the organization may find the environment by name in
    the directory, to ask for access to it."""


class EnvironmentGovernanceParam(_EnvironmentGovernanceParamRequired, total=False):
    """The JSON of :class:`EnvironmentGovernance` as a dict, keyed by its JSON names: methods take either."""

    classification: EnvironmentLabel | EnvironmentLabelLiteral | None
