# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .catalog_failure_kind import CatalogFailureKind


@dataclasses.dataclass(kw_only=True)
class CatalogIntrospectionFailure(BaseModel):
    """One catalog that did not answer, and the reason it did not."""

    catalog_name: str

    error: str
    """Operator-facing explanation. Already enriched by the time it leaves the
    console for the kinds that have an actionable remedy — see [`kind`].

    [`kind`]: CatalogIntrospectionFailure::kind"""

    kind: CatalogFailureKind
