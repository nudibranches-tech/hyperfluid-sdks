# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .import_api_extra_filter import ImportApiExtraFilter


@dataclasses.dataclass(kw_only=True)
class CopySourceConfig(BaseModel):
    """Copy pipeline source configuration (Import API)"""

    import_api_key: str
    """Import API Key for authentication"""

    import_api_url: str
    """Import API URL (source endpoint)"""

    extra_filter: ImportApiExtraFilter | None | Unset = UNSET
