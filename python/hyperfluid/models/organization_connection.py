# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .connection_preset import ConnectionPreset


@dataclasses.dataclass(kw_only=True)
class OrganizationConnection(BaseModel):
    """The `OrganizationConnection` object."""

    client_id: str

    display_name: str

    preset: ConnectionPreset

    issuer_url: str | None = None
