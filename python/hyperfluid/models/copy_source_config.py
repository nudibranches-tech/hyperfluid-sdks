# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .import_api_extra_filter import ImportApiExtraFilter, ImportApiExtraFilterParam


@dataclasses.dataclass(kw_only=True)
class CopySourceConfig(BaseModel):
    """Copy pipeline source configuration (Import API)"""

    import_api_key: str
    """Import API Key for authentication"""

    import_api_url: str
    """Import API URL (source endpoint)"""

    extra_filter: ImportApiExtraFilter | None = None


class _CopySourceConfigParamRequired(t.TypedDict):
    import_api_key: str
    """Import API Key for authentication"""

    import_api_url: str
    """Import API URL (source endpoint)"""


class CopySourceConfigParam(_CopySourceConfigParamRequired, total=False):
    """The JSON of :class:`CopySourceConfig` as a dict, keyed by its JSON names: methods take either."""

    extra_filter: ImportApiExtraFilter | ImportApiExtraFilterParam | None
