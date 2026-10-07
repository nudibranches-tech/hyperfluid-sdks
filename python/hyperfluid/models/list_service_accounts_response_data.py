# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .service_account import ServiceAccount


@dataclasses.dataclass(kw_only=True)
class ListServiceAccountsResponseData(BaseModel):
    """The `ListServiceAccountsResponseData` object."""

    service_accounts: list[ServiceAccount]
