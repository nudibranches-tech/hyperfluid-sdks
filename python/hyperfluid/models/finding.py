# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Finding(BaseModel):
    """The `Finding` object."""

    id: str

    installed_version: str

    pkg_name: str

    severity: str

    target: str

    fixed_version: str | None = None

    primary_url: str | None = None

    title: str | None = None
