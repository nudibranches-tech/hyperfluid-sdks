# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .node_tier import NodeTier


@dataclasses.dataclass(kw_only=True)
class PatchDagsterCrdRequestBody(BaseModel):
    """The `PatchDagsterCrdRequestBody` object."""

    code_location_image: str | None | Unset = UNSET
    """Image of the user-code (code location) gRPC server."""

    description: str | None | Unset = UNSET
    """Optional description (DB-only, not stored in the CRD)."""

    node_tier: NodeTier | None | Unset = UNSET

    sleep_mode: bool | None | Unset = UNSET
    """Sleep mode: scale webserver + daemon to 0."""

    tags: list[str] | None | Unset = UNSET
    """User-defined tags (DB-only, not stored in the CRD)."""

    webserver_replicas: int | None | Unset = UNSET
    """Number of Dagster webserver replicas (0-10)."""
