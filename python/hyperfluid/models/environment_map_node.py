# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .service_link_kind import ServiceLinkKind


@dataclasses.dataclass(kw_only=True)
class EnvironmentMapNode(BaseModel):
    """One service node in the environment map — a linkable resource of a known
    kind."""

    exposed: bool
    """Whether the service has an internet-facing endpoint (public ingress /
    external endpoint), so the map can flag it."""

    kind: ServiceLinkKind

    name: str
    """The resource's slug (matches the operator's pod selector)."""

    id: UUID | None = None
    """The resource's console id, so the UI can deep-link to its detail page.
    `null` for a workstation the caller does not own: its name is public to
    the environment (the link's own name carries it), the page is not."""
