# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .fact_origin import FactOrigin
    from .part_kind import PartKind


@dataclasses.dataclass(kw_only=True)
class ArchPart(BaseModel):
    """A deployable part: what builds it, what the Spec says of it, what it runs on."""

    slug: str

    built_from: FactOrigin | None = None

    declared_in: FactOrigin | None = None

    health: str | None = None

    image: str | None = None
    """The base image (`python:3.12-slim`)."""

    kind: PartKind | None = None

    port: int | None = None

    runtime: str | None = None
    """"Python 3.12", read from the Dockerfile's base image."""

    runtime_from: FactOrigin | None = None
