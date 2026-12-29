# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaBrokerNode(BaseModel):
    """The `KafkaBrokerNode` object."""

    host: str

    id: int

    port: int

    rack: str | None = None
