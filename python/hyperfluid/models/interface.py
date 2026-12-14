# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .visibility import Visibility


@dataclasses.dataclass(kw_only=True)
class Interface(BaseModel):
    """One versioned API a part provides: `<name>/v<major>`, described by its whole OpenAPI document."""

    document: dict[str, t.Any]

    key: str

    version: str
    """`info.version` of the document, as written."""

    visibility: Visibility
