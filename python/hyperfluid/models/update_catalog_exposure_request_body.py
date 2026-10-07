# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .exposed_table_ref import ExposedTableRef
    from .exposure_mode import ExposureMode


@dataclasses.dataclass(kw_only=True)
class UpdateCatalogExposureRequestBody(BaseModel):
    """The `UpdateCatalogExposureRequestBody` object."""

    exposure_mode: ExposureMode

    tables: list[ExposedTableRef] | None = None
    """Allowlist applied when `exposure_mode` is `selected`; ignored (and
    cleared) when `all`."""
