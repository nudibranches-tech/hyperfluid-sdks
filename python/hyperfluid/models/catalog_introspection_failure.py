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
    """Explanation of the failure, with the remedy when there is one. The code is in `kind`."""

    kind: CatalogFailureKind
