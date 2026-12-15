# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .edge_spec import EdgeSpec
    from .functional_spec import FunctionalSpec
    from .infra_spec import InfraSpec
    from .product_spec import ProductSpec
    from .technical_spec import TechnicalSpec


@dataclasses.dataclass(kw_only=True)
class Spec(BaseModel):
    """The `Spec` object."""

    edges: EdgeSpec | None = None

    functional: FunctionalSpec | None = None

    infra: InfraSpec | None = None

    product: ProductSpec | None = None

    technical: TechnicalSpec | None = None
