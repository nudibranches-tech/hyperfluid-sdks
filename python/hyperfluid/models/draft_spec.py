# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .draft_capability import DraftCapability, DraftCapabilityParam
    from .draft_version import DraftVersion, DraftVersionParam
    from .journey import Journey, JourneyParam
    from .spec_role import SpecRole, SpecRoleParam
    from .term import Term, TermParam


@dataclasses.dataclass(kw_only=True)
class DraftSpec(BaseModel):
    """A drafted Spec, by capability: the files a Change writes are per capability, which a flat
    `Spec` cannot say."""

    capabilities: list[DraftCapability]

    journeys: list[Journey] | None = None
    """The ordered steps a Role takes through Needs and Screens (`project.md`'s Journeys)."""

    roles: list[SpecRole] | None = None
    """Who uses the product (`project.md`'s Roles, ADR-0060 D14)."""

    terms: list[Term] | None = None
    """The words of the product (`project.md`'s Vocabulary)."""

    versions: list[DraftVersion] | None = None
    """The versions the draft is sliced into ("Choose a first version"): version 1 first. Not
    written to the repository: a product is created from one version, the others are kept
    beside it ([`super::versions::NextVersion`])."""


class _DraftSpecParamRequired(t.TypedDict):
    capabilities: t.Sequence[DraftCapability | DraftCapabilityParam]


class DraftSpecParam(_DraftSpecParamRequired, total=False):
    """The JSON of :class:`DraftSpec` as a dict, keyed by its JSON names: methods take either."""

    journeys: t.Sequence[Journey | JourneyParam]
    """The ordered steps a Role takes through Needs and Screens (`project.md`'s Journeys)."""

    roles: t.Sequence[SpecRole | SpecRoleParam]
    """Who uses the product (`project.md`'s Roles, ADR-0060 D14)."""

    terms: t.Sequence[Term | TermParam]
    """The words of the product (`project.md`'s Vocabulary)."""

    versions: t.Sequence[DraftVersion | DraftVersionParam]
    """The versions the draft is sliced into ("Choose a first version"): version 1 first. Not
    written to the repository: a product is created from one version, the others are kept
    beside it ([`super::versions::NextVersion`])."""
