# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .nextflow_scm_platform import NextflowScmPlatform


@dataclasses.dataclass(kw_only=True)
class NextflowScmRequest(BaseModel):
    """Private Git provider the head pulls pipelines from (ADR-0050 §7)."""

    platform: NextflowScmPlatform

    token_secret: str
    """Name of a plaintext secret-manager entry holding the access token."""

    server: str | None | Unset = UNSET
    """Base URL of a self-hosted server. `None` means the platform's public
    service."""

    user: str | None | Unset = UNSET
