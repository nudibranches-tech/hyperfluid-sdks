# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_generator_kind import ArgocdGeneratorKind


@dataclasses.dataclass(kw_only=True)
class ArgocdNoticeAutoSyncReenabledOutsideVariant(BaseModel):
    """The `ArgocdNoticeAutoSyncReenabledOutsideVariant` object."""

    kind: t.Literal["auto_sync_reenabled_outside"] = "auto_sync_reenabled_outside"

    origin: ArgocdGeneratorKind
