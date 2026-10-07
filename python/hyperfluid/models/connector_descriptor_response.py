# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ConnectorDescriptorResponse(BaseModel):
    """Static description of one opendata connector: slug, human title, a one-line
    summary, catalog facets (category + region), and the JSON Schema of the
    connector's params used to drive the dynamic UI form."""

    category: str
    """Broad subject area (snake_case), e.g. `health`, `finance`, `transport`."""

    description: str
    """One-line, human description of what the source provides."""

    params_schema: dict[str, t.Any]
    """JSON Schema object describing the connector's `params` shape."""

    region: str
    """Geographic coverage (snake_case), e.g. `global`, `france`, `united_kingdom`."""

    slug: str

    title: str
