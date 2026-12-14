# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TemplateBucket(BaseModel):
    """The `TemplateBucket` object."""

    name: str
    """"files": the product's bucket is `ygg-<slug>-files`."""
