# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .draft_spec import DraftSpec, DraftSpecParam
    from .next_version import NextVersion, NextVersionParam
    from .release_mode import ReleaseMode, ReleaseModeLiteral


@dataclasses.dataclass(kw_only=True)
class NodeSeed(BaseModel):
    """What a new product starts from (ADR-0060 D13.2, the v4 journey's New product)."""

    spec: DraftSpec | DraftSpecParam

    next_versions: t.Sequence[NextVersion | NextVersionParam] | None = None
    """The later versions the person chose not to build yet ("Choose a first version"): kept with
    the product, out of its Spec, until they ask for them. `spec.versions` holds the version
    built now, whose needs become the product's resources."""

    release_mode: ReleaseMode | ReleaseModeLiteral | None | Unset = UNSET

    template: str | None | Unset = UNSET
    """The reference design: `internal-web-app-python-v3`, the only one offered, and the default
    when absent; any other is refused."""


class _NodeSeedParamRequired(t.TypedDict):
    spec: DraftSpec | DraftSpecParam


class NodeSeedParam(_NodeSeedParamRequired, total=False):
    """The JSON of :class:`NodeSeed` as a dict, keyed by its JSON names: methods take either."""

    next_versions: t.Sequence[NextVersion | NextVersionParam]
    """The later versions the person chose not to build yet ("Choose a first version"): kept with
    the product, out of its Spec, until they ask for them. `spec.versions` holds the version
    built now, whose needs become the product's resources."""

    release_mode: ReleaseMode | ReleaseModeLiteral | None

    template: str | None
    """The reference design: `internal-web-app-python-v3`, the only one offered, and the default
    when absent; any other is refused."""
