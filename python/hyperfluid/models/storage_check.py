# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .storage_check_kind import StorageCheckKind


@dataclasses.dataclass(kw_only=True)
class StorageCheck(BaseModel):
    """Whether a part of the organization's storage works. Carries no reason or
    message: those name internals (secrets, identities) the tenant must not see."""

    check: StorageCheckKind

    ok: bool
