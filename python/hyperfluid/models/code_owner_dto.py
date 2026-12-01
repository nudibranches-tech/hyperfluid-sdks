# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_principal_kind_dto import CodePrincipalKindDto


@dataclasses.dataclass(kw_only=True)
class CodeOwnerDto(BaseModel):
    """A principal: a member named by email, or a service account by its name."""

    kind: CodePrincipalKindDto

    name: str
    """The member's email, or the service account's name."""

    display_name: str | None = None
    """What the UI shows; absent when the console could not resolve it."""
